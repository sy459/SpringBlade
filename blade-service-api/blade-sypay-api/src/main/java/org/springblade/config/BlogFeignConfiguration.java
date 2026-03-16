package org.springblade.config;

import org.springblade.feign.BlogClientFallback;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BlogFeignConfiguration {

	@Bean
	public BlogClientFallback blogClientFallback(){
		return new BlogClientFallback();
	}
}
