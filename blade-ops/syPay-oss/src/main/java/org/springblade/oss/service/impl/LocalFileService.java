package org.springblade.oss.service.impl;

import org.springblade.oss.config.OssYmlConfig;
import org.springblade.oss.enums.OssSavePlaceEnum;
import org.springblade.oss.service.IOssService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@Service
@ConditionalOnProperty(name = "isys.oss.service-type",havingValue = "local")
public class LocalFileService implements IOssService {

	@Autowired
	private OssYmlConfig ossYmlConfig;

	@Override
	public String fileUpload(OssSavePlaceEnum type, MultipartFile file, String saveDirAndName) {
		String savePath = type == OssSavePlaceEnum.PUBLIC ? ossYmlConfig.getOss().getFilePublicPath() : ossYmlConfig.getOss().getFilePrivatePath();
		final File saveFile = new File(savePath + File.separator + saveDirAndName);
		final File dir = saveFile.getParentFile();
		if (!dir.exists()){
			final boolean mkdir = dir.mkdirs();
		}
		try {
			file.transferTo(saveFile);
		} catch (IOException e) {
			e.printStackTrace();
		}

		return ossYmlConfig.getOss().getUrl() + "/" + saveDirAndName;
	}

	@Override
	public boolean download(OssSavePlaceEnum ossSavePlaceEnum, String source, String target) {
		return false;
	}
}
