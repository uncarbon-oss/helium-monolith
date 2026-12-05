package cc.uncarbon.module.coupon.dal.mapper;

import cc.uncarbon.module.coupon.dal.entity.UsageItemEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;


/**
 * 核销明细（一张券一行）
 */
@Mapper
public interface UsageItemMapper extends BaseMapper<UsageItemEntity> {

}
