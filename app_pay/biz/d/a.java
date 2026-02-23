package com.xunmeng.pinduoduo.app_pay.biz.d;

import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static String d(int i) {
        if (i != 2) {
            if (i != 5) {
                if (i != 10) {
                    if (i != 12 && i != 17) {
                        return com.pushsdk.a.d;
                    }
                    return ImString.getString((int) R.string.app_pay_payment_credit_pay_result);
                }
                return ImString.getString((int) R.string.pay_core_pap_pay_ddp);
            }
            return ImString.getString((int) R.string.pay_core_pap_pay_alipay);
        }
        return ImString.getString((int) R.string.pay_core_pap_pay_wechat);
    }

    public static int a() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("Payment.app_pay_common_query_allow_sign_or_create_repeat_num", "4"), 4);
    }

    public static int b() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("Payment.app_pay_common_query_allow_sign_or_create_repeat_time", "800"), 800);
    }

    public static String c() {
        return Configuration.getInstance().getConfiguration("Payment.app_pay_common_query_allow_sign_or_create_repeat_failed_toast", ImString.getString((int) R.string.app_pay_wx_credit_sign_in_pay_failed_toast));
    }
}
