package cc.uncarbon.module.coupon.dal.mapper;

import cc.uncarbon.module.coupon.dal.entity.UsageEntity;
import cc.uncarbon.module.coupon.enums.UsageStatusEnum;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.function.Consumer;


/**
 * 核销单（一个订单一行）
 */
@Mapper
public interface UsageMapper extends BaseMapper<UsageEntity> {

    /**
     * 状态条件更新：仅当状态仍为 from 时改为 to，返回影响行数；只允许状态流转执行器调用
     *
     * @param extraSets 随状态一并生效的附加 SET 列或 WHERE 条件
     */
    default int casStatus(long id, UsageStatusEnum from, UsageStatusEnum to,
                          Consumer<LambdaUpdateWrapper<UsageEntity>> extraSets) {
        var uw = new LambdaUpdateWrapper<UsageEntity>()
                .eq(UsageEntity::getId, id)
                .eq(UsageEntity::getStatus, from)
                .set(UsageEntity::getStatus, to);
        extraSets.accept(uw);
        // 传空实体以触发更新时刻与更新人的自动填充
        return update(new UsageEntity(), uw);
    }

}
