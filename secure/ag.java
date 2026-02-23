package com.xunmeng.pinduoduo.secure;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.secure.i;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ag {

    /* renamed from: a  reason: collision with root package name */
    public static String f20524a;
    private boolean g;
    private boolean h;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final ag f20527a = new ag();
    }

    public void c(int i, String str) {
        d(i, str, false);
    }

    public void d(int i, String str, boolean z) {
        if (i != 0 && com.xunmeng.pinduoduo.secure.d.g.d()) {
            if (com.xunmeng.pinduoduo.app_status.c.a() || z) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074ML\u0005\u0007%s", "0", Integer.valueOf(i));
                try {
                    long realLocalTimeV2 = TimeStamp.getRealLocalTimeV2();
                    i.a l = new i.a().g(com.aimi.android.common.auth.b.g()).h(com.xunmeng.pinduoduo.basekit.a.b.b().e()).j(Long.valueOf(TimeStamp.getRealLocalTimeV2())).k(i).l(str);
                    if (!TextUtils.isEmpty(f20524a)) {
                        l.i(f20524a);
                    }
                    Map<String, Object> sdr = SecureNative.sdr(NewBaseApplication.getContext(), l.m().h());
                    int i2 = i.i(sdr);
                    String j = i.j(sdr, "x-d1");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("x_d1", j);
                    jSONObject.put("code", i2);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074MS\u0005\u0007%s", "0", jSONObject.toString());
                    long realLocalTimeV22 = TimeStamp.getRealLocalTimeV2();
                    HashMap<String, String> b = com.xunmeng.pinduoduo.aj.c.b();
                    b.put("x-d-t", String.valueOf(realLocalTimeV22 - realLocalTimeV2));
                    HttpCall.get().method("POST").url(com.xunmeng.pinduoduo.secure.a.b.a()).params(jSONObject.toString()).header(b).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.secure.ag.1
                        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                        /* renamed from: b */
                        public void onResponseSuccess(int i3, JSONObject jSONObject2) {
                            if (jSONObject2 == null) {
                                return;
                            }
                            String optString = jSONObject2.optString("sr");
                            if (!TextUtils.isEmpty(optString) && !TextUtils.equals(optString.toLowerCase(), "null")) {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00074MJ\u0005\u0007%s\u0005\u0007%s", "0", ag.f20524a, optString);
                                ag.f20524a = optString;
                            }
                        }
                    }).build().execute();
                } catch (Throwable th) {
                    Logger.e("pdd.spHelper", th);
                }
            }
        }
    }

    private ag() {
        this.g = false;
        this.h = false;
    }

    public void e() {
        if (!com.xunmeng.pinduoduo.secure.d.g.d()) {
            return;
        }
        ThreadPool.getInstance().periodTask(ThreadBiz.SECURE, "spHelper#srr", new Runnable() { // from class: com.xunmeng.pinduoduo.secure.ag.2
            @Override // java.lang.Runnable
            public void run() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074MI\u0005\u0007%s", "0", Long.valueOf(TimeStamp.getRealLocalTimeV2()));
                ag.b().c(7, com.pushsdk.a.d);
            }
        }, Consts.UPLOAD_TIME_OUT, Consts.UPLOAD_TIME_OUT);
    }

    public int f(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        char c = 65535;
        switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
            case -863825202:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "pdd_home")) {
                    c = 1;
                    break;
                }
                break;
            case 16805961:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "pdd_goods_detail")) {
                    c = 2;
                    break;
                }
                break;
            case 103149417:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "login")) {
                    c = 0;
                    break;
                }
                break;
            case 710810187:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "order.html")) {
                    c = 3;
                    break;
                }
                break;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    if (c != 3 || this.h) {
                        return 0;
                    }
                    this.h = true;
                    return 6;
                } else if (this.g) {
                    return 0;
                } else {
                    this.g = true;
                    return 5;
                }
            }
            return 4;
        }
        return 2;
    }

    public static ag b() {
        return a.f20527a;
    }
}
