package com.xunmeng.pinduoduo.express.util;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static int f14813a = 100442;
    public static int b = 1;
    public static final String c = "coupon_push.html?lego_minversion=5.75.0&lego_ssr_api=" + Uri.encode("/api/pdd_order_v2/get_config/coupon_push") + "&lego_type=v8";

    public static com.xunmeng.pinduoduo.popup.highlayer.a d(Context context, String str, String str2, String str3, final String str4, boolean z, com.xunmeng.pinduoduo.popup.highlayer.a.a aVar) {
        Logger.logI("ExpressHighLayerUtil", "showHighLayer, url: " + str + ", data: " + str2 + ", name: " + str3, "0");
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            com.xunmeng.pinduoduo.popup.highlayer.a.b w = com.xunmeng.pinduoduo.popup.j.w();
            w.b(str).c(str3).d(str2).s(new com.xunmeng.pinduoduo.popup.highlayer.e() { // from class: com.xunmeng.pinduoduo.express.util.d.1
                @Override // com.xunmeng.pinduoduo.popup.highlayer.e
                public void b(com.xunmeng.pinduoduo.popup.highlayer.a aVar2, int i, String str5) {
                    super.b(aVar2, i, str5);
                    Logger.logI("ExpressHighLayerUtil", "errorMsg:" + str5, "0");
                    HashMap hashMap = new HashMap();
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "errorCode", String.valueOf(i));
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "errorMsg", str5);
                    ITracker.error().e(d.f14813a).d(d.b).f(str4).g(hashMap).l();
                }
            });
            if (aVar != null) {
                w.r(aVar);
            }
            if (z) {
                w.j();
            }
            return w.A(activity);
        }
        return null;
    }
}
