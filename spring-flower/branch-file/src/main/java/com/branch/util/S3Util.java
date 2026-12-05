package com.branch.util;

import com.branch.config.S3Properties;
import jakarta.annotation.PreDestroy;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.core.ResponseInputStream;
import software.amazon.awssdk.core.exception.SdkException;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.S3Configuration;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.InputStream;
import java.net.URI;

/**
 * MinIO 文件上传下载
 */
public class S3Util {

    private final S3Properties s3Properties;
    private final S3Client s3Client;

    public S3Util(S3Properties s3Properties) {
        this.s3Properties = s3Properties;
        this.s3Client = S3Client.builder()
                .endpointOverride(URI.create(s3Properties.getEndpoint()))
                .region(Region.US_EAST_1)
                .credentialsProvider(StaticCredentialsProvider.create(
                        AwsBasicCredentials.create(s3Properties.getAccessKeyId(), s3Properties.getAccessKeySecret())))
                .serviceConfiguration(S3Configuration.builder()
                        .pathStyleAccessEnabled(true)
                        .build())
                .build();
    }

    /**
     * @param contentLength 流长度，S3 协议要求上传前必须已知大小
     * @return 文件访问地址
     */
    public String uploadFile(String objectName, InputStream inputStream, long contentLength, String contentType) {
        PutObjectRequest request = PutObjectRequest.builder()
                .bucket(s3Properties.getBucketName())
                .key(objectName)
                .contentType(contentType)
                .build();
        try {
            s3Client.putObject(request, RequestBody.fromInputStream(inputStream, contentLength));
        } catch (SdkException e) {
            throw new IllegalStateException("S3 文件上传失败: " + objectName, e);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(s3Properties.getEndpoint().replaceAll("/+$", ""))
                .append("/")
                .append(s3Properties.getBucketName())
                .append("/")
                .append(objectName);
        return stringBuilder.toString();
    }

    /**
     * 获取对象流，调用方负责关闭
     */
    public ResponseInputStream<GetObjectResponse> getObject(String objectName) {
        GetObjectRequest request = GetObjectRequest.builder()
                .bucket(s3Properties.getBucketName())
                .key(objectName)
                .build();
        try {
            return s3Client.getObject(request);
        } catch (SdkException e) {
            throw new IllegalStateException("S3 文件下载失败: " + objectName, e);
        }
    }
}
