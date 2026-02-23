package com.xunmeng.pinduoduo.wallet.withdraw;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PropsBean {

    /* renamed from: a  reason: collision with root package name */
    String f25913a;
    String b;
    String c;
    WithdrawResult d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static PropsBean e(String str) {
        if (str == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075NK", "0");
            return null;
        }
        try {
            JSONObject a2 = k.a(str);
            PropsBean propsBean = new PropsBean();
            propsBean.b = a2.optString("amount");
            propsBean.c = a2.optString("way");
            propsBean.f25913a = a2.optString("fee");
            String optString = a2.optString("response");
            propsBean.d = (WithdrawResult) JSONFormatUtils.fromJson(optString, WithdrawResult.class);
            Logger.logI("DDPay.PropsBean", optString, "0");
            return propsBean;
        } catch (JSONException e) {
            Logger.e("DDPay.PropsBean", e);
            return null;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class WithdrawResult {
        List<Item> status_list;
        String yellow_notice;

        /* compiled from: Pdd */
        /* loaded from: classes6.dex */
        static class Item {
            String content;
            String phone;
            String status_desc;

            Item() {
            }
        }
    }
}
