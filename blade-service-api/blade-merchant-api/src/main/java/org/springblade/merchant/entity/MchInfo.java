package org.springblade.merchant.entity;


import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springblade.core.mp.base.BaseEntity;
import org.springblade.core.mp.base.TenantEntity;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;

/**
 * 商户信息表实体类
 */
@Data
@TableName("t_mch_info")
@ApiModel(description = "商户信息")
public class MchInfo extends BaseEntity {

	private static final long serialVersionUID = 1L;

	public static final LambdaQueryWrapper<MchInfo> gw(){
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
	 * 商户号
	 */
	@ApiModelProperty(value = "商户号")
	private String merchantNo;

	/**
	 * 商户名称
	 */
	@ApiModelProperty(value = "商户名称")
	private String merchantName;

	/**
	 * 商户简称
	 */
	@ApiModelProperty(value = "商户简称")
	private String merchantShortName;

	/**
	 * 类型: 1-普通商户, 2-特约商户(服务商模式)
	 */
	@ApiModelProperty(value = "类型")
	private Integer type;

	/**
	 * 服务商号
	 */
	@ApiModelProperty(value = "服务商号")
	private String serverNo;

	/**
	 * 联系人姓名
	 */
	@ApiModelProperty(value = "联系人姓名")
	private String contactName;

	/**
	 * 联系人手机号
	 */
	@ApiModelProperty(value = "联系人手机号")
	private String contactPhone;

	/**
	 * 联系人邮箱
	 */
	@ApiModelProperty(value = "联系人邮箱")
	private String contactEmail;

	/**
	 * 商户状态: 0-正常, 1-停用
	 */
	@TableLogic
	@ApiModelProperty(value = "是否已删除")
	private Integer isDeleted;

	/**
	 * 商户备注
	 */
	@ApiModelProperty(value = "商户备注")
	private String remark;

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

	/**
	 * 商户状态: 0-停用, 1-正常
	 */
	@ApiModelProperty(value = "状态")
	private Integer status;

	/**
	 * 租户ID
	 */
	@ApiModelProperty(value = "租户ID")
	@TableField(value = "telnet")
	private String telnet;

	/**
	 * 账户
	 */
	@ApiModelProperty(value = "账户")
	private String account;
}
