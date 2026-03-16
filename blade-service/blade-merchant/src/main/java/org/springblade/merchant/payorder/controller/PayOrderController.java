package org.springblade.merchant.payorder.controller;

import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springblade.core.tool.api.R;
import org.springblade.merchant.entity.MchApp;
import org.springblade.merchant.payorder.dto.UnifiedOrder;
import org.springblade.merchant.payorder.rqrs.payorder.UnifiedOrderRQ;
import org.springblade.merchant.payorder.service.IPayOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

/**
 * 控制器
 *
 *
 */
@RestController
@AllArgsConstructor
@RequestMapping("/pay/order")
@Api(value = "部门", tags = "部门")
public class PayOrderController {

	@Autowired
	IPayOrderService service;

	/**
	 * 支付
	 */
	@PostMapping("/api/pay/unifiedOrder")
	@ApiOperationSupport(order = 6)
	@ApiOperation(value = "新增或修改", notes = "传入mchApp")
	public R unifiedOrder(@Valid @RequestBody UnifiedOrderRQ dto) {
		return service.pay(dto);
	}
}
