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
import org.springblade.merchant.dto.PayInterfaceDefineDto;
import org.springblade.merchant.dto.PayWayDto;
import org.springblade.merchant.entity.PayInterfaceDefine;
import org.springblade.merchant.entity.PayWay;
import org.springblade.merchant.service.IPayInterfaceDefineService;
import org.springblade.merchant.service.IPayWayService;
import org.springblade.merchant.vo.PayInterfaceDefineVo;
import org.springblade.merchant.vo.PayWayVo;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * 控制器
 *
 *
 */
@RestController
@AllArgsConstructor
@RequestMapping("/pay/config")
@Api(value = "支付接口定义表", tags = "支付接口定义表")
public class PayInterfaceDefineController extends BladeController {

	private IPayInterfaceDefineService service;

//	oss-cn-hangzhou.aliyuncs.com

	/**
	 * 详情
	 */
	@GetMapping("/detail")
	@ApiOperationSupport(order = 1)
	@ApiOperation(value = "详情")
	public R<PayInterfaceDefineVo> detail(Long id) {
		final PayInterfaceDefine payInterfaceDefine = service.getById(id);
		final PayInterfaceDefineVo vo = new PayInterfaceDefineVo();
		BeanUtils.copyProperties(payInterfaceDefine,vo);
		return R.data(vo);
	}

	/**
	 * 分页
	 */
	@GetMapping("/list")
	@ApiOperationSupport(order = 2)
	@ApiOperation(value = "分页", notes = "传入PayWayDto")
	public R<IPage<PayInterfaceDefine>> list(PayInterfaceDefineDto dto, Query query) {
		IPage<PayInterfaceDefine> pages = service.page(Condition.getPage(query), Condition.getQueryWrapper(dto));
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
	public R submit(@Valid @RequestBody PayInterfaceDefineDto dto) {
		return R.status(service.submit(dto));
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
