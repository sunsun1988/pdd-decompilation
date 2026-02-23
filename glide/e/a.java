package com.xunmeng.pinduoduo.glide.e;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.bumptech.glide.load.engine.executor.a;
import com.bumptech.glide.load.resource.c.m;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.glide.pdic.b;
import java.io.File;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static String B;
    private static volatile a C;
    private c D;

    private static c F() {
        Class<? extends c> cls = d.f15556a;
        if (cls != null) {
            try {
                return cls.newInstance();
            } catch (Exception e) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073xx\u0005\u0007%s\u0005\u0007%s", "0", cls.toString(), e.toString());
                return null;
            }
        }
        return null;
    }

    static a a() {
        if (C == null) {
            C = new a();
        }
        return C;
    }

    public static String f() {
        if (TextUtils.isEmpty(B) || l.R("dummy", B)) {
            B = okhttp3.internal.c.N(E().C().k());
        }
        return B;
    }

    public static void A(String str, b.a aVar) {
        E().C().o(str, aVar);
    }

    private static c E() {
        c cVar = a().D;
        if (cVar == null) {
            cVar = F();
            a().D = cVar;
        }
        if (cVar == null) {
            return new e();
        }
        return cVar;
    }

    public static com.bumptech.glide.j.a b() {
        return E().C().d();
    }

    public static com.xunmeng.pinduoduo.glide.d.a c() {
        return E().C().e();
    }

    public static boolean d() {
        return E().C().f();
    }

    public static String e() {
        return E().C().j();
    }

    public static Map<String, String> g(Context context) {
        return E().C().g(context);
    }

    public static int h() {
        return E().C().i();
    }

    public static int i() {
        return E().C().h();
    }

    public static boolean j(String str) {
        return E().C().l(str);
    }

    public static com.xunmeng.pinduoduo.glide.a.a k(String str) {
        return E().C().m(str);
    }

    public static boolean l(Context context, String str) {
        return E().C().n(context, str);
    }

    public static boolean m(Context context, String str) {
        return E().C().p(context, str);
    }

    public static Map<String, String> n() {
        return E().C().q();
    }

    public static String o() {
        return E().C().r();
    }

    public static String p(String str) {
        return E().C().s(str);
    }

    public static String q(String str) {
        return E().C().t(str);
    }

    public static boolean r(int i, String str, long j) {
        return E().C().u(i, str, j);
    }

    public static File s() {
        return E().C().v();
    }

    public static void t() {
        E().C().y();
    }

    public static Pair<com.xunmeng.basiccomponent.cdn.f.a, String> u() {
        return E().C().w();
    }

    public static boolean v(String str) {
        return E().C().x(str);
    }

    public static m w(String str) {
        return E().C().z(str);
    }

    public static a.InterfaceC0103a x() {
        return E().C().A();
    }

    public static String y(String str, String str2) {
        return E().C().B(str, str2);
    }

    public static boolean z(String str, boolean z) {
        return h.g(y(str, String.valueOf(z)));
    }

    private a() {
    }
}
