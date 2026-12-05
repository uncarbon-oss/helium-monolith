package cc.uncarbon.module.coupon.dal.mapper;

import cc.uncarbon.module.coupon.dal.entity.EventOutboxEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;


/**
 * 事件发件箱
 */
@Mapper
public interface EventOutboxMapper extends BaseMapper<EventOutboxEntity> {

}
