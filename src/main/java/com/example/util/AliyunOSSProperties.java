package com.example.util;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "aliyun.oss")// 指定读取的配置文件前缀
public class AliyunOSSProperties {
    private String endpoint;
    private String bucketName;
    private String region;
    //名字要和配置文件一致
}
