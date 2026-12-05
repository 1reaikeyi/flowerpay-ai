package com.branch.config;


import com.branch.framework.properties.AliOssProperties;
import com.branch.util.AliOssUtil;
import com.branch.util.S3Util;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OssConfig {
    @Bean
    public AliOssUtil aliOssUtil(AliOssProperties aliOssProperties) {
        return new AliOssUtil(aliOssProperties);
    }

    @Bean
    public S3Util s3Util(S3Properties s3Properties) {
        return new S3Util(s3Properties);
    }
}
