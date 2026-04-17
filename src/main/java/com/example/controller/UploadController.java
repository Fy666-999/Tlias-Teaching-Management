package com.example.controller;

import com.example.pojo.Result;
import com.example.util.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController {
    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;
    /**
     * 上传文件 - 参数名file
     * 避免重复文件名覆盖，每次使用新随机名字
     */
    @PostMapping("/upload")
    public Result upload(String name, Integer age , MultipartFile file) throws Exception {
        log.info("上传文件：{}, {}, {}", name, age, file);
        if(!file.isEmpty()){
           /* String originalFilename = file.getOriginalFilename();
            String extName = originalFilename.substring(originalFilename.lastIndexOf("."));//获取文件后缀名
            String newFileName = UUID.randomUUID().toString().replace("-", "") + extName;
*/
            //            file.transferTo(new File("E:\\image\\" + newFileName));
            String url = aliyunOSSOperator.upload(file.getBytes(),file.getOriginalFilename());
            return Result.success(url);
        }
        return Result.error("上传失败");

    }

}
