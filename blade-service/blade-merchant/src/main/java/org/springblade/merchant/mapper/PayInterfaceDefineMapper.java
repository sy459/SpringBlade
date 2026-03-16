package org.springblade.merchant.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.springblade.merchant.entity.MchApp;
import org.springblade.merchant.entity.PayInterfaceDefine;
import org.springframework.stereotype.Repository;

@Mapper
public interface PayInterfaceDefineMapper extends BaseMapper<PayInterfaceDefine> {
}
