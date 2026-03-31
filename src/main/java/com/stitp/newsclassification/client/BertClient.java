package com.stitp.newsclassification.client;
import com.stitp.newsclassification.dto.ClassificationRequest;
import com.stitp.newsclassification.dto.ClassificationResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
@FeignClient(name = "bert-service", url = "${ai-service.bert-url}")
public interface BertClient {
    @PostMapping("/bert/news/predict")
    ClassificationResponse predict(@RequestBody ClassificationRequest request);
}