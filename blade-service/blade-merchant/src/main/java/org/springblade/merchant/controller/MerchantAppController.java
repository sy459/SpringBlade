package org.springblade.merchant.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.AllArgsConstructor;
import org.springblade.core.boot.ctrl.BladeController;
import org.springblade.core.log.exception.ServiceException;
import org.springblade.core.mp.support.Condition;
import org.springblade.core.mp.support.Query;
import org.springblade.core.secure.BladeUser;
import org.springblade.core.secure.utils.SecureUtil;
import org.springblade.core.tool.api.R;
import org.springblade.merchant.dto.MchAppDto;
import org.springblade.merchant.entity.MchApp;
import org.springblade.merchant.entity.MchInfo;
import org.springblade.merchant.service.IMerchantAppService;
import org.springblade.merchant.service.IMerchantService;
import org.springblade.merchant.vo.MchAppVo;
import org.springblade.merchant.vo.MchInfoVo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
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
@RequestMapping("/app")
@Api(value = "部门", tags = "部门")
public class MerchantAppController extends BladeController {

	private IMerchantAppService service;

	@Autowired
	IMerchantService merchantService;

	/**
	 * 详情
	 */
	@GetMapping("/detail")
	@ApiOperationSupport(order = 1)
	@ApiOperation(value = "详情")
	public R<MchAppVo> detail(Long id) {
		final MchApp mchApp = service.getById(id);
		final MchAppVo mchAppVo = new MchAppVo();
		BeanUtils.copyProperties(mchApp,mchAppVo);
		return R.data(mchAppVo);
	}

	/**
	 * 详情
	 */
	@GetMapping("/list/byMerNo")
	@ApiOperationSupport(order = 1)
	@ApiOperation(value = "详情")
	public R<List<MchApp>> listByMerNo() {
		final BladeUser user = SecureUtil.getUser();
		if (!"000000".equals(user.getTenantId())){
			final MchInfo mchInfo = merchantService.getOne(MchInfo.gw()
				.eq(MchInfo::getAccount, user.getAccount())
				.eq(MchInfo::getTelnet, user.getTenantId())
			);

			if (mchInfo == null){
				throw new ServiceException("当前商户不存在商户应用");
			}
			final List<MchApp> list = service.list(MchApp.gw().eq(MchApp::getMerchantNo, mchInfo.getMerchantNo()));
			return R.data(list);
		}else{
			final List<MchApp> list = service.list();
			return R.data(list);
		}

	}

	/**
	 * 分页
	 */
	@GetMapping("/list")
	@ApiOperationSupport(order = 2)
	@ApiOperation(value = "分页", notes = "传入mchApp")
	public R<IPage<MchApp>> list(MchApp mchApp, Query query) {
//		IPage<MchApp> pages = service.page(Condition.getPage(query), Condition.getQueryWrapper(mchApp));
		IPage<MchApp> pages = service.listPages(merchantService,mchApp, query);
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
	@ApiOperation(value = "新增或修改", notes = "传入mchApp")
	public R submit(@Valid @RequestBody MchApp mchApp) {
		return R.status(service.saveOrUpdate(mchApp));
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
