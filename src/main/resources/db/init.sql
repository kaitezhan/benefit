-- 会员权益商品数据库初始化脚本
-- 创建数据库
CREATE DATABASE IF NOT EXISTS benefit DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE benefit;

-- 商家表
CREATE TABLE IF NOT EXISTS `merchant` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `merchant_no` varchar(20) NOT NULL COMMENT '商家编号: M+时间戳+随机数',
  `name_zh` varchar(20) NOT NULL COMMENT '商家名称(简体)',
  `name_hk` varchar(20) NOT NULL COMMENT '商家名称(繁体)',
  `intro_zh` varchar(200) DEFAULT NULL COMMENT '商家介绍(简体)',
  `intro_hk` varchar(200) DEFAULT NULL COMMENT '商家介绍(繁体)',
  `category` varchar(20) NOT NULL COMMENT '所属类目: RESTAURANT/COFFEE/BEAUTY/DAILY',
  `region` varchar(10) NOT NULL COMMENT '所属区域: HK/MAINLAND',
  `contact_name` varchar(20) NOT NULL COMMENT '联系人',
  `contact_phone` varchar(20) NOT NULL COMMENT '联系电话',
  `status` tinyint NOT NULL DEFAULT '1' COMMENT '状态: 0-禁用 1-启用',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '删除标记: 0-未删除 1-已删除',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `create_by` varchar(50) NOT NULL COMMENT '创建人',
  `update_by` varchar(50) NOT NULL COMMENT '更新人',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_merchant_no` (`merchant_no`),
  KEY `idx_category` (`category`),
  KEY `idx_region` (`region`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商家表';

-- 门店表
CREATE TABLE IF NOT EXISTS `merchant_store` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `store_no` varchar(20) NOT NULL COMMENT '门店编号: S+时间戳+随机数',
  `merchant_id` bigint unsigned NOT NULL COMMENT '商家ID',
  `name` varchar(50) NOT NULL COMMENT '门店名称',
  `address` varchar(200) NOT NULL COMMENT '门店地址',
  `image_url` varchar(500) NOT NULL COMMENT '门店图片URL',
  `fixed_code` varchar(6) NOT NULL COMMENT '固定核销码(6位数字)',
  `status` tinyint NOT NULL DEFAULT '1' COMMENT '状态: 0-禁用 1-启用',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '删除标记',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_store_no` (`store_no`),
  UNIQUE KEY `uk_merchant_code` (`merchant_id`, `fixed_code`),
  KEY `idx_merchant_id` (`merchant_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='门店表';

-- 核销员表
CREATE TABLE IF NOT EXISTS `verifier` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `verifier_no` varchar(20) NOT NULL COMMENT '核销员编号: V+时间戳+随机数',
  `name` varchar(20) NOT NULL COMMENT '姓名',
  `phone_code` varchar(5) NOT NULL COMMENT '手机区号: 86/852',
  `phone` varchar(20) NOT NULL COMMENT '手机号',
  `status` tinyint NOT NULL DEFAULT '1' COMMENT '状态: 0-禁用 1-启用',
  `remark` varchar(200) DEFAULT NULL COMMENT '备注',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '删除标记',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `create_by` varchar(50) NOT NULL,
  `update_by` varchar(50) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_verifier_no` (`verifier_no`),
  UNIQUE KEY `uk_phone` (`phone_code`, `phone`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='核销员表';

-- 核销员门店关联表
CREATE TABLE IF NOT EXISTS `verifier_store_rel` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `verifier_id` bigint unsigned NOT NULL COMMENT '核销员ID',
  `merchant_id` bigint unsigned NOT NULL COMMENT '商家ID',
  `store_id` bigint unsigned NOT NULL COMMENT '门店ID',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_verifier_store` (`verifier_id`, `store_id`),
  KEY `idx_verifier_id` (`verifier_id`),
  KEY `idx_merchant_id` (`merchant_id`),
  KEY `idx_store_id` (`store_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='核销员门店关联表';

-- 节假日表
CREATE TABLE IF NOT EXISTS `holiday` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `year` int NOT NULL COMMENT '年份',
  `name` varchar(20) NOT NULL COMMENT '节假日名称',
  `start_date` date NOT NULL COMMENT '开始日期',
  `end_date` date NOT NULL COMMENT '结束日期',
  `status` tinyint NOT NULL DEFAULT '1' COMMENT '状态: 0-禁用 1-启用',
  `remark` varchar(200) DEFAULT NULL COMMENT '备注',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '删除标记',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `create_by` varchar(50) NOT NULL,
  `update_by` varchar(50) NOT NULL,
  PRIMARY KEY (`id`),
  KEY `idx_year` (`year`),
  KEY `idx_status` (`status`),
  KEY `idx_date_range` (`start_date`, `end_date`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='节假日表';

-- 商品表
CREATE TABLE IF NOT EXISTS `product` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `product_no` varchar(20) NOT NULL COMMENT '商品编号: CP+自增ID',
  `name_zh` varchar(50) NOT NULL COMMENT '商品名称(简体)',
  `name_hk` varchar(50) NOT NULL COMMENT '商品名称(繁体)',
  `subtitle_zh` varchar(100) DEFAULT NULL COMMENT '副标题(简体)',
  `subtitle_hk` varchar(100) DEFAULT NULL COMMENT '副标题(繁体)',
  `usage_desc_zh` text COMMENT '使用说明(简体)',
  `usage_desc_hk` text COMMENT '使用说明(繁体)',
  `merchant_id` bigint unsigned NOT NULL COMMENT '商家ID',
  `category` varchar(20) NOT NULL COMMENT '所属类目(冗余字段)',
  `region` varchar(10) NOT NULL COMMENT '所属区域(冗余字段)',
  `code_type` varchar(20) NOT NULL COMMENT '券码生成方式: FIXED/AUTO',
  `shelf_start_time` datetime NOT NULL COMMENT '上架开始时间',
  `shelf_end_time` datetime NOT NULL COMMENT '上架结束时间',
  `sort_weight` int NOT NULL DEFAULT '0' COMMENT '排序权重 0-9999',
  `is_top` tinyint NOT NULL DEFAULT '0' COMMENT '是否置顶: 0-否 1-是',
  `status` tinyint NOT NULL DEFAULT '0' COMMENT '状态: 0-草稿 1-待上架 2-已上架 3-已下架 4-已售罄',
  `remark` varchar(200) DEFAULT NULL COMMENT '备注',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '删除标记',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `create_by` varchar(50) NOT NULL,
  `update_by` varchar(50) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_product_no` (`product_no`),
  KEY `idx_merchant_id` (`merchant_id`),
  KEY `idx_category` (`category`),
  KEY `idx_region` (`region`),
  KEY `idx_status` (`status`),
  KEY `idx_shelf_time` (`shelf_start_time`, `shelf_end_time`),
  KEY `idx_sort` (`is_top`, `sort_weight`, `create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品表';

-- 商品图片表
CREATE TABLE IF NOT EXISTS `product_image` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `product_id` bigint unsigned NOT NULL COMMENT '商品ID',
  `lang` varchar(10) NOT NULL COMMENT '语言: zh-Hans/zh-Hant',
  `image_type` varchar(20) NOT NULL COMMENT '图片类型: THUMBNAIL/CAROUSEL',
  `image_url` varchar(500) NOT NULL COMMENT '图片URL',
  `sort_order` int NOT NULL DEFAULT '0' COMMENT '排序序号',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_product_lang_type` (`product_id`, `lang`, `image_type`),
  KEY `idx_product_id` (`product_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品图片表';

-- 商品价格表
CREATE TABLE IF NOT EXISTS `product_price` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `product_id` bigint unsigned NOT NULL COMMENT '商品ID',
  `currency` varchar(10) NOT NULL COMMENT '币种: CNY/HKD',
  `face_value` decimal(10,2) NOT NULL COMMENT '面值',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_product_currency` (`product_id`, `currency`),
  KEY `idx_product_id` (`product_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品价格表';

-- 商品库存表
CREATE TABLE IF NOT EXISTS `product_stock` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `product_id` bigint unsigned NOT NULL COMMENT '商品ID',
  `total_stock` int NOT NULL COMMENT '库存总数量',
  `remain_stock` int NOT NULL COMMENT '剩余库存数量',
  `received_count` int NOT NULL DEFAULT '0' COMMENT '已领取数量',
  `verified_count` int NOT NULL DEFAULT '0' COMMENT '已核销数量',
  `limit_per_user` int NOT NULL DEFAULT '0' COMMENT '每人限领数量',
  `limit_per_day` int NOT NULL DEFAULT '0' COMMENT '每人每天限领数量',
  `limit_per_month` int NOT NULL DEFAULT '0' COMMENT '每人每月限领数量',
  `version` int NOT NULL DEFAULT '0' COMMENT '乐观锁版本号',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_product_id` (`product_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品库存表';

-- 商品使用规则表
CREATE TABLE IF NOT EXISTS `product_usage_rule` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `product_id` bigint unsigned NOT NULL COMMENT '商品ID',
  `validity_type` varchar(20) NOT NULL COMMENT '有效期类型: DAYS/PERIOD',
  `validity_days` int DEFAULT NULL COMMENT '有效期天数',
  `validity_start_date` date DEFAULT NULL COMMENT '有效期开始日期',
  `validity_end_date` date DEFAULT NULL COMMENT '有效期结束日期',
  `unavailable_type` varchar(50) DEFAULT NULL COMMENT '不可用日期类型',
  `unavailable_holiday_ids` varchar(500) DEFAULT NULL COMMENT '不可用节假日ID列表',
  `usage_scope` varchar(50) NOT NULL COMMENT '适用范围',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_product_id` (`product_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品使用规则表';

-- 商品适用门店关联表
CREATE TABLE IF NOT EXISTS `product_store_rel` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `product_id` bigint unsigned NOT NULL COMMENT '商品ID',
  `merchant_id` bigint unsigned NOT NULL COMMENT '商家ID',
  `store_id` bigint unsigned NOT NULL COMMENT '门店ID',
  `sort_order` int NOT NULL DEFAULT '0' COMMENT '排序序号',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_product_store` (`product_id`, `store_id`),
  KEY `idx_product_id` (`product_id`),
  KEY `idx_merchant_id` (`merchant_id`),
  KEY `idx_store_id` (`store_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品适用门店关联表';

-- 领取记录表
CREATE TABLE IF NOT EXISTS `receive_record` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `record_no` varchar(32) NOT NULL COMMENT '记录编号',
  `code_no` varchar(32) NOT NULL COMMENT '券码编号',
  `code_type` varchar(20) NOT NULL COMMENT '券码类型: FIXED/AUTO',
  `product_id` bigint unsigned NOT NULL COMMENT '商品ID',
  `merchant_id` bigint unsigned NOT NULL COMMENT '商家ID',
  `member_phone` varchar(20) NOT NULL COMMENT '会员手机号',
  `receive_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '领取时间',
  `validity_end_time` datetime NOT NULL COMMENT '有效期截止时间',
  `status` tinyint NOT NULL DEFAULT '0' COMMENT '状态: 0-未核销 1-已核销 2-已过期',
  `verify_time` datetime DEFAULT NULL COMMENT '核销时间',
  `verifier_id` bigint unsigned DEFAULT NULL COMMENT '核销员ID',
  `store_id` bigint unsigned DEFAULT NULL COMMENT '核销门店ID',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_record_no` (`record_no`),
  UNIQUE KEY `uk_code_no` (`code_no`),
  KEY `idx_product_id` (`product_id`),
  KEY `idx_merchant_id` (`merchant_id`),
  KEY `idx_member_phone` (`member_phone`),
  KEY `idx_status` (`status`),
  KEY `idx_receive_time` (`receive_time`),
  KEY `idx_verify_time` (`verify_time`),
  KEY `idx_validity_end` (`validity_end_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='领取记录表';

-- 领取记录快照表
CREATE TABLE IF NOT EXISTS `receive_record_snapshot` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `record_id` bigint unsigned NOT NULL COMMENT '领取记录ID',
  `product_no` varchar(20) NOT NULL COMMENT '商品编号',
  `product_name_zh` varchar(50) NOT NULL COMMENT '商品名称(简体)',
  `product_name_hk` varchar(50) NOT NULL COMMENT '商品名称(繁体)',
  `merchant_no` varchar(20) NOT NULL COMMENT '商家编号',
  `merchant_name_zh` varchar(20) NOT NULL COMMENT '商家名称(简体)',
  `merchant_name_hk` varchar(20) NOT NULL COMMENT '商家名称(繁体)',
  `category` varchar(20) NOT NULL COMMENT '所属类目',
  `region` varchar(10) NOT NULL COMMENT '所属区域',
  `face_value_rmb` decimal(10,2) DEFAULT NULL COMMENT '面值(RMB)',
  `face_value_hkd` decimal(10,2) DEFAULT NULL COMMENT '面值(HKD)',
  `verifier_name` varchar(20) DEFAULT NULL COMMENT '核销人姓名',
  `store_name` varchar(50) DEFAULT NULL COMMENT '核销门店名称',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_record_id` (`record_id`),
  KEY `idx_record_id` (`record_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='领取记录快照表';

-- 固定核销码记录表
CREATE TABLE IF NOT EXISTS `fixed_code_record` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `record_id` bigint unsigned NOT NULL COMMENT '领取记录ID',
  `store_id` bigint unsigned NOT NULL COMMENT '门店ID',
  `fixed_code` varchar(6) NOT NULL COMMENT '固定核销码',
  `product_id` bigint unsigned NOT NULL COMMENT '商品ID',
  `member_phone` varchar(20) NOT NULL COMMENT '会员手机号',
  `receive_time` datetime NOT NULL COMMENT '领取时间',
  `status` tinyint NOT NULL DEFAULT '0' COMMENT '状态: 0-未核销 1-已核销',
  `verify_time` datetime DEFAULT NULL COMMENT '核销时间',
  `verifier_id` bigint unsigned DEFAULT NULL COMMENT '核销员ID',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_store_code_product_member` (`store_id`, `fixed_code`, `product_id`, `member_phone`),
  KEY `idx_record_id` (`record_id`),
  KEY `idx_store_code` (`store_id`, `fixed_code`),
  KEY `idx_product_id` (`product_id`),
  KEY `idx_member_phone` (`member_phone`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='固定核销码记录表';

-- 核销记录表
CREATE TABLE IF NOT EXISTS `verify_record` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `verify_no` varchar(32) NOT NULL COMMENT '核销记录编号: VY+时间戳+随机数',
  `record_id` bigint unsigned NOT NULL COMMENT '领取记录ID',
  `code_no` varchar(32) NOT NULL COMMENT '券码编号',
  `code_type` varchar(20) NOT NULL COMMENT '券码类型: FIXED/AUTO',
  `product_id` bigint unsigned NOT NULL COMMENT '商品ID',
  `merchant_id` bigint unsigned NOT NULL COMMENT '商家ID',
  `verifier_id` bigint unsigned NOT NULL COMMENT '核销员ID',
  `verifier_name` varchar(20) NOT NULL COMMENT '核销员姓名(快照)',
  `verifier_phone` varchar(20) NOT NULL COMMENT '核销员手机号',
  `store_id` bigint unsigned NOT NULL COMMENT '核销门店ID',
  `store_name` varchar(50) NOT NULL COMMENT '核销门店名称(快照)',
  `member_phone` varchar(20) NOT NULL COMMENT '会员手机号',
  `verify_type` varchar(20) NOT NULL COMMENT '核销方式: SCAN(扫码)/INPUT(输入)',
  `verify_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '核销时间',
  `product_name_zh` varchar(50) NOT NULL COMMENT '商品名称(简体快照)',
  `product_name_hk` varchar(50) NOT NULL COMMENT '商品名称(繁体快照)',
  `merchant_name_zh` varchar(20) NOT NULL COMMENT '商家名称(简体快照)',
  `merchant_name_hk` varchar(20) NOT NULL COMMENT '商家名称(繁体快照)',
  `face_value` decimal(10,2) DEFAULT NULL COMMENT '面值(快照)',
  `currency` varchar(10) DEFAULT NULL COMMENT '币种(快照)',
  `remark` varchar(200) DEFAULT NULL COMMENT '备注',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_verify_no` (`verify_no`),
  UNIQUE KEY `uk_record_id` (`record_id`),
  KEY `idx_code_no` (`code_no`),
  KEY `idx_product_id` (`product_id`),
  KEY `idx_merchant_id` (`merchant_id`),
  KEY `idx_verifier_id` (`verifier_id`),
  KEY `idx_store_id` (`store_id`),
  KEY `idx_member_phone` (`member_phone`),
  KEY `idx_verify_time` (`verify_time`),
  KEY `idx_verifier_time` (`verifier_id`, `verify_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='核销记录表';

-- 操作日志表
CREATE TABLE IF NOT EXISTS `operation_log` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `module` varchar(50) NOT NULL COMMENT '操作模块',
  `action` varchar(50) NOT NULL COMMENT '操作动作',
  `target_type` varchar(50) NOT NULL COMMENT '操作对象类型',
  `target_id` bigint unsigned NOT NULL COMMENT '操作对象ID',
  `target_desc` varchar(200) DEFAULT NULL COMMENT '操作对象描述',
  `before_data` json DEFAULT NULL COMMENT '操作前数据',
  `after_data` json DEFAULT NULL COMMENT '操作后数据',
  `operator` varchar(50) NOT NULL COMMENT '操作人',
  `operator_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '操作时间',
  `ip` varchar(50) DEFAULT NULL COMMENT '操作IP',
  PRIMARY KEY (`id`),
  KEY `idx_module` (`module`),
  KEY `idx_target` (`target_type`, `target_id`),
  KEY `idx_operator_time` (`operator_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='操作日志表';
