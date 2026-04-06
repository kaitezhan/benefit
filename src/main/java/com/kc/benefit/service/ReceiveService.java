package com.kc.benefit.service;

import com.kc.benefit.common.result.PageResult;
import com.kc.benefit.dto.*;

/**
 * 领取服务接口
 */
public interface ReceiveService {
    
    /**
     * 领取权益
     */
    ReceiveResponseVO receive(Long productId, String memberPhone, ReceiveRequest request);
    
    /**
     * 查询我的权益列表
     */
    PageResult<ReceiveRecordVO> queryMyRecords(String memberPhone, MyRecordQueryRequest request);
    
    /**
     * 查询券码详情
     */
    ReceiveRecordVO getRecordDetail(Long recordId, String memberPhone);
}
