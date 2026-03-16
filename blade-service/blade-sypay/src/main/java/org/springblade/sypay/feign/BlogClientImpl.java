package org.springblade.sypay.feign;

import lombok.AllArgsConstructor;
import org.springblade.core.tool.api.R;
import org.springblade.entity.Blog;
import org.springblade.feign.BlogClient;
import org.springblade.sypay.service.IBlogService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class BlogClientImpl implements BlogClient {

	private IBlogService service;

	@Override
	@GetMapping(API_PREFIX + "/detail")
	public R<Blog> detail(Integer id) {
		int cnt = 100 / 0;
		return R.data(service.getById(id));
	}
}


