package com.xunmeng.pinduoduo.lego.util;

import android.content.Context;
import android.support.v4.app.Fragment;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.lego.v8.component.n;
import com.xunmeng.pinduoduo.lego.v8.core.c;
import com.xunmeng.pinduoduo.lego.v8.core.l;
import com.xunmeng.pinduoduo.lego.v8.core.p;
import com.xunmeng.pinduoduo.lego.v8.core.w;
import com.xunmeng.pinduoduo.lego.v8.g.f;
import com.xunmeng.pinduoduo.m2.core.ae;
import com.xunmeng.pinduoduo.m2.m2function.M2Jni;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements com.xunmeng.pinduoduo.lego.dependency.c {
    public static com.xunmeng.pinduoduo.lego.v8.core.c c(Context context) {
        return d(context, null);
    }

    static {
        com.xunmeng.pinduoduo.lego.dependency.a.a(new w());
        com.xunmeng.pinduoduo.lego.dependency.a.b(new f());
        com.xunmeng.pinduoduo.lego.dependency.a.c(new n());
        com.xunmeng.pinduoduo.lego.dependency.a.d(new ae());
        com.xunmeng.pinduoduo.lego.dependency.a.e(new p());
        com.xunmeng.pinduoduo.lego.dependency.a.f(new l());
        com.xunmeng.pinduoduo.lego.dependency.a.h(new b());
        M2Jni.init();
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073MX", "0");
    }

    public static void b() {
        PLog.logI("LegoContextHelper", "init", "0");
    }

    public static com.xunmeng.pinduoduo.lego.v8.core.c d(Context context, Fragment fragment) {
        c.a cS = com.xunmeng.pinduoduo.lego.v8.core.c.cS(context);
        cS.a(fragment);
        return cS.b();
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.c
    public void a() {
    }
}
