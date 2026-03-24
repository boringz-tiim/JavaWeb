package com.example.tails.controller;

import com.example.tails.pojo.Result;
import com.example.tails.utils.AliOSSUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@RestController
@Slf4j
public class UploadController {
//    @PostMapping("/upload")
//    public Result upload(String username, Integer age, MultipartFile image) throws IOException {
//        log.info("文件上传:{},{},{}",username,age,image);
//        String originalFilename=image.getOriginalFilename();
//        //构造唯一的 文件名---uuid 通用唯一识别码
//        int index=originalFilename.lastIndexOf(".");
//        String extname=originalFilename.substring(index);
//        String newFileName= UUID.randomUUID().toString()+extname;
//        log.info("新的文件名:{}",newFileName);
//        //获取原始文件名
//        //将文件存储在特定的磁盘目录下
//        image.transferTo(new File("D:\\images\\"+newFileName));
//        return Result.success();
//    }
    @Autowired
    AliOSSUtils aliOSSUtils;
    @PostMapping("/upload")
        public Result upload(@RequestParam("image") MultipartFile image) throws IOException {
        log.info("文件上传，文件名:{}",image.getOriginalFilename());
        //调用阿里云oss工具类进行文件上传
        String url=aliOSSUtils.upload(image);
        log.info("文件上传成功，文件访问的url：{}",url);
        return Result.success(url);
    }

}
