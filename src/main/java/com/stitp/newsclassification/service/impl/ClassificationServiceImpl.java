package com.stitp.newsclassification.service.impl;
import com.stitp.newsclassification.client.BertClient;
import com.stitp.newsclassification.client.SvmClient;
import com.stitp.newsclassification.dto.ClassificationRequest;
import com.stitp.newsclassification.dto.ClassificationResponse;
import com.stitp.newsclassification.service.ClassificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
@Service
@RequiredArgsConstructor
public class ClassificationServiceImpl implements ClassificationService {
    private final SvmClient svmClient;
    private final BertClient bertClient;
    @Override
    public ClassificationResponse classify(ClassificationRequest request) {
        String modelId = request.getModel_id();

        // 根据model_id决定调用哪个微服务
        if (modelId != null && modelId.toLowerCase().contains("svm")) {
            // 调用SVM微服务
            return svmClient.classify(request);
        } else if (modelId != null && modelId.toLowerCase().contains("bert")) {
            // 调用BERT微服务
            return bertClient.predict(request);
        } else {
            // 默认或错误处理
            throw new IllegalArgumentException("不支持的model_id: " + modelId);
        }
    }
}