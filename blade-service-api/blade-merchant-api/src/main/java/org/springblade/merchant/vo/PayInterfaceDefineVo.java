package org.springblade.merchant.vo;


import io.swagger.annotations.ApiModel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springblade.merchant.entity.MchApp;
import org.springblade.merchant.entity.PayInterfaceDefine;

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel(value = "PayInterfaceDefineVo对象", description = "PayInterfaceDefineVo对象")
public class PayInterfaceDefineVo extends PayInterfaceDefine {
	private static final long serialVersionUID = 1L;
}
