package cc.uncarbon.module.coupon.dal.mapper;

import cc.uncarbon.module.coupon.dal.entity.UsageAllocationEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;


/**
 * 分摊明细（一张券在一个订单行上一行）
 */
@Mapper
public interface UsageAllocationMapper extends BaseMapper<UsageAllocationEntity> {

}
