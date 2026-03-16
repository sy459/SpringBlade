package org.springblade.merchant.dto;

import com.alibaba.fastjson.JSONArray;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springblade.merchant.entity.MchApp;
import org.springblade.merchant.entity.PayInterfaceDefine;

/**
 * 数据传输对象实体类
 *
 * @author Chill
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PayInterfaceDefineDto extends PayInterfaceDefine {

	JSONArray checkedCodes;
}
