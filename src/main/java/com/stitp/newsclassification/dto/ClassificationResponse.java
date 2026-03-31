package com.stitp.newsclassification.dto;
import lombok.Data;
@Data
public class ClassificationResponse {
    private String label;    // 分类标签
    private Boolean success; // 是否成功
}