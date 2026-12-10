package cc.uncarbon.module.coupon.statemachine;

import cc.uncarbon.module.coupon.dal.entity.*;
import cc.uncarbon.module.coupon.enums.*;
import cc.uncarbon.module.coupon.statemachine.contract.StateTransitionContext;
import cc.uncarbon.module.coupon.statemachine.definition.StateMachineDef;
import cc.uncarbon.module.coupon.statemachine.event.*;
import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 优惠券状态机定义，转移关系以本类为唯一的真相来源
 * <p>此处只声明转移关系与是否入状态流水；前置条件与副作用在对应业务实现时挂接到边上</p>
 * <p>本类只允许注入 Mapper 与状态流转执行器这类叶子组件，不得注入业务 Service：
 * 业务 Service 会调用执行器，反向依赖会形成循环</p>
 */
@Slf4j
@Getter
@Component
public class CouponStateMachines {

    private static final String LOG_PREFIX = "[状态机定义]";

    /**
     * 状态机编码，同时作为状态流水 machine_code；新增状态机时需同步在执行器中补充分发分支
     */
    public static final String MACHINE_CODE_COUPON_INSTANCE = "coupon_instance";
    public static final String MACHINE_CODE_COUPON_USAGE = "coupon_usage";
    public static final String MACHINE_CODE_COUPON_ISSUE_PLAN = "coupon_issue_plan";
    public static final String MACHINE_CODE_COUPON_TEMPLATE = "coupon_template";
    public static final String MACHINE_CODE_COUPON_TEMPLATE_VERSION = "coupon_template_version";
    public static final String MACHINE_CODE_COUPON_REDEEM_CODE = "coupon_redeem_code";
    public static final String MACHINE_CODE_COUPON_OUTBOX = "coupon_outbox";


    /**
     * {@link InstanceEntity#getStatus()}
     */
    private final StateMachineDef<CouponInstanceStatusEnum, CouponInstanceEventEnum, StateTransitionContext> couponInstance = StateMachineDef
            .<CouponInstanceStatusEnum, CouponInstanceEventEnum, StateTransitionContext>builder(MACHINE_CODE_COUPON_INSTANCE)
            .initial(CouponInstanceStatusEnum.UNUSED)
            .from(CouponInstanceStatusEnum.UNUSED).on(CouponInstanceEventEnum.LOCK).to(CouponInstanceStatusEnum.LOCKED)
            .from(CouponInstanceStatusEnum.LOCKED).on(CouponInstanceEventEnum.RELEASE).to(CouponInstanceStatusEnum.UNUSED)
            .from(CouponInstanceStatusEnum.LOCKED).on(CouponInstanceEventEnum.LOCK_TIMEOUT).to(CouponInstanceStatusEnum.UNUSED)
            .from(CouponInstanceStatusEnum.LOCKED).on(CouponInstanceEventEnum.CONFIRM).to(CouponInstanceStatusEnum.USED).audited()
            .from(CouponInstanceStatusEnum.USED).on(CouponInstanceEventEnum.REFUND_RETURN).to(CouponInstanceStatusEnum.UNUSED).audited()
            .from(CouponInstanceStatusEnum.UNUSED, CouponInstanceStatusEnum.LOCKED, CouponInstanceStatusEnum.USED)
            .on(CouponInstanceEventEnum.INVALIDATE).to(CouponInstanceStatusEnum.INVALIDATED).audited()
            .terminal(CouponInstanceStatusEnum.INVALIDATED)
            .build();

    /**
     * 重新锁定不改写旧行：每次锁定都沿起始边新建一行，旧行保持已释放
     * {@link UsageEntity#getStatus()}
     */
    private final StateMachineDef<UsageStatusEnum, CouponUsageEventEnum, StateTransitionContext> couponUsage = StateMachineDef
            .<UsageStatusEnum, CouponUsageEventEnum, StateTransitionContext>builder(MACHINE_CODE_COUPON_USAGE)
            .start(UsageStatusEnum.NONE)
            .from(UsageStatusEnum.NONE).on(CouponUsageEventEnum.LOCK).to(UsageStatusEnum.LOCKED).audited()
            .from(UsageStatusEnum.LOCKED).on(CouponUsageEventEnum.RELEASE).to(UsageStatusEnum.RELEASED).audited()
            .from(UsageStatusEnum.LOCKED).on(CouponUsageEventEnum.LOCK_TIMEOUT).to(UsageStatusEnum.RELEASED).audited()
            .from(UsageStatusEnum.LOCKED).on(CouponUsageEventEnum.CONFIRM).to(UsageStatusEnum.CONFIRMED).audited()
            .from(UsageStatusEnum.CONFIRMED, UsageStatusEnum.REFUNDED_PARTIALLY)
            .on(CouponUsageEventEnum.REFUND_PART).to(UsageStatusEnum.REFUNDED_PARTIALLY).audited()
            .from(UsageStatusEnum.CONFIRMED, UsageStatusEnum.REFUNDED_PARTIALLY)
            .on(CouponUsageEventEnum.REFUND_ALL).to(UsageStatusEnum.REFUNDED_ALL).audited()
            .terminal(UsageStatusEnum.RELEASED, UsageStatusEnum.REFUNDED_ALL)
            .build();

    /**
     * {@link IssuePlanEntity#getStatus()}
     */
    private final StateMachineDef<IssuePlanStatusEnum, CouponIssuePlanEventEnum, StateTransitionContext> issuePlan = StateMachineDef
            .<IssuePlanStatusEnum, CouponIssuePlanEventEnum, StateTransitionContext>builder(MACHINE_CODE_COUPON_ISSUE_PLAN)
            .initial(IssuePlanStatusEnum.DRAFT)
            .from(IssuePlanStatusEnum.DRAFT).on(CouponIssuePlanEventEnum.SUBMIT).to(IssuePlanStatusEnum.PENDING_REVIEW).audited()
            .from(IssuePlanStatusEnum.PENDING_REVIEW).on(CouponIssuePlanEventEnum.APPROVE).to(IssuePlanStatusEnum.ACTIVE).audited()
            .from(IssuePlanStatusEnum.PENDING_REVIEW).on(CouponIssuePlanEventEnum.REJECT).to(IssuePlanStatusEnum.DRAFT).audited()
            .from(IssuePlanStatusEnum.ACTIVE).on(CouponIssuePlanEventEnum.PAUSE).to(IssuePlanStatusEnum.PAUSED).audited()
            .from(IssuePlanStatusEnum.PAUSED).on(CouponIssuePlanEventEnum.RESUME).to(IssuePlanStatusEnum.ACTIVE).audited()
            .from(IssuePlanStatusEnum.ACTIVE, IssuePlanStatusEnum.PAUSED)
            .on(CouponIssuePlanEventEnum.TERMINATE).to(IssuePlanStatusEnum.TERMINATED).audited()
            // 切换版本：只在暂停态可提交，通过或驳回都回到暂停态，期间计划不恢复发放
            .from(IssuePlanStatusEnum.PAUSED).on(CouponIssuePlanEventEnum.SUBMIT).to(IssuePlanStatusEnum.SWITCH_PENDING).audited()
            .from(IssuePlanStatusEnum.SWITCH_PENDING).on(CouponIssuePlanEventEnum.APPROVE).to(IssuePlanStatusEnum.PAUSED).audited()
            .from(IssuePlanStatusEnum.SWITCH_PENDING).on(CouponIssuePlanEventEnum.REJECT).to(IssuePlanStatusEnum.PAUSED).audited()
            .terminal(IssuePlanStatusEnum.TERMINATED)
            .build();

    /**
     * {@link TemplateVersionEntity#getStatus()}
     */
    private final StateMachineDef<TemplateVersionStatusEnum, CouponTemplateVersionEventEnum, StateTransitionContext> templateVersion = StateMachineDef
            .<TemplateVersionStatusEnum, CouponTemplateVersionEventEnum, StateTransitionContext>builder(MACHINE_CODE_COUPON_TEMPLATE_VERSION)
            .initial(TemplateVersionStatusEnum.DRAFT)
            .from(TemplateVersionStatusEnum.DRAFT).on(CouponTemplateVersionEventEnum.SUBMIT).to(TemplateVersionStatusEnum.PENDING_REVIEW).audited()
            .from(TemplateVersionStatusEnum.PENDING_REVIEW).on(CouponTemplateVersionEventEnum.APPROVE).to(TemplateVersionStatusEnum.PUBLISHED).audited()
            .from(TemplateVersionStatusEnum.PENDING_REVIEW).on(CouponTemplateVersionEventEnum.REJECT).to(TemplateVersionStatusEnum.DRAFT).audited()
            .from(TemplateVersionStatusEnum.DRAFT).on(CouponTemplateVersionEventEnum.DISCARD).to(TemplateVersionStatusEnum.DISCARDED)
            .from(TemplateVersionStatusEnum.PUBLISHED).on(CouponTemplateVersionEventEnum.RETIRE).to(TemplateVersionStatusEnum.RETIRED).audited()
            .terminal(TemplateVersionStatusEnum.RETIRED, TemplateVersionStatusEnum.DISCARDED)
            .build();

    /**
     * {@link TemplateEntity#getStatus()}
     */
    private final StateMachineDef<TemplateStatusEnum, CouponTemplateEventEnum, StateTransitionContext> template = StateMachineDef
            .<TemplateStatusEnum, CouponTemplateEventEnum, StateTransitionContext>builder(MACHINE_CODE_COUPON_TEMPLATE)
            .initial(TemplateStatusEnum.LISTED)
            .from(TemplateStatusEnum.LISTED).on(CouponTemplateEventEnum.PAUSE).to(TemplateStatusEnum.UNLISTED).audited()
            .from(TemplateStatusEnum.UNLISTED).on(CouponTemplateEventEnum.RESUME).to(TemplateStatusEnum.LISTED).audited()
            .from(TemplateStatusEnum.UNLISTED).on(CouponTemplateEventEnum.ARCHIVE).to(TemplateStatusEnum.ARCHIVED).audited()
            .terminal(TemplateStatusEnum.ARCHIVED)
            .build();

    /**
     * {@link RedeemCodeEntity#getStatus()}
     */
    private final StateMachineDef<RedeemCodeStatusEnum, CouponRedeemCodeEventEnum, StateTransitionContext> redeemCode = StateMachineDef
            .<RedeemCodeStatusEnum, CouponRedeemCodeEventEnum, StateTransitionContext>builder(MACHINE_CODE_COUPON_REDEEM_CODE)
            .initial(RedeemCodeStatusEnum.UNUSED)
            .from(RedeemCodeStatusEnum.UNUSED).on(CouponRedeemCodeEventEnum.REDEEM).to(RedeemCodeStatusEnum.REDEEMED)
            .from(RedeemCodeStatusEnum.UNUSED).on(CouponRedeemCodeEventEnum.DISABLE).to(RedeemCodeStatusEnum.DISABLED)
            .terminal(RedeemCodeStatusEnum.REDEEMED, RedeemCodeStatusEnum.DISABLED)
            .build();

    /**
     * 投递成功是终态；投递失败进入死信后仍可人工恢复为待投递，因此死信不是终态
     */
    private final StateMachineDef<OutboxStatusEnum, CouponOutboxEventEnum, StateTransitionContext> eventOutbox = StateMachineDef
            .<OutboxStatusEnum, CouponOutboxEventEnum, StateTransitionContext>builder(MACHINE_CODE_COUPON_OUTBOX)
            .initial(OutboxStatusEnum.PENDING)
            .from(OutboxStatusEnum.PENDING).on(CouponOutboxEventEnum.DELIVER).to(OutboxStatusEnum.SENT)
            .from(OutboxStatusEnum.PENDING).on(CouponOutboxEventEnum.GIVE_UP).to(OutboxStatusEnum.DEAD)
            .from(OutboxStatusEnum.DEAD).on(CouponOutboxEventEnum.RETRY).to(OutboxStatusEnum.PENDING)
            .terminal(OutboxStatusEnum.SENT)
            .build();


    /**
     * 启动自检：转移关系有违例时只告警，不阻止启动
     */
    @PostConstruct
    void selfCheck() {
        List<StateMachineDef<?, ?, ?>> definitions = List.of(couponInstance, couponUsage, issuePlan, templateVersion, template, redeemCode, eventOutbox);
        for (StateMachineDef<?, ?, ?> def : definitions) {
            def.validate().forEach(violation -> log.warn(LOG_PREFIX + "{} 定义违例: {}", def.getMachineCode(), violation));
        }
    }

}
