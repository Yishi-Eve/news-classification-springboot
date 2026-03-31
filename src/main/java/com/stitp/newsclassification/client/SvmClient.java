package com.stitp.newsclassification.client;
import com.stitp.newsclassification.dto.ClassificationRequest;
import com.stitp.newsclassification.dto.ClassificationResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
@FeignClient(name = "svm-service", url = "${ai-service.svm-url}")
public interface SvmClient {
    @PostMapping("/api/classify")
    ClassificationResponse classify(@RequestBody ClassificationRequest request);
}