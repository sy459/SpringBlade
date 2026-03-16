package org.springblade.merchant.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.springblade.merchant.entity.MchInfo;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

@Mapper
@Primary
public interface MerchantMapper extends BaseMapper<MchInfo> {
}
