package org.springblade.merchant.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.AllArgsConstructor;
import org.springblade.core.boot.ctrl.BladeController;
import org.springblade.core.mp.support.Condition;
import org.springblade.core.mp.support.Query;
import org.springblade.core.secure.utils.SecureUtil;
import org.springblade.core.tool.api.R;
import org.springblade.merchant.entity.MchInfo;
import org.springblade.merchant.service.IMerchantService;
import org.springblade.merchant.vo.MchInfoVo;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.sql.Date;
import java.util.List;

/**
 * 控制器
 *
 *
 */
@RestController
@AllArgsConstructor
@RequestMapping("/merchant")
@Api(value = "部门", tags = "部门")
public class MerchantController extends BladeController {

	private IMerchantService service;

	/**
	 * 详情
	 */
	@GetMapping("/detail")
	@ApiOperationSupport(order = 1)
	@ApiOperation(value = "详情")
	public R<MchInfoVo> detail(Long id) {
		final MchInfo mchInfo = service.getById(id);
		final MchInfoVo mchInfoVo = new MchInfoVo();
		BeanUtils.copyProperties(mchInfo,mchInfoVo);
		return R.data(mchInfoVo);
	}

	/**
	 * 分页
	 */
	@GetMapping("/list")
	@ApiOperationSupport(order = 2)
	@ApiOperation(value = "分页", notes = "传入merchant")
	public R<IPage<MchInfo>> list(MchInfo mchInfo, Query query) {
		IPage<MchInfo> pages = service.page(Condition.getPage(query), Condition.getQueryWrapper(mchInfo));
//		final IPage<MchInfoVo> page = new Page();
//
//		BeanUtils.copyProperties(pages,page);
		return R.data(pages);
	}

//	/**
//	 * 新增
//	 */
//	@PostMapping("/save")
//	@ApiOperationSupport(order = 4)
//	@ApiOperation(value = "新增", notes = "传入merchant")
//	public R save(@Valid @RequestBody MchInfo mchInfo) {
//
//		return R.status(service.save(mchInfo));
//	}

	/**
	 * 新增或修改
	 */
	@PostMapping("/submit")
	@ApiOperationSupport(order = 6)
	@ApiOperation(value = "新增或修改", notes = "传入mchInfo")
	public R submit(@Valid @RequestBody MchInfo mchInfo) {
		return R.status(service.submit(mchInfo));
	}

	/**
	 * 删除
	 */
	@PostMapping("/remove")
	@ApiOperationSupport(order = 7)
	@ApiOperation(value = "逻辑删除", notes = "传入ids")
	public R remove(@ApiParam(value = "主键集合", required = true) @RequestParam("ids") List<Long> ids) {
		return R.status(service.deleteByIds(ids));
	}

//	/**
//	 * 提交或更新
//	 * @param dto
//	 * @return
//	 */
//	@PostMapping("/submit")
//	public R<String> saveOrUpdate(@RequestBody MchInfoDto dto){
//		final MchInfo mchInfo = new MchInfo();
//		BeanUtils.copyProperties(dto,mchInfo);
//		mchInfo.setMerchantNo("123");
//		mchInfo.setCreateTime(new Date(System.currentTimeMillis()));
//		final boolean save = service.saveOrUpdate(mchInfo);
//		return save ? R.success("提交成功") : R.success("提交失败");
//	}
//
//	/**
//	 * 查询
//	 * @return
//	 */
//	@GetMapping("/list")
//	public R<List<MchInfo>> list(){
//		List<MchInfo> infoList = service.list();
//		return R.data(infoList);
//	}
//
//
//
//	@PostMapping("/remove")
//	public R<String> remove(@RequestParam("ids") List<Long> ids){
//		final boolean save = service.removeByIds(ids);
//		return save ? R.success("删除成功") : R.success("删除失败");
//	}
}
