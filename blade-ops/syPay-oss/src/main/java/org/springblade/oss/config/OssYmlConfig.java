package org.springblade.oss.config;

import com.google.gson.internal.$Gson$Types;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.NestedConfigurationProperty;
import org.springframework.stereotype.Component;

@Component
@Data
@ConfigurationProperties(prefix = "isys")
public class OssYmlConfig {

	@NestedConfigurationProperty
	private Oss oss;

	@Data
	public static class Oss{
		private String FilePublicPath;//公共读
		private String filePrivatePath;//私有读
		private String serviceType;//服务类型
		private String fileRootPath;//根路径
		private String url;
	}
}
