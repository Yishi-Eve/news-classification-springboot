package com.stitp.newsclassification.controller;
import com.stitp.newsclassification.common.Result;
import com.stitp.newsclassification.dto.ClassificationRequest;
import com.stitp.newsclassification.dto.ClassificationResponse;
import com.stitp.newsclassification.service.ClassificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/classify")
@RequiredArgsConstructor
@CrossOrigin // 解决跨域，方便 Vue 调试
public class ClassificationController {
    private final ClassificationService classificationService;
    @PostMapping
    public Result<ClassificationResponse> doClassify(@RequestBody ClassificationRequest request) {
        try {
            ClassificationResponse response = classificationService.classify(request);
            return Result.success(response);
        } catch (Exception e) {
            return Result.error("分类服务异常: " + e.getMessage());
        }
    }
}