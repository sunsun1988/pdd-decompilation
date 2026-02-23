package com.xunmeng.pinduoduo.effectservice_cimpl.d;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.xunmeng.pinduoduo.effect_plgx.ELogger;
import com.xunmeng.pinduoduo.effect_plgx.External;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    private static final String b = g.a("OmsConfigUtils");
    private static com.xunmeng.pinduoduo.effectservice_cimpl.entity.a c;

    public static synchronized String a() {
        synchronized (d.class) {
            com.xunmeng.pinduoduo.effectservice_cimpl.entity.a aVar = c;
            if (aVar != null && !TextUtils.isEmpty(aVar.f14585a)) {
                return c.f14585a;
            }
            com.xunmeng.pinduoduo.effectservice_cimpl.entity.a d = d();
            c = d;
            if (d != null && !TextUtils.isEmpty(d.f14585a)) {
                return c.f14585a;
            }
            return null;
        }
    }

    private static com.xunmeng.pinduoduo.effectservice_cimpl.entity.a d() {
        String configuration = External.instance.configuration().getConfiguration("video_album.oms_configs", com.pushsdk.a.d);
        ELogger logger = External.instance.logger();
        String str = b;
        logger.i(str, "configJson :" + configuration);
        com.xunmeng.pinduoduo.effectservice_cimpl.entity.a aVar = null;
        if (TextUtils.isEmpty(configuration)) {
            return null;
        }
        try {
            com.xunmeng.pinduoduo.effectservice_cimpl.entity.a aVar2 = (com.xunmeng.pinduoduo.effectservice_cimpl.entity.a) new Gson().fromJson(configuration, (Class<Object>) com.xunmeng.pinduoduo.effectservice_cimpl.entity.a.class);
            try {
                External.instance.logger().i(str, "GeneralConfigSupplier get() success");
                return aVar2;
            } catch (Exception e) {
                e = e;
                aVar = aVar2;
                External.instance.logger().e(b, "GeneralConfigSupplier get() failed", e);
                return aVar;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }
}
