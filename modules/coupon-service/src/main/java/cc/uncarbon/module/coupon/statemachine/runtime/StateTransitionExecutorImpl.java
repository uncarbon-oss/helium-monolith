package cc.uncarbon.module.coupon.statemachine.runtime;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.framework.helium.base.exception.BusinessException;
import cc.uncarbon.module.coupon.dal.entity.StateLogEntity;
import cc.uncarbon.module.coupon.dal.mapper.*;
import cc.uncarbon.module.coupon.enums.*;
import cc.uncarbon.module.coupon.errorcode.CouponErrorCodeEnum;
import cc.uncarbon.module.coupon.statemachine.CouponStateMachines;
import cc.uncarbon.module.coupon.statemachine.contract.RowPatch;
import cc.uncarbon.module.coupon.statemachine.contract.StateTransitionContext;
import cc.uncarbon.module.coupon.statemachine.definition.StateMachineDef;
import cc.uncarbon.module.coupon.statemachine.definition.Transition;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

/**
 * 状态流转执行器
 * <p>全模块的状态写入都在这里：按状态机编码分发到对应 Mapper 的 casStatus；
 * 新增带状态的实体时，需要同步补充分发分支与状态机编码常量</p>
 */
@Slf4j
@RequiredArgsConstructor
@Component
public class StateTransitionExecutorImpl implements StateTransitionExecutor {

    private static final String LOG_PREFIX = "[状态机流转]";

    private final InstanceMapper instanceMapper;
    private final UsageMapper usageMapper;
    private final IssuePlanMapper issuePlanMapper;
    private final TemplateMapper templateMapper;
    private final TemplateVersionMapper templateVersionMapper;
    private final RedeemCodeMapper redeemCodeMapper;
    private final EventOutboxMapper eventOutboxMapper;
    private final StateLogMapper stateLogMapper;


    @Transactional(rollbackFor = Exception.class)
    @Override
    public <S extends Enum<S> & BaseEnum<Integer>, E extends Enum<E>, C extends StateTransitionContext> S fire(
            StateMachineDef<S, E, C> def, long entityId, S current, E event, C ctx) {
        Objects.requireNonNull(ctx, "ctx 不得为空");
        Transition<S, E, C> transition = def.find(current, event)
                .orElseThrow(() -> new BusinessException(CouponErrorCodeEnum.B20401));
        if (def.isStartEdge(transition)) {
            throw new IllegalStateException("状态机 " + def.getMachineCode() + " 的起始边没有已存在的行，请改用 fireFromStart");
        }
        if (!transition.guard().evaluate(ctx)) {
            throw new BusinessException(CouponErrorCodeEnum.B20401);
        }
        int affectedRows = cas(def.getMachineCode(), entityId, current, transition.to(), transition.patch(), ctx);
        if (affectedRows != 1) {
            throw new BusinessException(CouponErrorCodeEnum.B20402);
        }
        transition.action().execute(ctx);
        logTransition(def.getMachineCode(), entityId, current, transition, ctx);
        return transition.to();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public <S extends Enum<S> & BaseEnum<Integer>, E extends Enum<E>, C extends StateTransitionContext> long fireFromStart(
            StateMachineDef<S, E, C> def, E event, C ctx) {
        Objects.requireNonNull(ctx, "ctx 不得为空");
        S from = def.getStart();
        Transition<S, E, C> transition = def.find(from, event)
                .orElseThrow(() -> new BusinessException(CouponErrorCodeEnum.B20401));
        if (transition.creator() == null) {
            throw new IllegalStateException("状态机 " + def.getMachineCode() + " 的起始边 " + event + " 未声明 create");
        }
        if (!transition.guard().evaluate(ctx)) {
            throw new BusinessException(CouponErrorCodeEnum.B20401);
        }
        long entityId = transition.creator().create(ctx, transition.to());
        transition.action().execute(ctx);
        logTransition(def.getMachineCode(), entityId, from, transition, ctx);
        return entityId;
    }


    /*
    ----------------------------------------------------------------
                        私有方法
    ----------------------------------------------------------------
     */

    /**
     * 状态条件更新；状态枚举与状态机编码是否匹配只能在此处运行期校验
     */
    private <S extends Enum<S> & BaseEnum<Integer>, C> int cas(String machineCode, long entityId, S from, S to, RowPatch<C> patch, C ctx) {
        switch (machineCode) {
            case CouponStateMachines.MACHINE_CODE_COUPON_INSTANCE -> {
                if (from instanceof CouponInstanceStatusEnum current && to instanceof CouponInstanceStatusEnum target) {
                    return instanceMapper.casStatus(entityId, current, target,
                            wrapper -> patch.apply(wrapper, ctx));
                }
            }
            case CouponStateMachines.MACHINE_CODE_COUPON_USAGE -> {
                if (from instanceof UsageStatusEnum current && to instanceof UsageStatusEnum target) {
                    return usageMapper.casStatus(entityId, current, target,
                            wrapper -> patch.apply(wrapper, ctx));
                }
            }
            case CouponStateMachines.MACHINE_CODE_COUPON_ISSUE_PLAN -> {
                if (from instanceof IssuePlanStatusEnum current && to instanceof IssuePlanStatusEnum target) {
                    return issuePlanMapper.casStatus(entityId, current, target,
                            wrapper -> patch.apply(wrapper, ctx));
                }
            }
            case CouponStateMachines.MACHINE_CODE_COUPON_TEMPLATE -> {
                if (from instanceof TemplateStatusEnum current && to instanceof TemplateStatusEnum target) {
                    return templateMapper.casStatus(entityId, current, target,
                            wrapper -> patch.apply(wrapper, ctx));
                }
            }
            case CouponStateMachines.MACHINE_CODE_COUPON_TEMPLATE_VERSION -> {
                if (from instanceof TemplateVersionStatusEnum current && to instanceof TemplateVersionStatusEnum target) {
                    return templateVersionMapper.casStatus(entityId, current, target,
                            wrapper -> patch.apply(wrapper, ctx));
                }
            }
            case CouponStateMachines.MACHINE_CODE_COUPON_REDEEM_CODE -> {
                if (from instanceof RedeemCodeStatusEnum current && to instanceof RedeemCodeStatusEnum target) {
                    return redeemCodeMapper.casStatus(entityId, current, target,
                            wrapper -> patch.apply(wrapper, ctx));
                }
            }
            case CouponStateMachines.MACHINE_CODE_COUPON_OUTBOX -> {
                if (from instanceof OutboxStatusEnum current && to instanceof OutboxStatusEnum target) {
                    return eventOutboxMapper.casStatus(entityId, current, target,
                            wrapper -> patch.apply(wrapper, ctx));
                }
            }
            default -> throw new IllegalArgumentException("未注册的状态机编码: " + machineCode);
        }
        throw new IllegalStateException("状态机 " + machineCode + " 的状态枚举与其 Mapper 不匹配");
    }

    /**
     * audited 的流转写状态流水；其余只打应用日志
     */
    private <S extends Enum<S> & BaseEnum<Integer>, E extends Enum<E>> void logTransition(
            String machineCode, long entityId, S from, Transition<S, E, ?> transition, StateTransitionContext ctx) {
        if (transition.audited()) {
            stateLogMapper.insert(new StateLogEntity()
                    .setMachineCode(machineCode)
                    .setEntityId(entityId)
                    .setFromStatus(from.getValue())
                    .setToStatus(transition.to().getValue())
                    .setEventCode(transition.event().name())
                    .setBizNo(ctx.getBizNo())
                    .setRemark(ctx.getRemark()));
            return;
        }
        log.info(LOG_PREFIX + "{}#{} {} --{}--> {}", machineCode, entityId, from, transition.event(), transition.to());
    }

}
