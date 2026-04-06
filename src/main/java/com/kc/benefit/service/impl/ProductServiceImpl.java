package com.kc.benefit.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.kc.benefit.common.enums.ProductStatus;
import com.kc.benefit.common.exception.BusinessException;
import com.kc.benefit.common.result.PageResult;
import com.kc.benefit.common.result.ResultCode;
import com.kc.benefit.common.utils.NoGenerator;
import com.kc.benefit.dto.*;
import com.kc.benefit.entity.*;
import com.kc.benefit.mapper.*;
import com.kc.benefit.service.MerchantService;
import com.kc.benefit.service.ProductService;
import com.kc.benefit.service.StoreService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 商品服务实现
 */
@Slf4j
@Service
public class ProductServiceImpl implements ProductService {
    
    @Autowired
    private ProductMapper productMapper;
    
    @Autowired
    private ProductImageMapper productImageMapper;
    
    @Autowired
    private ProductPriceMapper productPriceMapper;
    
    @Autowired
    private ProductStockMapper productStockMapper;
    
    @Autowired
    private ProductUsageRuleMapper productUsageRuleMapper;
    
    @Autowired
    private ProductStoreRelMapper productStoreRelMapper;
    
    @Autowired
    private MerchantService merchantService;
    
    @Autowired
    private StoreService storeService;
    
    @Override
    public PageResult<ProductVO> queryPage(ProductQueryRequest request) {
        // 使用Mapper进行条件查询
        // 解析merchantIdOrName，如果是数字则作为merchantId查询
        Long merchantId = null;
        if (request.getMerchantIdOrName() != null && request.getMerchantIdOrName().matches("\\d+")) {
            merchantId = Long.parseLong(request.getMerchantIdOrName());
        }
        List<Product> list = productMapper.selectByCondition(
                merchantId, null, null,
                request.getStatus(), request.getProductName(), request.getProductIdOrNo(),
                request.getCodeType());
        
        // 手动分页
        int total = list.size();
        int start = (request.getPageNum() - 1) * request.getPageSize();
        int end = Math.min(start + request.getPageSize(), total);
        
        List<ProductVO> voList = list.subList(start, end).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        
        return PageResult.of((long) request.getPageNum(), (long) request.getPageSize(), (long) total, voList);
    }
    
    @Override
    public PageResult<ProductVO> queryOnShelfProducts(MiniProductQueryRequest request) {
        // 使用Mapper进行条件查询
        List<Product> list = productMapper.selectOnShelfWithCondition(
                request.getRegion(), request.getCategory());
        
        // 手动分页
        int total = list.size();
        int start = (request.getPageNum() - 1) * request.getPageSize();
        int end = Math.min(start + request.getPageSize(), total);
        
        List<ProductVO> voList = list.subList(start, end).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        
        return PageResult.of((long) request.getPageNum(), (long) request.getPageSize(), (long) total, voList);
    }
    
    @Override
    public ProductDetailVO getDetail(Long id) {
        Product product = productMapper.selectById(id);
        if (product == null) {
            throw new BusinessException(ResultCode.NOT_FOUND, "商品不存在");
        }
        
        ProductDetailVO vo = new ProductDetailVO();
        BeanUtils.copyProperties(product, vo);
        vo.setIsTop(product.getIsTop() == 1);
        
        // 查询商家信息
        MerchantVO merchant = merchantService.getDetailById(product.getMerchantId());
        vo.setMerchantNameZh(merchant.getNameZh());
        vo.setMerchantNameHk(merchant.getNameHk());
        
        // 查询图片
        List<ProductImage> images = productImageMapper.selectByProductId(id);
        for (ProductImage image : images) {
            if ("THUMBNAIL".equals(image.getImageType())) {
                if ("zh-Hans".equals(image.getLang())) {
                    vo.setThumbnailZh(image.getImageUrl());
                } else {
                    vo.setThumbnailHk(image.getImageUrl());
                }
            } else if ("CAROUSEL".equals(image.getImageType())) {
                if ("zh-Hans".equals(image.getLang())) {
                    vo.getCarouselZh().add(image.getImageUrl());
                } else {
                    vo.getCarouselHk().add(image.getImageUrl());
                }
            }
        }
        
        // 查询价格
        List<ProductPrice> prices = productPriceMapper.selectByProductId(id);
        for (ProductPrice price : prices) {
            if ("CNY".equals(price.getCurrency())) {
                vo.setFaceValueRmb(price.getFaceValue());
            } else {
                vo.setFaceValueHkd(price.getFaceValue());
            }
        }
        
        // 查询库存
        ProductStock stock = productStockMapper.selectByProductId(id);
        if (stock != null) {
            vo.setTotalStock(stock.getTotalStock());
            vo.setRemainStock(stock.getRemainStock());
            vo.setReceivedCount(stock.getReceivedCount());
            vo.setVerifiedCount(stock.getVerifiedCount());
            vo.setLimitPerUser(stock.getLimitPerUser());
            vo.setLimitPerDay(stock.getLimitPerDay());
            vo.setLimitPerMonth(stock.getLimitPerMonth());
        }
        
        // 查询使用规则
        ProductUsageRule rule = productUsageRuleMapper.selectByProductId(id);
        if (rule != null) {
            vo.setValidityType(rule.getValidityType());
            vo.setValidityDays(rule.getValidityDays());
            vo.setValidityStartDate(rule.getValidityStartDate());
            vo.setValidityEndDate(rule.getValidityEndDate());
            vo.setUnavailableType(rule.getUnavailableType());
            vo.setUsageScope(rule.getUsageScope());
        }
        
        // 查询适用门店
        List<ProductStoreRel> storeRels = productStoreRelMapper.selectByProductId(id);
        if (CollUtil.isNotEmpty(storeRels)) {
            List<Long> storeIds = storeRels.stream().map(ProductStoreRel::getStoreId).collect(Collectors.toList());
            vo.setApplicableStores(storeService.listByIds(storeIds));
        }
        
        return vo;
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long create(ProductRequest request) {
        // 校验商家
        MerchantVO merchant = merchantService.getDetailById(request.getMerchantId());
        
        // 保存商品基础信息
        Product product = new Product();
        BeanUtils.copyProperties(request, product);
        product.setProductNo(NoGenerator.generateProductNo());
        product.setCategory(merchant.getCategory());
        product.setRegion(merchant.getRegion());
        product.setIsTop(Boolean.TRUE.equals(request.getIsTop()) ? 1 : 0);
        
        // 设置状态
        if (Boolean.TRUE.equals(request.getSaveAsDraft())) {
            product.setStatus(ProductStatus.DRAFT.getCode());
        } else {
            product.setStatus(ProductStatus.PENDING.getCode());
        }
        
        productMapper.insert(product);
        Long productId = product.getId();
        
        // 保存图片
        saveImages(productId, request);
        
        // 保存价格
        savePrices(productId, request);
        
        // 保存库存
        saveStock(productId, request);
        
        // 保存使用规则
        saveUsageRule(productId, request);
        
        // 保存适用门店
        saveStoreRels(productId, request);
        
        return productId;
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(ProductRequest request) {
        Product product = productMapper.selectById(request.getId());
        if (product == null) {
            throw new BusinessException(ResultCode.NOT_FOUND, "商品不存在");
        }
        
        // 已下架商品不可编辑
        if (ProductStatus.OFF_SHELF.getCode().equals(product.getStatus())) {
            throw new BusinessException(ResultCode.PRODUCT_OFF_SHELF);
        }
        
        // 校验商家
        MerchantVO merchant = merchantService.getDetailById(request.getMerchantId());
        
        // 更新商品基础信息
        BeanUtils.copyProperties(request, product);
        product.setCategory(merchant.getCategory());
        product.setRegion(merchant.getRegion());
        product.setIsTop(Boolean.TRUE.equals(request.getIsTop()) ? 1 : 0);
        productMapper.update(product);
        
        Long productId = product.getId();
        
        // 删除并重新保存图片
        productImageMapper.deleteByProductId(productId);
        saveImages(productId, request);
        
        // 删除并重新保存价格
        productPriceMapper.deleteByProductId(productId);
        savePrices(productId, request);
        
        // 更新库存
        updateStock(productId, request);
        
        // 更新使用规则
        productUsageRuleMapper.deleteByProductId(productId);
        saveUsageRule(productId, request);
        
        // 删除并重新保存适用门店
        productStoreRelMapper.deleteByProductId(productId);
        saveStoreRels(productId, request);
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long copy(Long id) {
        ProductDetailVO detail = getDetail(id);
        ProductRequest request = new ProductRequest();
        BeanUtils.copyProperties(detail, request);
        request.setId(null);
        request.setSaveAsDraft(true);
        return create(request);
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void offline(Long id) {
        productMapper.updateStatus(id, ProductStatus.OFF_SHELF.getCode());
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateProductStatus() {
        LocalDateTime now = LocalDateTime.now();
        
        // 待上架 -> 已上架
        List<Product> pendingProducts = productMapper.selectByStatusAndTimeRange(
                ProductStatus.PENDING.getCode(), null, now, now);
        for (Product product : pendingProducts) {
            productMapper.updateStatus(product.getId(), ProductStatus.ON_SHELF.getCode());
        }
        
        // 已上架 -> 已下架（过期）
        List<Product> expiredProducts = productMapper.selectByStatusAndTimeRange(
                ProductStatus.ON_SHELF.getCode(), now, null, null);
        for (Product product : expiredProducts) {
            productMapper.updateStatus(product.getId(), ProductStatus.OFF_SHELF.getCode());
        }
    }
    
    private void saveImages(Long productId, ProductRequest request) {
        // 缩略图
        if (StrUtil.isNotBlank(request.getThumbnailZh())) {
            ProductImage thumbnailZh = new ProductImage();
            thumbnailZh.setProductId(productId);
            thumbnailZh.setLang("zh-Hans");
            thumbnailZh.setImageType("THUMBNAIL");
            thumbnailZh.setImageUrl(request.getThumbnailZh());
            productImageMapper.insert(thumbnailZh);
        }
        if (StrUtil.isNotBlank(request.getThumbnailHk())) {
            ProductImage thumbnailHk = new ProductImage();
            thumbnailHk.setProductId(productId);
            thumbnailHk.setLang("zh-Hant");
            thumbnailHk.setImageType("THUMBNAIL");
            thumbnailHk.setImageUrl(request.getThumbnailHk());
            productImageMapper.insert(thumbnailHk);
        }
        
        // 轮播图
        if (CollUtil.isNotEmpty(request.getCarouselZh())) {
            for (int i = 0; i < request.getCarouselZh().size(); i++) {
                ProductImage image = new ProductImage();
                image.setProductId(productId);
                image.setLang("zh-Hans");
                image.setImageType("CAROUSEL");
                image.setImageUrl(request.getCarouselZh().get(i));
                image.setSortOrder(i);
                productImageMapper.insert(image);
            }
        }
        if (CollUtil.isNotEmpty(request.getCarouselHk())) {
            for (int i = 0; i < request.getCarouselHk().size(); i++) {
                ProductImage image = new ProductImage();
                image.setProductId(productId);
                image.setLang("zh-Hant");
                image.setImageType("CAROUSEL");
                image.setImageUrl(request.getCarouselHk().get(i));
                image.setSortOrder(i);
                productImageMapper.insert(image);
            }
        }
    }
    
    private void savePrices(Long productId, ProductRequest request) {
        if (request.getFaceValueRmb() != null) {
            ProductPrice priceRmb = new ProductPrice();
            priceRmb.setProductId(productId);
            priceRmb.setCurrency("CNY");
            priceRmb.setFaceValue(request.getFaceValueRmb());
            productPriceMapper.insert(priceRmb);
        }
        if (request.getFaceValueHkd() != null) {
            ProductPrice priceHkd = new ProductPrice();
            priceHkd.setProductId(productId);
            priceHkd.setCurrency("HKD");
            priceHkd.setFaceValue(request.getFaceValueHkd());
            productPriceMapper.insert(priceHkd);
        }
    }
    
    private void saveStock(Long productId, ProductRequest request) {
        ProductStock stock = new ProductStock();
        stock.setProductId(productId);
        stock.setTotalStock(request.getTotalStock());
        stock.setRemainStock(request.getTotalStock());
        stock.setReceivedCount(0);
        stock.setVerifiedCount(0);
        stock.setLimitPerUser(request.getLimitPerUser() != null ? request.getLimitPerUser() : 0);
        stock.setLimitPerDay(request.getLimitPerDay() != null ? request.getLimitPerDay() : 0);
        stock.setLimitPerMonth(request.getLimitPerMonth() != null ? request.getLimitPerMonth() : 0);
        productStockMapper.insert(stock);
    }
    
    private void updateStock(Long productId, ProductRequest request) {
        ProductStock stock = productStockMapper.selectByProductId(productId);
        if (stock == null) {
            saveStock(productId, request);
            return;
        }
        
        // 校验库存不能小于已领取数量
        if (request.getTotalStock() < stock.getReceivedCount()) {
            throw new BusinessException(ResultCode.STOCK_LESS_THAN_RECEIVED);
        }
        
        // 更新剩余库存
        int diff = request.getTotalStock() - stock.getTotalStock();
        stock.setTotalStock(request.getTotalStock());
        stock.setRemainStock(stock.getRemainStock() + diff);
        stock.setLimitPerUser(request.getLimitPerUser() != null ? request.getLimitPerUser() : 0);
        stock.setLimitPerDay(request.getLimitPerDay() != null ? request.getLimitPerDay() : 0);
        stock.setLimitPerMonth(request.getLimitPerMonth() != null ? request.getLimitPerMonth() : 0);
        productStockMapper.update(stock);
    }
    
    private void saveUsageRule(Long productId, ProductRequest request) {
        ProductUsageRule rule = new ProductUsageRule();
        rule.setProductId(productId);
        rule.setValidityType(request.getValidityType());
        rule.setValidityDays(request.getValidityDays());
        rule.setValidityStartDate(request.getValidityStartDate());
        rule.setValidityEndDate(request.getValidityEndDate());
        rule.setUnavailableType(request.getUnavailableType());
        if (CollUtil.isNotEmpty(request.getUnavailableHolidayIds())) {
            rule.setUnavailableHolidayIds(request.getUnavailableHolidayIds().stream()
                    .map(String::valueOf).collect(Collectors.joining(",")));
        }
        rule.setUsageScope(request.getUsageScope());
        productUsageRuleMapper.insert(rule);
    }
    
    private void saveStoreRels(Long productId, ProductRequest request) {
        if (CollUtil.isEmpty(request.getApplicableStoreIds())) {
            return;
        }
        
        Product product = productMapper.selectById(productId);
        for (int i = 0; i < request.getApplicableStoreIds().size(); i++) {
            ProductStoreRel rel = new ProductStoreRel();
            rel.setProductId(productId);
            rel.setMerchantId(product.getMerchantId());
            rel.setStoreId(request.getApplicableStoreIds().get(i));
            rel.setSortOrder(i);
            productStoreRelMapper.insert(rel);
        }
    }
    
    private ProductVO convertToVO(Product product) {
        ProductVO vo = new ProductVO();
        BeanUtils.copyProperties(product, vo);
        
        // 查询商家名称
        MerchantVO merchant = merchantService.getDetailById(product.getMerchantId());
        if (merchant != null) {
            vo.setMerchantNameZh(merchant.getNameZh());
            vo.setMerchantNameHk(merchant.getNameHk());
        }
        
        // 查询缩略图
        List<ProductImage> images = productImageMapper.selectByProductId(product.getId());
        for (ProductImage image : images) {
            if ("THUMBNAIL".equals(image.getImageType()) && "zh-Hans".equals(image.getLang())) {
                vo.setThumbnailZh(image.getImageUrl());
                break;
            }
        }
        
        // 查询价格
        List<ProductPrice> prices = productPriceMapper.selectByProductId(product.getId());
        for (ProductPrice price : prices) {
            if ("CNY".equals(price.getCurrency())) {
                vo.setFaceValueRmb(price.getFaceValue().toString());
            } else if ("HKD".equals(price.getCurrency())) {
                vo.setFaceValueHkd(price.getFaceValue().toString());
            }
        }
        
        // 查询库存
        ProductStock stock = productStockMapper.selectByProductId(product.getId());
        if (stock != null) {
            vo.setTotalStock(stock.getTotalStock());
            vo.setRemainStock(stock.getRemainStock());
            vo.setReceivedCount(stock.getReceivedCount());
            vo.setVerifiedCount(stock.getVerifiedCount());
        }
        
        return vo;
    }
}
