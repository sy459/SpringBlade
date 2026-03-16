package org.springblade.merchant.vo;


import io.swagger.annotations.ApiModel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springblade.merchant.entity.MchInfo;

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel(value = "MchInfoVo对象", description = "MchInfoVo对象")
public class MchInfoVo extends MchInfo {
	private static final long serialVersionUID = 1L;
}
