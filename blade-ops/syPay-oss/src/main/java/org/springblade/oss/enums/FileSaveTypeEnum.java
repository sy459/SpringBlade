package org.springblade.oss.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum  FileSaveTypeEnum {

	LOCAL("local"),
	ALIYUN_OSS("aliyun-oss");

	String type;

}
