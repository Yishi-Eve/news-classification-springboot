package com.stitp.newsclassification.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClassificationRequest {
    private Integer category;    // 领域分类：0-新闻, 1-医学, 2-科技
    private String model_id;     // 模型标识符，如 "svm_news", "bert_news"
    private Integer format;      // 输出格式：0-JSON
    private String data;         // 待分类的文本内容
}
