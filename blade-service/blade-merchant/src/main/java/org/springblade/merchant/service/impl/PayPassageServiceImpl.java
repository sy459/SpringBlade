package org.springblade.merchant.service.impl;

import org.springblade.core.mp.base.BaseServiceImpl;
import org.springblade.merchant.entity.PayInterfaceDefine;
import org.springblade.merchant.entity.PayPassage;
import org.springblade.merchant.entity.PayWay;
import org.springblade.merchant.mapper.PayPassageMapper;
import org.springblade.merchant.mapper.PayWayMapper;
import org.springblade.merchant.service.IPayInterfaceDefineService;
import org.springblade.merchant.service.IPayPassageService;
import org.springblade.merchant.service.IPayWayService;
import org.springblade.oss.constant.CS;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;

@Service
public class PayPassageServiceImpl extends BaseServiceImpl<PayPassageMapper, PayPassage> implements IPayPassageService {

	@Autowired
	IPayInterfaceDefineService payDefineConfigService;
	@Override
	public PayPassage findMchPayPassage(String mchNo, String appId, String wayCode) {
		List<PayPassage> list = list(PayPassage.gw()
			.eq(PayPassage::getMchNo, mchNo)
			.eq(PayPassage::getAppId, appId)
			.eq(PayPassage::getStatus, CS.YES)
			.eq(PayPassage::getWayCode, wayCode)
		);

		if (list.isEmpty()) {
			return null;
		} else { // 返回一个可用通道
			HashMap<String, PayPassage> mchPayPassageMap = new HashMap<>();
			for (PayPassage mchPayPassage : list) {
				mchPayPassageMap.put(mchPayPassage.getIfCode(), mchPayPassage);
			}

// 查询 ifCode 所有接口
			PayInterfaceDefine interfaceDefine = payDefineConfigService
				.getOne(PayInterfaceDefine.gw()
						.select(PayInterfaceDefine::getIfCode, PayInterfaceDefine::getStatus)
						.eq(PayInterfaceDefine::getStatus, CS.YES)
						.in(PayInterfaceDefine::getIfCode, mchPayPassageMap.keySet()),
					false
				);

			if (interfaceDefine != null) {
				return mchPayPassageMap.get(interfaceDefine.getIfCode());
			}

			return null;
		}
	}
}
