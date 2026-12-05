package cc.uncarbon.module.coupon.dal.mapper;

import cc.uncarbon.module.coupon.dal.entity.ImportTaskEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;


/**
 * 批量导入发放任务
 */
@Mapper
public interface ImportTaskMapper extends BaseMapper<ImportTaskEntity> {

}
