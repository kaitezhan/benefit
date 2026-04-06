package com.kc.benefit.service;

import com.kc.benefit.common.result.PageResult;
import com.kc.benefit.dto.*;

/**
 * 核销服务接口
 */
public interface VerifyService {
    
    /**
     * 核销券码
     */
    VerifyResponseVO verify(String verifierPhone, VerifyRequest request);
    
    /**
     * 检查是否为核销员
     */
    VerifierVO checkVerifier(String phone);
    
    /**
     * 查询核销员的核销记录
     */
    PageResult<ReceiveRecordVO> queryVerifierRecords(Long verifierId, VerifierRecordQueryRequest request);
}
