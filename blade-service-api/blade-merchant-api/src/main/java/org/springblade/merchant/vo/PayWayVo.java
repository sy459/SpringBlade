package org.springblade.merchant.vo;


import io.swagger.annotations.ApiModel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springblade.merchant.entity.MchApp;
import org.springblade.merchant.entity.PayWay;

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel(value = "PayWayVo对象", description = "PayWayVo对象")
public class PayWayVo extends PayWay {
	private static final long serialVersionUID = 1L;
}
