package org.springblade.merchant.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.RandomUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springblade.common.constant.MerchantConstant;
import org.springblade.core.log.exception.ServiceException;
import org.springblade.core.mp.base.BaseServiceImpl;
import org.springblade.merchant.entity.MchApp;
import org.springblade.merchant.entity.MchInfo;
import org.springblade.merchant.mapper.MerchantMapper;
import org.springblade.merchant.service.IMerchantAppService;
import org.springblade.merchant.service.IMerchantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MerchantServiceImpl extends BaseServiceImpl<MerchantMapper, MchInfo> implements IMerchantService {

	@Autowired
	private IMerchantAppService service;

	@Override
	@Transactional
	public boolean submit(MchInfo mchInfo) {
		String merchantNo = "M" + DateUtil.currentSeconds();
		mchInfo.setMerchantNo(merchantNo);
		final boolean ret = saveOrUpdate(mchInfo);
		if (!ret){
			throw new ServiceException("新增商户失败");
		}

		final MchApp mchApp = new MchApp();
		mchApp.setMerchantNo(merchantNo);
		mchApp.setAppName(mchInfo.getMerchantName()+"默认应用");
		mchApp.setAppId(IdUtil.objectId());
		mchApp.setStatus(MerchantConstant.ENABLE);
		mchApp.setAppSecret(RandomUtil.randomString(128));
		final boolean save = service.save(mchApp);
		if (!save){
			throw new ServiceException("新增商户应用失败");
		}
		return ret;
	}

	@Override
	@Transactional
	public boolean deleteByIds(List<Long> ids) {

		final List<MchInfo> mchInfos = listByIds(ids);
		for (MchInfo mchInfo : mchInfos) {
			final String merchantNo = mchInfo.getMerchantNo();

			final QueryWrapper<MchApp> wrapper = new QueryWrapper<>();
			wrapper.eq("merchant_no",merchantNo);
			boolean remove = service.remove(wrapper);
			if (!remove){
				throw new ServiceException("删除商户应用失败");
			}
		}

		final boolean ret = removeByIds(ids);
		if (!ret){
			throw new ServiceException("删除商户失败");
		}
		return ret;
	}
}
