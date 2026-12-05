package cc.uncarbon.module.coupon.dal.mapper;

import cc.uncarbon.module.coupon.dal.entity.RedeemCodeEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;


/**
 * 兑换码（一码一用）
 */
@Mapper
public interface RedeemCodeMapper extends BaseMapper<RedeemCodeEntity> {

}
