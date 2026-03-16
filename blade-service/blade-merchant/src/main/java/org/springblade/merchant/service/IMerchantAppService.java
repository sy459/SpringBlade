package org.springblade.merchant.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springblade.core.mp.base.BaseService;
import org.springblade.core.mp.support.Query;
import org.springblade.merchant.dto.MchAppDto;
import org.springblade.merchant.entity.MchApp;
import org.springblade.merchant.entity.MchInfo;
import org.springblade.merchant.vo.MchAppVo;

import java.util.List;

public interface IMerchantAppService extends BaseService<MchApp> {
	IPage<MchApp> listPages(IMerchantService service,MchApp mchApp, Query query);


}
