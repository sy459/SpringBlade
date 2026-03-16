package org.springblade.merchant.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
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
import org.springblade.core.tool.utils.StringUtil;
import org.springblade.merchant.dto.IfParams;
import org.springblade.merchant.dto.PayInfoDto;
import org.springblade.merchant.dto.PayInterfaceConfigDto;
import org.springblade.merchant.dto.PayInterfaceDefineDto;
import org.springblade.merchant.entity.PayInterfaceConfig;
import org.springblade.merchant.entity.PayInterfaceDefine;
import org.springblade.merchant.model.params.NormalMchParams;
import org.springblade.merchant.service.IPayInterfaceConfigService;
import org.springblade.merchant.service.IPayInterfaceDefineService;
import org.springblade.merchant.vo.PayInterfaceConfigVo;
import org.springblade.merchant.vo.PayInterfaceDefineVo;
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
@RequestMapping("/pay/configs")
@Api(value = "支付接口配置参数表", tags = "支付接口配置参数表")
public class PayInterfaceConfigController extends BladeController {

	private IPayInterfaceConfigService service;

//	oss-cn-hangzhou.aliyuncs.com

	/**
	 * 详情
	 */
	@GetMapping("/detail")
	@ApiOperationSupport(order = 1)
	@ApiOperation(value = "详情")
	public R<PayInterfaceConfigVo> detail(Long id) {
		final PayInterfaceConfig interfaceConfig = service.getById(id);
		final PayInterfaceConfigVo vo = new PayInterfaceConfigVo();
		BeanUtils.copyProperties(interfaceConfig,vo);
		return R.data(vo);
	}


	/**
	 * 详情
	 */
	@GetMapping("/{infoId}/{ifCode}")
	@ApiOperationSupport(order = 1)
	@ApiOperation(value = "详情")
	public R<PayInfoDto> detail(@PathVariable(name = "infoId")String infoId,
										  @PathVariable(name = "ifCode")String ifCode
	) {
		final PayInterfaceConfig payInterfaceConfig = service.getOne(PayInterfaceConfig.gw()
			.eq(PayInterfaceConfig::getInfoId, infoId)
			.eq(PayInterfaceConfig::getIfCode, ifCode)
			.eq(PayInterfaceConfig::getInfoType, 3)
		);

		final PayInfoDto payInfoDto = new PayInfoDto();
		if (payInterfaceConfig == null){
			return R.data(201,payInfoDto,"支付配置参数为空，请配置");
		}

		//敏感数据的脱敏操作
		if (StringUtil.isNotBlank(payInterfaceConfig.getIfParams())){
			final NormalMchParams mchParams = NormalMchParams.factory(ifCode, payInterfaceConfig.getIfParams());
			if (mchParams != null){
				final String s = mchParams.deSenData();
				payInfoDto.setIfParams(JSON.parseObject(s, IfParams.class));
			}
		}
		payInfoDto.setIfCode(payInterfaceConfig.getIfCode());
		payInfoDto.setInfoId(payInterfaceConfig.getInfoId());
		payInfoDto.setStatus(payInterfaceConfig.getStatus());
		payInfoDto.setRemark(payInterfaceConfig.getRemark());

		return R.data(payInfoDto);
	}

	/**
	 * 分页
	 */
	@GetMapping("/list")
	@ApiOperationSupport(order = 2)
	@ApiOperation(value = "分页", notes = "传入PayInterfaceConfigDto")
	public R<IPage<PayInterfaceConfig>> list(PayInterfaceConfigDto dto, Query query) {
		IPage<PayInterfaceConfig> pages = service.page(Condition.getPage(query), Condition.getQueryWrapper(dto));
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
	public R submit(@Valid @RequestBody PayInterfaceConfigDto dto) {
		return R.status(service.saveOrUpdate(dto));
	}

	/**
	 * 新增或修改
	 */
	@PostMapping("/payOnSubmit")
	@ApiOperationSupport(order = 6)
	@ApiOperation(value = "新增或修改", notes = "传入PayWayDto")
	public R payOnSubmit(@Valid @RequestBody PayInfoDto dto) {
		return R.status(service.payOnSubmit(dto));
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
