package com.stitp.newsclassification.service;
import com.stitp.newsclassification.dto.ClassificationRequest;
import com.stitp.newsclassification.dto.ClassificationResponse;
public interface ClassificationService {
    /**
     * 统一分类接口
     * @param request 分类请求参数
     * @return 分类响应
     */
    ClassificationResponse classify(ClassificationRequest request);
}