package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * 券补偿深度枚举
 *
 * <p>记录这张券是不是"补偿券"，以及它是第几层补偿。
 * "补偿券不再补偿"：补偿券本身如果再被退款，系统不会再给它生成第二张补偿券，防止套利。
 */
@EnumDict(name = "券补偿深度")
@Getter
@AllArgsConstructor
public enum CompensationDepthEnum implements BaseEnum<Integer> {

    /**
     * 普通券：用户直接领到的券（领取、系统发放、批量导入、兑换码等），不是因为退款产生的
     */
    NORMAL(0, "普通券"),

    /**
     * 补偿券：这张券是某次部分退款时，系统为了补偿用户而发出的；补偿券不再补偿（再次退款不生成第二张补偿券，防套利）
     */
    COMPENSATION(1, "补偿券"),


    ;@EnumValue
    private final Integer value;
    private final String label;

}
