package cc.uncarbon.module.coupon.dal.mapper;

import cc.uncarbon.module.coupon.dal.entity.StackGroupRelationEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;


/**
 * 叠加分组可同享关系（无记录即互斥）
 */
@Mapper
public interface StackGroupRelationMapper extends BaseMapper<StackGroupRelationEntity> {

}
