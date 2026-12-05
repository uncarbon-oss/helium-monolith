package cc.uncarbon.module.coupon.dal.mapper;

import cc.uncarbon.module.coupon.dal.entity.BudgetLogEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;


/**
 * 预算流水（只追加）
 */
@Mapper
public interface BudgetLogMapper extends BaseMapper<BudgetLogEntity> {

}
