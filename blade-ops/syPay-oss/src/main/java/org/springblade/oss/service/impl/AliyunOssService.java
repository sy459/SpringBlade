package org.springblade.oss.service.impl;

import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.aliyun.oss.model.GetObjectRequest;
import com.aliyun.oss.model.PutObjectRequest;
import org.springblade.oss.config.AliyunOssConfig;
import org.springblade.oss.enums.OssSavePlaceEnum;
import org.springblade.oss.service.IOssService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.PostConstruct;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;

@Service
@ConditionalOnProperty(name = "isys.oss.service-type",havingValue = "aliyun-oss")
public class AliyunOssService implements IOssService {

	@Autowired
	private AliyunOssConfig config;

	private OSS ossClient;

	@PostConstruct
	public void init(){
		ossClient = new OSSClientBuilder().build(config.getEndpoint(), config.getAccessKeyId(),config.getAccessKeySecret());
	}

	@Override
	public String fileUpload(OssSavePlaceEnum type, MultipartFile file, String saveDirAndName) {
		String bucketName = type == OssSavePlaceEnum.PUBLIC ? config.getPublicBucketName() : config.getPrivateBucketName();
		try {
			PutObjectRequest putObjectRequest = new PutObjectRequest(bucketName, saveDirAndName, file.getInputStream());
			ossClient.putObject(putObjectRequest);
			return "https://" + bucketName + "." + config.getEndpoint() + "/" + saveDirAndName;
		} catch (IOException e) {
			e.printStackTrace();
		}
		return saveDirAndName;
	}

	@Override
	public boolean download(OssSavePlaceEnum ossSavePlaceEnum, String source, String target) {
		String bucketName = ossSavePlaceEnum == OssSavePlaceEnum.PUBLIC ? config.getPublicBucketName() : config.getPrivateBucketName();
		ossClient.getObject(new GetObjectRequest(bucketName, source), new File(target));
		return true;
	}
}
