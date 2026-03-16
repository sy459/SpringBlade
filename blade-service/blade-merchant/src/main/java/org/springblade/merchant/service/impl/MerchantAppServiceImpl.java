package org.springblade.merchant.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springblade.core.mp.base.BaseServiceImpl;
import org.springblade.core.mp.support.Condition;
import org.springblade.core.mp.support.Query;
import org.springblade.core.secure.BladeUser;
import org.springblade.core.secure.utils.SecureUtil;
import org.springblade.merchant.dto.MchAppDto;
import org.springblade.merchant.entity.MchApp;
import org.springblade.merchant.entity.MchInfo;
import org.springblade.merchant.mapper.MerchantAppMapper;
import org.springblade.merchant.service.IMerchantAppService;
import org.springblade.merchant.service.IMerchantService;
import org.springblade.merchant.vo.MchAppVo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MerchantAppServiceImpl extends BaseServiceImpl<MerchantAppMapper, MchApp> implements IMerchantAppService {


	@Override
	public IPage<MchApp> listPages(IMerchantService service, MchApp mchApp, Query query) {
		final BladeUser user = SecureUtil.getUser();
		if (!"000000".equals(user.getTenantId())){
			final MchInfo one = service.getOne(MchInfo.gw()
				.eq(MchInfo::getAccount, user.getAccount())
				.eq(MchInfo::getTelnet, user.getTenantId())
			);
			if (one != null){
				mchApp.setMerchantNo(one.getMerchantNo());
			}

		}
		return page(Condition.getPage(query), Condition.getQueryWrapper(mchApp));
	}


}
