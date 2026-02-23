package com.xunmeng.pinduoduo.auth_pay.a;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.pay_core.PayResultInfo;
import com.xunmeng.pinduoduo.sa.aop.b;
import org.json.JSONException;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    /* JADX WARN: Removed duplicated region for block: B:21:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(int r5, android.content.Intent r6) {
        /*
            r5 = 1
            java.lang.Object[] r0 = new java.lang.Object[r5]
            r1 = 0
            r0[r1] = r6
            java.lang.String r1 = ""
            java.lang.String r2 = "\u0005\u00072FP\u0005\u0007%s"
            java.lang.String r3 = "0"
            com.xunmeng.core.log.Logger.logI(r1, r2, r3, r0)
            com.xunmeng.pinduoduo.pay_core.PayResultInfo r0 = new com.xunmeng.pinduoduo.pay_core.PayResultInfo
            r0.<init>()
            r2 = 9
            r0.setPaymentType(r2)
            r2 = -1
            if (r6 == 0) goto L5f
            android.os.Bundle r6 = com.xunmeng.pinduoduo.aop_defensor.j.n(r6)
            if (r6 == 0) goto L5f
            java.lang.String r4 = "pay_result"
            java.lang.String r6 = r6.getString(r4)
            boolean r4 = android.text.TextUtils.isEmpty(r6)
            if (r4 != 0) goto L5a
            java.lang.String r4 = "success"
            boolean r4 = com.xunmeng.pinduoduo.aop_defensor.l.S(r6, r4)
            if (r4 == 0) goto L3c
            java.lang.String r6 = "\u0005\u00072Gm"
            com.xunmeng.core.log.Logger.logI(r1, r6, r3)
            goto L60
        L3c:
            java.lang.String r5 = "fail"
            boolean r5 = com.xunmeng.pinduoduo.aop_defensor.l.S(r6, r5)
            if (r5 == 0) goto L4b
            java.lang.String r5 = "\u0005\u00072Gn"
            com.xunmeng.core.log.Logger.logI(r1, r5, r3)
            r5 = 2
            goto L60
        L4b:
            java.lang.String r5 = "cancel"
            boolean r5 = com.xunmeng.pinduoduo.aop_defensor.l.S(r6, r5)
            if (r5 == 0) goto L5f
            java.lang.String r5 = "\u0005\u00072Gp"
            com.xunmeng.core.log.Logger.logI(r1, r5, r3)
            r5 = 3
            goto L60
        L5a:
            java.lang.String r5 = "\u0005\u00072GZ"
            com.xunmeng.core.log.Logger.logI(r1, r5, r3)
        L5f:
            r5 = -1
        L60:
            r0.setPayResult(r5)
            if (r5 != r2) goto L6a
            r5 = 8
            r0.setUndefineCode(r5)
        L6a:
            c(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.auth_pay.a.a.b(int, android.content.Intent):void");
    }

    public static boolean a(Activity activity, String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ff\u0005\u0007%s", "0", str);
        if (activity != null && !TextUtils.isEmpty(str)) {
            String str2 = null;
            try {
                str2 = k.a(str).optString("tn");
            } catch (JSONException e) {
                Logger.e("UnionPayActivity", e);
            }
            if (TextUtils.isEmpty(str2)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072FO", "0");
                return false;
            }
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.unionpay", "com.unionpay.uppay.PayActivity"));
            intent.putExtra("paydata", str2);
            intent.putExtra("reqOriginalId", 0);
            try {
                b.c(activity, intent, 10001, "com.xunmeng.pinduoduo.auth_pay.a.a_2#a");
                return true;
            } catch (Exception e2) {
                Logger.e("UnionPayActivity", e2);
                return false;
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Fh", "0");
        return false;
    }

    private static void c(PayResultInfo payResultInfo) {
        Message0 message0 = new Message0("pay_message");
        message0.put("extra", payResultInfo);
        MessageCenter.getInstance().send(message0);
    }
}
