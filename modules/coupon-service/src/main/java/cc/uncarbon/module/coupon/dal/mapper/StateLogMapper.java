package cc.uncarbon.module.coupon.dal.mapper;

import cc.uncarbon.module.coupon.dal.entity.StateLogEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;


/**
 * 状态变更流水（只记资金相关与异常流转）
 */
@Mapper
public interface StateLogMapper extends BaseMapper<StateLogEntity> {

}
