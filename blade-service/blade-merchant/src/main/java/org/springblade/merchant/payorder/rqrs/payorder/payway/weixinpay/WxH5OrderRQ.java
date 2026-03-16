package org.springblade.merchant.payorder.rqrs.payorder.payway.weixinpay;

import org.springblade.merchant.payorder.rqrs.payorder.CommonPayDataRQ;
import lombok.Data;
import org.springblade.oss.constant.CS;

/*
 * 支付方式： WX_H5
 */
@Data
public class WxH5OrderRQ extends CommonPayDataRQ {

    /** 构造函数 **/
    public WxH5OrderRQ() {
        this.setWayCode(CS.PAY_WAY_CODE.WX_H5);
    }

}
