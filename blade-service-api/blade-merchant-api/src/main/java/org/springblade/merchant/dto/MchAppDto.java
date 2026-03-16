package org.springblade.merchant.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springblade.merchant.entity.MchApp;
import org.springblade.merchant.entity.MchInfo;

/**
 * 数据传输对象实体类
 *
 * @author Chill
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class MchAppDto extends MchApp {
	private static final long serialVersionUID = 1L;

}
