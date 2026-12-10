package cc.uncarbon.module.coupon.dal.mapper;

import cc.uncarbon.module.coupon.dal.entity.TemplateVersionEntity;
import cc.uncarbon.module.coupon.enums.TemplateVersionStatusEnum;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.function.Consumer;


/**
 * 优惠券母版版本（发布后只读）
 */
@Mapper
public interface TemplateVersionMapper extends BaseMapper<TemplateVersionEntity> {

    /**
     * 状态条件更新：仅当状态仍为 from 时改为 to，返回影响行数；只允许状态流转执行器调用
     *
     * @param extraSets 随状态一并生效的附加 SET 列或 WHERE 条件
     */
    default int casStatus(long id, TemplateVersionStatusEnum from, TemplateVersionStatusEnum to,
                          Consumer<LambdaUpdateWrapper<TemplateVersionEntity>> extraSets) {
        var uw = new LambdaUpdateWrapper<TemplateVersionEntity>()
                .eq(TemplateVersionEntity::getId, id)
                .eq(TemplateVersionEntity::getStatus, from)
                .set(TemplateVersionEntity::getStatus, to);
        extraSets.accept(uw);
        // 传空实体以触发更新时刻与更新人的自动填充
        return update(new TemplateVersionEntity(), uw);
    }

}
