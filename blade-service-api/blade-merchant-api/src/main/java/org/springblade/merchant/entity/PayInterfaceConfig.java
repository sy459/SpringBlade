package org.springblade.merchant.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springblade.core.mp.base.BaseEntity;

import java.math.BigDecimal;

/**
 * 支付接口定义表实体类
 */
@Data
@TableName("t_pay_interface_config")
@ApiModel(description = "支付接口配置参数表")
public class PayInterfaceConfig extends BaseEntity {

	private static final long serialVersionUID = 1L;

	public static final LambdaQueryWrapper<PayInterfaceConfig> gw(){
		return new LambdaQueryWrapper();
	}

	/**
	 * 主键ID
	 */
	@ApiModelProperty(value = "主键")
	@TableId(type = IdType.AUTO)
	@JsonSerialize(using = ToStringSerializer.class)
	private Long id;

	/**
	 * 接口代码
	 */
	@ApiModelProperty(value = "接口代码")
	private int infoType;

	/**
	 * 接口名称
	 */
	@ApiModelProperty(value = "接口名称")
	private String infoId;


	/**
	 * 是否支持普通商户模式: 0-不支持, 1-支持
	 */
	@ApiModelProperty(value = "否支持普通商户模式")
	private String ifCode;


	/**
	 * 商户状态: 0-正常, 1-停用
	 */
	@ApiModelProperty(value = "是否已删除")
	private String ifParams;


	/**
	 * 是否支持服务商子商户模式: 0-不支持, 1-支持
	 */
	@ApiModelProperty(value = "是否支持服务商子商户模式")
	private BigDecimal ifRate;

	/**
	 * 备注
	 */
	@ApiModelProperty(value = "备注")
	private String remark;

	/**
	 * 应用状态: 0-停用, 1-正常
	 */
	@ApiModelProperty(value = "应用状态")
	private Integer status;

//	/**
//	 * 创建时间
//	 */
//	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
//	@TableField("create_time")
//	@ApiModelProperty(value = "创建时间")
//	private Date createTime;
//
//	/**
//	 * 更新时间
//	 */
//	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
//	@TableField("update_time")
//	@ApiModelProperty(value = "更新时间")
//	private Date updateTime;

}
