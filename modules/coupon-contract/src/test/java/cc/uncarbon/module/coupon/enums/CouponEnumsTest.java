package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import com.baomidou.mybatisplus.annotation.EnumValue;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 优惠券枚举族约定测试：value 唯一且非空、label 非空、落库枚举有且仅有一个 @EnumValue、
 * 全部标注 @EnumDict、BaseEnum.of 正反查与非法值
 */
class CouponEnumsTest {

    /**
     * 全部落库枚举（含 @EnumValue）
     */
    private static final List<Class<? extends BaseEnum<Integer>>> PERSISTED_ENUMS = List.of(
            CouponTypeEnum.class, PricingNodeEnum.class, TemplateStatusEnum.class,
            TemplateVersionStatusEnum.class, IssuePlanStatusEnum.class, CouponInstanceStatusEnum.class,
            InvalidReasonEnum.class, UsageStatusEnum.class, ValidityModeEnum.class,
            DayBoundaryEnum.class, ValidityUnitEnum.class, ReceivePeriodEnum.class,
            IssueChannelEnum.class, AudienceRuleKindEnum.class, ImportTaskStatusEnum.class,
            TagRuleKindEnum.class, OwnerTypeEnum.class, CostBearerEnum.class,
            BudgetLogTypeEnum.class, BudgetSourceTypeEnum.class, PartialRefundPolicyEnum.class,
            RefundHandlingEnum.class, RedeemCodeKindEnum.class, RedeemCodeStatusEnum.class,
            IdempotentStatusEnum.class, OutboxStatusEnum.class, DryRunVerdictEnum.class
    );

    /**
     * 非落库枚举：领取预校验脚本返回码解释，value 与脚本返回码一致，不参与 MyBatis 持久化
     */
    private static final List<Class<? extends BaseEnum<Integer>>> NON_PERSISTED_ENUMS = List.of(
            ClaimPrecheckResultEnum.class
    );

    /**
     * 落库枚举：value 从 1 开始、互不重复；有且仅有一个 @EnumValue 字段；标注 @EnumDict；of 正反查通过、非法值为空
     */
    @Test
    void persistedEnumsFollowConventions() {
        for (Class<? extends BaseEnum<Integer>> type : PERSISTED_ENUMS) {
            BaseEnum<Integer>[] constants = constants(type);

            Assertions.assertNotNull(type.getAnnotation(EnumDict.class), type.getSimpleName() + " 缺少 @EnumDict");

            long enumValueFields = Arrays.stream(type.getDeclaredFields())
                    .filter(f -> f.isAnnotationPresent(EnumValue.class))
                    .count();
            Assertions.assertEquals(1, enumValueFields, type.getSimpleName() + " 应有且仅有一个 @EnumValue 字段");

            Set<Integer> values = new HashSet<>();
            for (BaseEnum<Integer> constant : constants) {
                Assertions.assertNotNull(constant.getValue(), type.getSimpleName() + " 存在 null value");
                Assertions.assertTrue(constant.getValue() >= 1, type.getSimpleName() + " value 应从 1 开始: " + constant);
                Assertions.assertFalse(constant.getLabel().isBlank(), type.getSimpleName() + " 存在空 label");
                values.add(constant.getValue());

                Assertions.assertTrue(BaseEnum.of(type, constant.getValue()).isPresent(),
                        type.getSimpleName() + " of 正查失败: " + constant.getValue());
                Assertions.assertSame(constant, BaseEnum.of(type, constant.getValue()).orElse(null),
                        type.getSimpleName() + " of 反查结果不一致: " + constant.getValue());
            }
            Assertions.assertEquals(constants.length, values.size(), type.getSimpleName() + " value 重复");

            Assertions.assertTrue(BaseEnum.of(type, Integer.MAX_VALUE).isEmpty(),
                    type.getSimpleName() + " 非法 value 应返回空 Optional");
        }
    }

    /**
     * 非落库枚举：value 与脚本返回码一致（允许 0 与跳跃），其余约定与落库枚举一致，但不应标注 @EnumValue
     */
    @Test
    void nonPersistedEnumsFollowConventions() {
        for (Class<? extends BaseEnum<Integer>> type : NON_PERSISTED_ENUMS) {
            BaseEnum<Integer>[] constants = constants(type);

            Assertions.assertNotNull(type.getAnnotation(EnumDict.class), type.getSimpleName() + " 缺少 @EnumDict");

            long enumValueFields = Arrays.stream(type.getDeclaredFields())
                    .filter(f -> f.isAnnotationPresent(EnumValue.class))
                    .count();
            Assertions.assertEquals(0, enumValueFields, type.getSimpleName() + " 不应标注 @EnumValue");

            Set<Integer> values = new HashSet<>();
            for (BaseEnum<Integer> constant : constants) {
                Assertions.assertNotNull(constant.getValue(), type.getSimpleName() + " 存在 null value");
                Assertions.assertFalse(constant.getLabel().isBlank(), type.getSimpleName() + " 存在空 label");
                values.add(constant.getValue());
                Assertions.assertTrue(BaseEnum.of(type, constant.getValue()).isPresent(),
                        type.getSimpleName() + " of 正查失败: " + constant.getValue());
            }
            Assertions.assertEquals(constants.length, values.size(), type.getSimpleName() + " value 重复");

            Assertions.assertTrue(BaseEnum.of(type, Integer.MAX_VALUE).isEmpty(),
                    type.getSimpleName() + " 非法 value 应返回空 Optional");
        }
    }

    /**
     * 领取预校验返回码与脚本契约一致：0 通过 / 1-5 各类拒绝 / 9 未就绪
     */
    @Test
    void claimPrecheckResultCodesMatchScriptContract() {
        Assertions.assertEquals(0, ClaimPrecheckResultEnum.PASS.getValue());
        Assertions.assertEquals(1, ClaimPrecheckResultEnum.PLAN_NOT_CLAIMABLE.getValue());
        Assertions.assertEquals(2, ClaimPrecheckResultEnum.SOLD_OUT.getValue());
        Assertions.assertEquals(3, ClaimPrecheckResultEnum.EXCEED_TOTAL_LIMIT.getValue());
        Assertions.assertEquals(4, ClaimPrecheckResultEnum.EXCEED_PERIOD_LIMIT.getValue());
        Assertions.assertEquals(5, ClaimPrecheckResultEnum.COOLDOWN.getValue());
        Assertions.assertEquals(9, ClaimPrecheckResultEnum.NOT_READY.getValue());
    }

    @SuppressWarnings("unchecked")
    private static BaseEnum<Integer>[] constants(Class<? extends BaseEnum<Integer>> type) {
        return (BaseEnum<Integer>[]) type.getEnumConstants();
    }

}
