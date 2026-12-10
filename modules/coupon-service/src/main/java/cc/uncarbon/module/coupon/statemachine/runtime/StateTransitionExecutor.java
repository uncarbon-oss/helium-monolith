package cc.uncarbon.module.coupon.statemachine.runtime;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.coupon.statemachine.contract.StateTransitionContext;
import cc.uncarbon.module.coupon.statemachine.definition.StateMachineDef;

/**
 * 状态流转执行器
 * <p>全模块唯一的状态写入入口，除本接口的实现外不得调用 Mapper 的 casStatus</p>
 * <p>流转与调用方共用同一事务。调用方不得在事务内吞掉这里抛出的异常，否则提交时会因事务已被标记为只能回滚而失败</p>
 */
public interface StateTransitionExecutor {

    /**
     * 推进一条已存在行的状态
     * <ol>
     *     <li>查找 (current, event)，找不到则视为非法流转</li>
     *     <li>执行 guard，不通过则视为非法流转</li>
     *     <li>调用 Mapper 的 casStatus，影响行数不为 1 视为并发冲突</li>
     *     <li>在同一事务内执行 action，失败则连同状态写入一并回滚</li>
     *     <li>audited=true 时写状态流水；否则只打应用日志</li>
     * </ol>
     *
     * @param def      状态机定义
     * @param entityId 行主键
     * @param current  调用方读到的当前状态；与库中不一致时按并发冲突处理
     * @param event    触发事件
     * @param ctx      流转上下文
     * @return 新状态
     */
    <S extends Enum<S> & BaseEnum<Integer>, E extends Enum<E>, C extends StateTransitionContext> S fire(
            StateMachineDef<S, E, C> def, long entityId, S current, E event, C ctx);

    /**
     * 沿起始边创建新行：行尚不存在，由边上的 create 落库，不做 CAS
     *
     * @param def   状态机定义
     * @param event 触发事件
     * @param ctx   流转上下文
     * @return 新行主键
     */
    <S extends Enum<S> & BaseEnum<Integer>, E extends Enum<E>, C extends StateTransitionContext> long fireFromStart(
            StateMachineDef<S, E, C> def, E event, C ctx);

}
