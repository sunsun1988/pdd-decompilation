package com.xunmeng.pinduoduo.pay_core.common;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {
    public static PayMethod a(int i) {
        PayMethod payMethod;
        switch (i) {
            case 1:
            case 5:
            case 8:
                return new PayMethod(5, ImString.getString((int) R.string.pay_core_method_name_alipay), com.pushsdk.a.d, 1, new int[0]);
            case 2:
                return new PayMethod(2, ImString.getString((int) R.string.pay_core_method_name_wechat), com.pushsdk.a.d, 1, new int[0]);
            case 3:
                return new PayMethod(3, ImString.getString((int) R.string.pay_core_method_name_qq_wallet), com.pushsdk.a.d, 1, new int[0]);
            case 4:
            case 16:
            default:
                payMethod = null;
                break;
            case 6:
                return new PayMethod(6, ImString.getString((int) R.string.pay_core_method_name_wechat_friend), com.pushsdk.a.d, 1, new int[0]);
            case 7:
                return new PayMethod(7, ImString.getString((int) R.string.pay_core_method_name_huabei), com.pushsdk.a.d, 1, new int[0]);
            case 9:
                return new PayMethod(9, ImString.getString((int) R.string.pay_core_method_name_unionpay), com.pushsdk.a.d, 1, new int[0]);
            case 10:
                return new PayMethod(10, ImString.getString((int) R.string.pay_core_method_name_dd_wallet), com.pushsdk.a.d, 1, new int[0]);
            case 11:
                return new PayMethod(11, ImString.getString((int) R.string.pay_core_method_name_huabei_full_pay), com.pushsdk.a.d, 1, new int[0]);
            case 12:
                return new PayMethod(12, ImString.getString((int) R.string.pay_core_method_name_wechat_credit_pay), com.pushsdk.a.d, 1, new int[0]);
            case 13:
                return new PayMethod(13, ImString.getString((int) R.string.pay_core_method_name_bank_transfer), com.pushsdk.a.d, 1, new int[0]);
            case 14:
                return new PayMethod(14, ImString.getString((int) R.string.pay_core_method_name_wallet_credit_installment), com.pushsdk.a.d, 1, new int[0]);
            case 15:
                return new PayMethod(15, ImString.getString((int) R.string.pay_core_method_name_fin_shell_pay), com.pushsdk.a.d, 1, new int[0]);
            case 17:
                return new PayMethod(17, ImString.getString((int) R.string.pay_core_method_name_wechat_credit_pay), com.pushsdk.a.d, 1, new int[0]);
            case 18:
                payMethod = new PayMethod(18, ImString.getString((int) R.string.pay_core_method_name_dcep_pay), com.pushsdk.a.d, 1, new int[0]);
                break;
        }
        Logger.logE("PayMethodFactory", "not supported paymentType: " + i, "0");
        return payMethod;
    }
}
