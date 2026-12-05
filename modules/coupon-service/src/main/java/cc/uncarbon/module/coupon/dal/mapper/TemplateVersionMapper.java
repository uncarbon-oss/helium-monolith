package cc.uncarbon.module.coupon.dal.mapper;

import cc.uncarbon.module.coupon.dal.entity.TemplateVersionEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;


/**
 * 优惠券母版版本（发布后只读）
 */
@Mapper
public interface TemplateVersionMapper extends BaseMapper<TemplateVersionEntity> {

}
