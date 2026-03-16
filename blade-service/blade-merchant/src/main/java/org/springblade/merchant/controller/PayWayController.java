package org.springblade.merchant.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.AllArgsConstructor;
import org.springblade.core.boot.ctrl.BladeController;
import org.springblade.core.mp.support.Condition;
import org.springblade.core.mp.support.Query;
import org.springblade.core.tool.api.R;
import org.springblade.merchant.dto.MchAppDto;
import org.springblade.merchant.dto.PayWayDto;
import org.springblade.merchant.entity.MchApp;
import org.springblade.merchant.entity.PayWay;
import org.springblade.merchant.service.IPayWayService;
import org.springblade.merchant.vo.MchAppVo;
import org.springblade.merchant.vo.PayWayVo;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

/**
 * 控制器
 *
 *
 */
@RestController
@AllArgsConstructor
@RequestMapping("/pay/way")
@Api(value = "支付方式表", tags = "支付方式表")
public class PayWayController extends BladeController {

	private IPayWayService service;

//	oss-cn-hangzhou.aliyuncs.com

	/**
	 * 详情
	 */
	@GetMapping("/detail")
	@ApiOperationSupport(order = 1)
	@ApiOperation(value = "详情")
	public R<PayWayVo> detail(Long id) {
		final PayWay payWay = service.getById(id);
		final PayWayVo payWayVo = new PayWayVo();
		BeanUtils.copyProperties(payWay,payWayVo);
		return R.data(payWayVo);
	}


	/**
	 * 支付方式
	 */
	@GetMapping("/codeDetail")
	@ApiOperationSupport(order = 1)
	@ApiOperation(value = "支付方式")
	public R<List<PayWay>> codeDetail() {
		final List<PayWay> list = service.list();
//		final ArrayList<PayWayVo> voArrayList = new ArrayList<>();
//		BeanUtils.copyProperties(list,voArrayList);
		return R.data(list);
	}

	/**
	 * 分页
	 */
	@GetMapping("/list")
	@ApiOperationSupport(order = 2)
	@ApiOperation(value = "分页", notes = "传入PayWayDto")
	public R<IPage<PayWay>> list(PayWayDto dto, Query query) {
		IPage<PayWay> pages = service.page(Condition.getPage(query), Condition.getQueryWrapper(dto));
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
	@ApiOperation(value = "新增或修改", notes = "传入PayWayDto")
	public R submit(@Valid @RequestBody PayWayDto dto) {
		return R.status(service.saveOrUpdate(dto));
	}

	/**
	 * 删除
	 */
	@PostMapping("/remove")
	@ApiOperationSupport(order = 7)
	@ApiOperation(value = "逻辑删除", notes = "传入ids")
	public R remove(@ApiParam(value = "主键集合", required = true) @RequestParam("ids") List<Long> ids) {
		return R.status(service.removeByIds(ids));
	}

}
