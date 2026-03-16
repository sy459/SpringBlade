package org.springblade.merchant.entity;


import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springblade.core.mp.base.BaseEntity;

/**
 * 商户信息表实体类
 */
@Data
@TableName("t_mch_app")
@ApiModel(description = "商户应用表")
public class MchApp extends BaseEntity {

	private static final long serialVersionUID = 1L;

	public static final LambdaQueryWrapper<MchApp> gw(){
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
	 * 应用ID
	 */
	@ApiModelProperty(value = "应用ID")
	private String appId;

	/**
	 * 应用名称
	 */
	@ApiModelProperty(value = "应用名称")
	private String appName;

	/**
	 * 商户号
	 */
	@ApiModelProperty(value = "商户号")
	private String merchantNo;

	/**
	 * 应用状态: 0-停用, 1-正常
	 */
	@ApiModelProperty(value = "应用状态")
	private Integer status;

	/**
	 * 应用私钥
	 */
	@ApiModelProperty(value = "应用私钥")
	private String appSecret;

	/**
	 * 备注
	 */
	@ApiModelProperty(value = "备注")
	private String remark;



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
