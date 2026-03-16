package org.springblade.merchant.service;

import org.springblade.core.mp.base.BaseService;
import org.springblade.merchant.entity.PayPassage;
import org.springblade.merchant.entity.PayWay;

public interface IPayPassageService extends BaseService<PayPassage> {

	PayPassage findMchPayPassage(String mchNo, String appId, String wayCode);
}
