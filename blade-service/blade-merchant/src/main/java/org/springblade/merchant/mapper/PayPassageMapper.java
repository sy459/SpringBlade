package org.springblade.merchant.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.springblade.merchant.entity.PayPassage;
import org.springblade.merchant.entity.PayWay;
import org.springframework.stereotype.Repository;

@Mapper
public interface PayPassageMapper extends BaseMapper<PayPassage> {
}
