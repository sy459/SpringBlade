package org.springblade.merchant.service;

import org.springblade.core.mp.base.BaseService;
import org.springblade.merchant.dto.PayInterfaceDefineDto;
import org.springblade.merchant.entity.MchApp;
import org.springblade.merchant.entity.PayInterfaceDefine;

public interface IPayInterfaceDefineService extends BaseService<PayInterfaceDefine> {
	boolean submit(PayInterfaceDefineDto dto);
}
