package org.springblade.merchant.vo;


import io.swagger.annotations.ApiModel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springblade.merchant.entity.MchApp;
import org.springblade.merchant.entity.MchInfo;

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel(value = "MchAppVo对象", description = "MchAppVo对象")
public class MchAppVo extends MchApp {
	private static final long serialVersionUID = 1L;
}
