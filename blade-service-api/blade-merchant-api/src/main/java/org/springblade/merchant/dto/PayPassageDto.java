package org.springblade.merchant.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springblade.merchant.entity.PayPassage;
import org.springblade.merchant.entity.PayWay;

/**
 * 数据传输对象实体类
 *
 * @author Chill
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PayPassageDto extends PayPassage {
	private static final long serialVersionUID = 1L;

}
