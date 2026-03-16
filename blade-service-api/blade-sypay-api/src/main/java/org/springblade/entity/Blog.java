package org.springblade.entity;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("blade_blog")
public class Blog implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * 主键ID
	 */
	private Integer id;

	/**
	 * 博客标题
	 */
	private String blogTitle;

	/**
	 * 博客内容
	 */
	private String blogContent;

	/**
	 * 博客发布时间
	 */
	private Date blogDate;

	/**
	 * 是否删除（0：未删除；1：已删除）
	 */
	@TableLogic
	private Integer isDeleted;
}
