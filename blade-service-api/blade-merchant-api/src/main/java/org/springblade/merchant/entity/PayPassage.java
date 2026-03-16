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
 * 商户支付通道表实体类
 */
@Data
@TableName("t_mch_pay_passage")
@ApiModel(description = "商户支付通道表")
public class PayPassage extends BaseEntity {

	private static final long serialVersionUID = 1L;

	public static final LambdaQueryWrapper<PayPassage> gw(){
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
	 * 支付方式代码
	 */
	@ApiModelProperty(value = "支付方式代码")
	private String wayCode;

	/**
	 * 支付方式代码
	 */
	@ApiModelProperty(value = "支付方式代码")
	private String ifCode;

	/**
	 * 支付方式名称
	 */
	@ApiModelProperty(value = "支付方式名称")
	private String appId;

	/**
	 * 支付方式名称
	 */
	@ApiModelProperty(value = "支付方式名称")
	private String mchNo;

	/**
	 * 支付方式名称
	 */
	@ApiModelProperty(value = "支付方式名称")
	private BigDecimal rate;

	/**
	 * 支付方式名称
	 */
	@ApiModelProperty(value = "支付方式名称")
	private String riskConfig;


	/**
	 * 应用状态: 0-停用, 1-正常
	 */
	@ApiModelProperty(value = "应用状态")
	private Integer status;


	/**
	 * 商户状态: 0-正常, 1-停用
	 */
	@TableLogic
	@ApiModelProperty(value = "是否已删除")
	private Integer isDeleted;


	/**
	 * 创建用户ID
	 */
	@ApiModelProperty(value = "创建用户")
	private Long createUser;

	/**
	 * 更新用户
	 */
	@ApiModelProperty(value = "更新用户")
	private Long updateUser;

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
