package com.xunmeng.pinduoduo.app_pay.core.signed.wxcredit;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.pay_core.common.PayParam;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e {
    public static boolean a(PayParam payParam) {
        String valueFromExtra = payParam.getValueFromExtra("sign_scene");
        if (payParam.getPaymentType() == 12 && (TextUtils.equals("19", valueFromExtra) || TextUtils.equals("33", valueFromExtra))) {
            return true;
        }
        return false;
    }

    public static boolean b(PayParam payParam) {
        String valueFromExtra = payParam.getValueFromExtra("sign_scene");
        if (!TextUtils.equals("19", valueFromExtra) && !TextUtils.equals("32", valueFromExtra) && !TextUtils.equals("33", valueFromExtra)) {
            return false;
        }
        return true;
    }
}
