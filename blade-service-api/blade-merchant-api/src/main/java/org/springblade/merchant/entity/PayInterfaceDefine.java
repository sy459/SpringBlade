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

/**
 * 支付接口定义表实体类
 */
@Data
@TableName("t_pay_interface_define")
@ApiModel(description = "支付接口定义表")
public class PayInterfaceDefine extends BaseEntity {

	private static final long serialVersionUID = 1L;

	public static final LambdaQueryWrapper<PayInterfaceDefine> gw(){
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
	private String ifCode;

	/**
	 * 接口名称
	 */
	@ApiModelProperty(value = "接口名称")
	private String ifName;


	/**
	 * 是否支持普通商户模式: 0-不支持, 1-支持
	 */
	@ApiModelProperty(value = "否支持普通商户模式")
	private Integer isMchMode;


	/**
	 * 商户状态: 0-正常, 1-停用
	 */
	@TableLogic
	@ApiModelProperty(value = "是否已删除")
	private Integer isDeleted;


	/**
	 * 是否支持服务商子商户模式: 0-不支持, 1-支持
	 */
	@ApiModelProperty(value = "是否支持服务商子商户模式")
	private Integer isIsvMode;

	/**
	 * 更新用户
	 */
	@ApiModelProperty(value = "更新用户")
	private Integer configPageType;


	/**
	 * ISV接口配置定义描述
	 */
	@ApiModelProperty(value = "ISV接口配置定义描述")
	private String isvParams;


	/**
	 * 接口名称
	 */
	@ApiModelProperty(value = "接口名称")
	private String isvsubMchParams;

	/**
	 * 接口名称
	 */
	@ApiModelProperty(value = "接口名称")
	private String normalMchParams;

	/**
	 * 接口名称
	 */
	@ApiModelProperty(value = "接口名称")
	private String wayCodes;

	/**
	 * 接口名称
	 */
	@ApiModelProperty(value = "接口名称")
	private String icon;

	/**
	 * 接口名称
	 */
	@ApiModelProperty(value = "接口名称")
	private String bgColor;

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
