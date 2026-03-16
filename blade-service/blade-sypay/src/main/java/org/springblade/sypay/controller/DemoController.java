package org.springblade.sypay.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.AllArgsConstructor;
import org.springblade.core.mp.support.Condition;
import org.springblade.core.mp.support.Query;
import org.springblade.core.secure.annotation.PreAuth;
import org.springblade.core.tool.api.R;
import org.springblade.core.tool.utils.Func;
import org.springblade.entity.Blog;
import org.springblade.sypay.service.IBlogService;
import org.springframework.web.bind.annotation.*;
import springfox.documentation.annotations.ApiIgnore;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api")
@AllArgsConstructor
public class DemoController {

	private IBlogService service;

	@PreAuth("hasRole('administrator')")
	@GetMapping("info")
	public String info(String name) {
		return "Hello, My Name Is: " + name;
	}

	/**
	 * 详情
	 */
	@GetMapping("/detail")
	public R<Blog> detail(Integer id) {
		Blog detail = service.getById(id);
		return R.data(detail);
	}


	/**
	 * 新增
	 */
	@PostMapping("/save")
	public R save(@RequestBody Blog blog) {
		return R.status(service.save(blog));
	}

	/**
	 * 删除
	 */
	@PostMapping("/remove")
	public R remove(@RequestParam String ids) {
		return R.status(service.removeByIds(Func.toIntList(ids)));
	}

	/**
	 * 查询多条
	 */
	@GetMapping("/list")
	public R<List<Blog>> list(Blog blog) {
		List<Blog> list = service.list(Condition.getQueryWrapper(blog));
		return R.data(list);
	}

	/**
	 * 分页
	 */
	@GetMapping("/page")
	public R<IPage<Blog>> page(@ApiIgnore @RequestParam Map<String, Object> blog, Query query) {
		IPage<Blog> pages = service.page(Condition.getPage(query), Condition.getQueryWrapper(blog, Blog.class));
		return R.data(pages);
	}





}
