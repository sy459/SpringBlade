package org.springblade.oss.service;

import org.springblade.oss.enums.FileSaveTypeEnum;
import org.springblade.oss.enums.OssSavePlaceEnum;
import org.springframework.web.multipart.MultipartFile;

public interface IOssService {
	/**
	 * 文件上传
	 * @param type
	 * @param file
	 * @param saveDirAndName
	 * @return
	 */

	 String fileUpload(OssSavePlaceEnum type, MultipartFile file, String saveDirAndName);

	/**
	 * 文件下载
	 * @param ossSavePlaceEnum
	 * @param source
	 * @param target
	 * @return
	 */
	 boolean download(OssSavePlaceEnum ossSavePlaceEnum,String source, String target);
}
