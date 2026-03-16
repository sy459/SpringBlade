package org.springblade.merchant.service.impl;

import com.alibaba.fastjson.JSONObject;
import org.springblade.core.mp.base.BaseServiceImpl;
import org.springblade.merchant.dto.PayInterfaceDefineDto;
import org.springblade.merchant.entity.PayInterfaceDefine;
import org.springblade.merchant.entity.PayWay;
import org.springblade.merchant.mapper.PayInterfaceDefineMapper;
import org.springblade.merchant.mapper.PayWayMapper;
import org.springblade.merchant.service.IPayInterfaceDefineService;
import org.springblade.merchant.service.IPayWayService;
import org.springframework.stereotype.Service;

@Service
public class PayInterfaceDefineServiceImpl extends BaseServiceImpl<PayInterfaceDefineMapper, PayInterfaceDefine> implements IPayInterfaceDefineService {

	@Override
	public boolean submit(PayInterfaceDefineDto dto) {
		final String string = JSONObject.toJSONString(dto.getCheckedCodes());
		dto.setWayCodes(string);
		final boolean ret = saveOrUpdate(dto);
		return ret;
	}
}
