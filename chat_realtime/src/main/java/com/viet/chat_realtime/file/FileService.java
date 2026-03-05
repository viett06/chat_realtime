package com.viet.chat_realtime.file;


import jakarta.annotation.Nonnull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static java.io.File.separator;
import static java.lang.System.currentTimeMillis;

@Service
@Slf4j
@RequiredArgsConstructor
public class FileService {

    @Value("${application.file.uploads.media-output-path}")
    private String fileUploadPath;

    public String saveFile(
            @Nonnull MultipartFile sourceFile,
            @Nonnull String userId
    ) {
        // tách file theo uesr
        final String fileUploadSubPath = "users" + separator + userId;
        // dua file vao path được định nghĩa
        return uploadFile(sourceFile, fileUploadSubPath);
    }

    private String uploadFile(
            @Nonnull MultipartFile sourceFile,
            @Nonnull String fileUploadSubPath
    ) {
        // tạo path đầy đủ
        final String finalUploadPath = fileUploadPath + separator + fileUploadSubPath;
        File targetFolder = new File(finalUploadPath);

        // tạo thư mục
        if (!targetFolder.exists()) {
            boolean folderCreated = targetFolder.mkdirs(); //mkdirs tạo cả thư mục cha nếu chưa tồn tại
            if (!folderCreated) {
                log.warn("Failed to create the target folder: " + targetFolder);
                return null;
                // Nếu tạo thư mục thất bại, log cảnh báo và trả về null
            }
        }
        // tạo tên file duy nhất không trùng
        final String fileExtension = getFileExtension(sourceFile.getOriginalFilename());
        // chuỗi path String thông thường java không hiểu trong thư viện xử lý file
        String targetFilePath = finalUploadPath + separator + currentTimeMillis() + "." + fileExtension;
        // chuẩn hoá đường dẫn dể thư viện java hiểu
        Path targetPath = Paths.get(targetFilePath);
        try {
            //Ghi byte array của file vào đường dẫn đích
            Files.write(targetPath, sourceFile.getBytes());
            log.info("File saved to: " + targetFilePath);
            return targetFilePath;
        } catch (IOException e) {
            log.error("File was not saved", e);
        }
        return null;
    }

    private String getFileExtension(String fileName) {
        if (fileName == null || fileName.isEmpty()) {
            return "";
        }
        int lastDotIndex = fileName.lastIndexOf(".");
        if (lastDotIndex == -1) {
            return "";
        }
        return fileName.substring(lastDotIndex + 1).toLowerCase();
    }
}
// luồng xử lý
//1. Tạo đường dẫn đầy đủ
//2. Tạo thư mục nếu chưa tồn tại
//3. Tạo tên file duy nhất
//4. Lưu file vật lý
//5. Trả về kết quả