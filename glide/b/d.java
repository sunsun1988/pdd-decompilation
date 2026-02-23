package com.xunmeng.pinduoduo.glide.b;

import android.os.Build;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    private static d d;
    private OkHttpClient c;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        static d f15534a = new d();
    }

    public static d a() {
        if (d == null) {
            d = a.f15534a;
        }
        return d;
    }

    private OkHttpClient e(int i) {
        OkHttpClient.a aS = new OkHttpClient().aS();
        aS.aa(new b());
        aS.ak(new e());
        aS.M(new com.xunmeng.pinduoduo.glide.b.a());
        aS.ae(OkHttpClient.StartedReqRetryOnConnectionFailureStrategy.CanNotRetry);
        aS.U(true);
        if (com.xunmeng.pinduoduo.glide.config.d.c().z()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Protocol.HTTP_1_1);
            aS.ag(arrayList);
        }
        aS.T(true).S(com.xunmeng.pinduoduo.glide.config.c.c().E());
        long j = i;
        aS.Q(j, TimeUnit.MILLISECONDS).P(j, TimeUnit.MILLISECONDS).R(j, TimeUnit.MILLISECONDS);
        if (Build.VERSION.SDK_INT > 25) {
            aS.ab(new com.xunmeng.pinduoduo.http.a());
        }
        if (com.xunmeng.pinduoduo.glide.config.d.c().A()) {
            int G = com.xunmeng.pinduoduo.glide.config.c.c().G();
            aS.V(true);
            aS.W(G);
            Logger.logI("Image.OkHttpProvider", "OkHttp fastFallback enable, fastFallbackTimeout:" + G, "0");
        }
        if (com.bumptech.glide.g.a().ae()) {
            Dispatcher dispatcher = new Dispatcher(com.xunmeng.pinduoduo.glide.config.c.c().r());
            dispatcher.c(com.xunmeng.pinduoduo.glide.config.c.c().p());
            aS.af(dispatcher);
        }
        OkHttpClient ao = aS.ao();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073xj\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(i), Integer.valueOf(l.q(ao)));
        return ao;
    }

    public OkHttpClient b() {
        OkHttpClient okHttpClient;
        OkHttpClient okHttpClient2 = this.c;
        if (okHttpClient2 != null) {
            return okHttpClient2;
        }
        synchronized (this) {
            if (this.c == null) {
                this.c = e(com.xunmeng.pinduoduo.glide.config.c.c().F());
            }
            okHttpClient = this.c;
        }
        return okHttpClient;
    }

    private d() {
    }
}
