package org.springblade.merchant.service.impl;


import com.alibaba.fastjson.JSONObject;
import org.springblade.core.log.exception.ServiceException;
import org.springblade.core.mp.base.BaseServiceImpl;
import org.springblade.core.tool.utils.StringUtil;
import org.springblade.merchant.dto.PayInfoDto;
import org.springblade.merchant.entity.MchApp;
import org.springblade.merchant.entity.PayInterfaceConfig;
import org.springblade.merchant.entity.PayPassage;
import org.springblade.merchant.entity.PayWay;
import org.springblade.merchant.mapper.PayInterfaceConfigMapper;
import org.springblade.merchant.service.IMerchantAppService;
import org.springblade.merchant.service.IPayInterfaceConfigService;
import org.springblade.merchant.service.IPayPassageService;
import org.springblade.merchant.service.IPayWayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class PayInterfaceConfigServiceImpl extends BaseServiceImpl<PayInterfaceConfigMapper, PayInterfaceConfig> implements IPayInterfaceConfigService {


	@Autowired
	IMerchantAppService merchantAppService;

	@Autowired
	IPayPassageService payPassageService;

	@Autowired
	IPayWayService payWayService;

	@Override
	@Transactional
	public boolean payOnSubmit(PayInfoDto dto) {
		//检验应用是否存在
		final MchApp app = merchantAppService.getOne(MchApp.gw().eq(MchApp::getAppId, dto.getInfoId()));
		if (app == null || app.getStatus() == 1){
			throw  new ServiceException("应用不存在");
		}
		final PayInterfaceConfig config = new PayInterfaceConfig();
		config.setInfoId(dto.getInfoId());
		config.setIfCode(dto.getIfCode());
		config.setIfParams(JSONObject.toJSONString(dto.getIfParams()));
		config.setStatus(dto.getStatus());
		config.setRemark(dto.getRemark());
		config.setInfoType(3);

		//处理费率
		if (StringUtil.isNotBlank(dto.getIfParams().getUseCert())){
			config.setIfRate(new BigDecimal(dto.getIfParams().getUseCert()).divide(new BigDecimal("100"),6,BigDecimal.ROUND_HALF_UP));
		}
		//查询当前商户的商户参数配置
		final PayInterfaceConfig dbRecord = this.getOne(PayInterfaceConfig.gw()
			.eq(PayInterfaceConfig::getInfoType,3)
			.eq(PayInterfaceConfig::getInfoId,dto.getInfoId())
			.eq(PayInterfaceConfig::getIfCode,dto.getIfCode())
		);

		if (dbRecord != null){
			config.setId(dbRecord.getId());


		}
		final boolean ret = this.saveOrUpdate(config);
		//存入MQ   5-05-23分钟

		//存入支付渠道
			//先删除后存储
		payPassageService.remove(PayPassage.gw()
			.eq(PayPassage::getAppId,dto.getInfoId())
			.eq(PayPassage::getMchNo,app.getMerchantNo())
			.eq(PayPassage::getIfCode,dto.getIfCode())
		);

		final List<PayWay> list = payWayService.list(PayWay.gw().eq(PayWay::getIfCode, dto.getIfCode()));
		if (list != null){
			final ArrayList<PayPassage> listPassage = new ArrayList<>();
			for (PayWay payWay : list) {
				final PayPassage payPassage = new PayPassage();
				payPassage.setIfCode(dto.getIfCode());
				payPassage.setAppId(dto.getInfoId());
				payPassage.setMchNo(app.getMerchantNo());
				payPassage.setRate(new BigDecimal("0.1"));
				payPassage.setWayCode(payWay.getWayCode());
				payPassage.setStatus(1);
				payPassage.setIsDeleted(0);
				listPassage.add(payPassage);

			}
			payPassageService.saveBatch(listPassage);
		}



		return ret;
	}


}
