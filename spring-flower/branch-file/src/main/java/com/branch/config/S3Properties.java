package com.branch.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * MinIO 存储配置（S3 协议）
 */
@Component
@Data
@ConfigurationProperties(prefix = "s3")
public class S3Properties {
    /** 服务地址，如 http://192.168.80.130:19000 */
    private String endpoint;
    private String accessKeyId;
    private String accessKeySecret;
    private String bucketName;
}
