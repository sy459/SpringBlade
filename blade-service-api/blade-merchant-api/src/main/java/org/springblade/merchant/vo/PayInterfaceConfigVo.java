package org.springblade.merchant.vo;


import io.swagger.annotations.ApiModel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springblade.merchant.entity.PayInterfaceConfig;
import org.springblade.merchant.entity.PayInterfaceDefine;

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel(value = "PayInterfaceConfigVo对象", description = "PayInterfaceConfigVo对象")
public class PayInterfaceConfigVo extends PayInterfaceConfig {
	private static final long serialVersionUID = 1L;
}
