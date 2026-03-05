package com.viet.chat_realtime.file;


import io.micrometer.common.util.StringUtils;
import lombok.extern.slf4j.Slf4j;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Slf4j
public class FileUtils {
    private FileUtils(){};

    //read file
    public static byte[] readFileFromLocation(String fileUrl){
        if (StringUtils.isBlank(fileUrl)){
            return new byte[0];

        }
        try{
            // một cách cổ điển để chuyển string sang path cho java hiểu
            Path filePath = new File(fileUrl).toPath();
            // trả về dữu liệu bằng cách đọc toàn bộ nội dung và đưa vào một mảng byte[]
            return Files.readAllBytes(filePath);
        } catch (IOException e){
            log.warn("Nou file found in the path {}", fileUrl);
        }
        return new byte[0];

    }
}
