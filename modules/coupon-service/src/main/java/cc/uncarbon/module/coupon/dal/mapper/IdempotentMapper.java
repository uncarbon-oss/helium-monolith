package cc.uncarbon.module.coupon.dal.mapper;

import cc.uncarbon.module.coupon.dal.entity.IdempotentEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;


/**
 * 开放API幂等记录
 */
@Mapper
public interface IdempotentMapper extends BaseMapper<IdempotentEntity> {

}
