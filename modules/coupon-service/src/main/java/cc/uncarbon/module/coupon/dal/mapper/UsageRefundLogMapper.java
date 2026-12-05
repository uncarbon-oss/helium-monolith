package cc.uncarbon.module.coupon.dal.mapper;

import cc.uncarbon.module.coupon.dal.entity.UsageRefundLogEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;


/**
 * 退款流水（一笔退款 × 一张券一行）
 */
@Mapper
public interface UsageRefundLogMapper extends BaseMapper<UsageRefundLogEntity> {

}
