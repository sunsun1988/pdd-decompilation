package com.xunmeng.pinduoduo.app_pay.core.b.a.f;

import android.app.Activity;
import android.util.Log;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_pay.core.b.a.b;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends com.xunmeng.pinduoduo.app_pay.core.b.a.b {
    @Override // com.xunmeng.pinduoduo.app_pay.core.b.a.b
    public boolean a(Activity activity, String str, b.InterfaceC0409b interfaceC0409b) {
        HashMap<String, String> hashMap = new HashMap<>();
        if (!com.xunmeng.pinduoduo.auth_pay.finshellpay.a.a(activity)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072b8", "0");
            if (interfaceC0409b != null) {
                interfaceC0409b.a(b.a.h().i(4).l(hashMap));
            }
            return false;
        }
        try {
            if (com.xunmeng.pinduoduo.auth_pay.finshellpay.a.c(activity, new JSONObject(str))) {
                if (interfaceC0409b != null) {
                    interfaceC0409b.a(b.a.g().l(hashMap));
                }
            } else if (interfaceC0409b != null) {
                interfaceC0409b.a(b.a.h());
            }
        } catch (Exception e) {
            l.K(hashMap, Consts.ERROR_MSG, Log.getStackTraceString(e));
            if (interfaceC0409b != null) {
                interfaceC0409b.a(b.a.h().i(-1).k(9).l(hashMap));
            }
        }
        return false;
    }

    public b(int i) {
        super(i);
    }
}
