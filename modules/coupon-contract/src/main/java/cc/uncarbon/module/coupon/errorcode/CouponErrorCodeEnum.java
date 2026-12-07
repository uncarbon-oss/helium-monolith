package cc.uncarbon.module.coupon.errorcode;

import cc.uncarbon.framework.helium.base.errorcode.StructuredErrorCode;
import cc.uncarbon.module.commons.errorcode.ErrorCodeBizGroup;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * 优惠券中台错误码枚举
 * 错误码格式 [A][BB][CCC]
 * [BB] 本枚举内固定为 {@link ErrorCodeBizGroup#COUPON}
 * [CCC] 具体错误代号，百位区分子域：0xx 通用/开放API接入 1xx 计价与核销 2xx 领取与发放 3xx 兑换码 4xx 母版版本计划管理 5xx 预算
 */
@Getter
@AllArgsConstructor
public enum CouponErrorCodeEnum implements StructuredErrorCode {

    /*
     A 开头错误码，表示一般性错误，如用户输入有误
     */
    A20001("签名错误或 AppKey 无效"),
    A20002("时间戳超出允许范围或 nonce 重复"),
    A20003("请求参数有误"),

    /*
     B0xx 通用 / 开放 API 接入
     */
    B20001("业务线已停用"),
    B20002("同一请求号的请求体内容不一致"),

    /*
     B1xx 计价与核销
     */
    B20101("优惠券不存在"),
    B20102("这张券已经不可用了"),
    B20103("这张券已过期或还未生效"),
    B20104("还差 {} 元即可使用"),
    B20105("所选优惠券不能同时使用"),
    B20106("这张券当前时段不可用"),
    B20107("优惠信息已更新，请确认后重试"),
    B20108("优惠券状态已变化，请重新下单"),
    B20109("订单优惠信息有变化，请返回购物车重试"),

    /*
     B2xx 领取与发放
     */
    B20201("活动还没开始或已结束"),
    B20202("这张券已经领完了"),
    B20203("你已经领过了"),
    B20204("今天已经领过了，明天再来"),
    B20205("领取太频繁，请 {} 分钟后重试"),
    B20206("这张券暂不支持领取"),
    B20207("活动太火爆了，换个时间再来吧"),
    B20209("优惠券服务繁忙，请稍后再试"),

    /*
     B3xx 兑换码
     */
    B20301("兑换码无效或已被使用"),
    B20302("尝试次数过多，请 {} 分钟后再试"),
    B20303("你已经兑换过了"),
    B20304("请完成安全验证后继续"),

    /*
     B4xx 母版、版本、计划管理
     */
    B20401("当前状态不允许该操作"),
    B20402("数据已被他人修改，请刷新后重试"),
    B20403("不能审核自己提交的内容"),
    B20404("已有未完成的草稿或待审核版本"),
    B20405("请先终止该母版下的所有计划"),

    /*
     B5xx 预算
     */
    B20501("预算不足"),
    ;private final String errorMsgFriendly;

}
