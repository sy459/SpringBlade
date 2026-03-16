package org.springblade.merchant.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.springblade.core.mp.base.BaseService;
import org.springblade.merchant.entity.MchInfo;

import java.util.List;

public interface IMerchantService extends BaseService<MchInfo> {
	boolean submit(MchInfo mchInfo);

	boolean deleteByIds(List<Long> ids);
}
