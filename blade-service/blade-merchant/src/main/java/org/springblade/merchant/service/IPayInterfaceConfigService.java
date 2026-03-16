package org.springblade.merchant.service;

import org.springblade.core.mp.base.BaseService;
import org.springblade.merchant.dto.PayInfoDto;
import org.springblade.merchant.dto.PayInterfaceDefineDto;
import org.springblade.merchant.entity.PayInterfaceConfig;
import org.springblade.merchant.entity.PayInterfaceDefine;

public interface IPayInterfaceConfigService extends BaseService<PayInterfaceConfig> {
	boolean payOnSubmit(PayInfoDto dto);
//	boolean submit(PayInterfaceDefineDto dto);
}
