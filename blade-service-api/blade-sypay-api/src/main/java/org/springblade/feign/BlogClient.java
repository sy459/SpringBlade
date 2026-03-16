package org.springblade.feign;

import org.springblade.common.constant.CommonConstant;
import org.springblade.core.tool.api.R;
import org.springblade.entity.Blog;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(
//定义Feign指向的service-id
	value = CommonConstant.APPLICATION_SYPAY_NAME,
	//定义hystrix配置类
	fallback = BlogClientFallback.class
)
public interface BlogClient {
	/**
	 * 接口前缀
	 */
	String API_PREFIX = "/api/blog";
	/**
	 * 获取详情
	 *
	 * @param id 主键
	 * @return
	 */
	@GetMapping(API_PREFIX + "/detail")
	R<Blog> detail(@RequestParam("id") Integer id);
}

