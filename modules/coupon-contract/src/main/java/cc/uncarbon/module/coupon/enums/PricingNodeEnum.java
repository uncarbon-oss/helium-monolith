package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * 计价节点：节点之间串行，顺序由 value 决定
 */
@EnumDict(name = "计价节点")
@Getter
@AllArgsConstructor
public enum PricingNodeEnum implements BaseEnum<Integer> {

    ITEM_PROMO(10, "单品促销"),
    SHOP_COUPON(20, "店铺券"),
    PLATFORM_COUPON(30, "平台券"),
    PAYMENT_COUPON(40, "支付券"),


    ;@EnumValue
    private final Integer value;
    private final String label;

}
