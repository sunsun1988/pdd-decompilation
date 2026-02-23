package com.xunmeng.pinduoduo.pdddiinterface;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.ab.api.e;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.pdddiinterface.network.b;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static long f18964a;
    public static long b;
    public static boolean c;
    private static volatile OkHttpClient h;
    private static com.xunmeng.pinduoduo.pdddiinterface.a.a<OkHttpClient> i = new com.xunmeng.pinduoduo.pdddiinterface.a.a<OkHttpClient>() { // from class: com.xunmeng.pinduoduo.pdddiinterface.a.1
        @Override // com.xunmeng.pinduoduo.pdddiinterface.a.a
        /* renamed from: a */
        public OkHttpClient b() {
            return a.f();
        }
    };
    private static volatile b.a<com.xunmeng.pinduoduo.pdddiinterface.network.a.a, com.xunmeng.pinduoduo.pdddiinterface.network.a.b> j;

    public static b.a<com.xunmeng.pinduoduo.pdddiinterface.network.a.a, com.xunmeng.pinduoduo.pdddiinterface.network.a.b> e() {
        if (j == null) {
            synchronized (com.xunmeng.pinduoduo.pdddiinterface.network.a.b.b.class) {
                if (j == null) {
                    j = new com.xunmeng.pinduoduo.pdddiinterface.network.a.b.b(i);
                }
            }
        }
        return j;
    }

    public static OkHttpClient f() {
        if (h == null) {
            synchronized (a.class) {
                if (h == null) {
                    d();
                    String configuration = Configuration.getInstance().getConfiguration("galerie_upload.rw_limit", "36");
                    String configuration2 = Configuration.getInstance().getConfiguration("galerie_upload.co_limit", "12");
                    f18964a = 36L;
                    b = 12L;
                    f18964a = Long.parseLong(configuration);
                    b = Long.parseLong(configuration2);
                    h = new OkHttpClient.a().Q(f18964a, TimeUnit.SECONDS).R(f18964a, TimeUnit.SECONDS).P(b, TimeUnit.SECONDS).ao();
                }
            }
        }
        return h;
    }

    public static void d() {
        c = AbTest.instance().isFlowControl("ab_enable_speed_limit_6010", true);
        AbTest.instance().addAbChangeListener(new e() { // from class: com.xunmeng.pinduoduo.pdddiinterface.a.2
            @Override // com.xunmeng.core.ab.api.e
            public void b() {
                a.c = AbTest.instance().isFlowControl("ab_enable_speed_limit_6010", true);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074jn\u0005\u0007%b", "0", Boolean.valueOf(a.c));
            }
        });
    }

    public static boolean g() {
        return c;
    }
}
