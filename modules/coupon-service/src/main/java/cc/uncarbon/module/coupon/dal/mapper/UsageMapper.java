package cc.uncarbon.module.coupon.dal.mapper;

import cc.uncarbon.module.coupon.dal.entity.UsageEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;


/**
 * 核销单（一个订单一行）
 */
@Mapper
public interface UsageMapper extends BaseMapper<UsageEntity> {

}
