package com.branch.controller;

import com.branch.response.Result;
import com.branch.util.S3Util;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletResponse;
import software.amazon.awssdk.core.ResponseInputStream;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;

import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * S3 通用协议文件上传下载
 */
@RestController
@RequestMapping("/minio")
@Slf4j
public class FileController {

    @Autowired
    private S3Util s3Util;

    @PostMapping
    public ResponseEntity<Map<String, String>> upload(@RequestParam("file") MultipartFile file) {
        if (file == null || file.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        Map<String, String> fileResult = new HashMap<>();

        String originalFilename = file.getOriginalFilename();
        String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        String objectName = UUID.randomUUID() + extension;

        try (InputStream inputStream = file.getInputStream()) {
            String url = s3Util.uploadFile(objectName, inputStream, file.getSize(), file.getContentType());
            fileResult.put("url", url);
            fileResult.put("filename", originalFilename);
            log.info("文件上传成功: {} -> {}", originalFilename, url);
            return ResponseEntity.ok(fileResult);
        } catch (IOException e) {
            log.error("文件上传失败: {}", originalFilename, e);
            fileResult.put("error", "文件上传失败: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(fileResult);
        }
    }

    /**
     * 下载文件，fileName 为上传时返回 URL 中的对象名
     */
    @GetMapping
    public void download(String fileName, HttpServletResponse response) {
        try (ResponseInputStream<GetObjectResponse> inputStream = s3Util.getObject(fileName)) {
            String contentType = inputStream.response().contentType();
            response.setContentType(contentType == null ? "application/octet-stream" : contentType);
            String encodedFileName = URLEncoder.encode(fileName, StandardCharsets.UTF_8);
            response.setHeader("Content-Disposition", "attachment;filename=" + encodedFileName);
            StreamUtils.copy(inputStream, response.getOutputStream());
            response.flushBuffer();
            log.info("文件下载成功: {}", fileName);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
