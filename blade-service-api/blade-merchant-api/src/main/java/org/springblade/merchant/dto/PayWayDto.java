package org.springblade.merchant.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springblade.merchant.entity.MchApp;
import org.springblade.merchant.entity.PayWay;

/**
 * 数据传输对象实体类
 *
 * @author Chill
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PayWayDto extends PayWay {
	private static final long serialVersionUID = 1L;

}
