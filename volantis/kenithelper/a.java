package com.xunmeng.pinduoduo.volantis.kenithelper;

import android.content.Context;
import android.content.Intent;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.j;
import java.lang.Thread;
import xmg.mobilebase.kenit.entry.ApplicationLike;
import xmg.mobilebase.kenit.lib.util.a;
import xmg.mobilebase.kenit.loader.shareutil.ShareKenitThread;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static long f25254a;
    public static long b;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.volantis.kenithelper.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0929a {
        private final Context d;
        private final ApplicationLike e;
        private Thread.UncaughtExceptionHandler f;
        private boolean g = true;
        private xmg.mobilebase.kenit.lib.e.c h;
        private xmg.mobilebase.kenit.lib.e.d i;
        private xmg.mobilebase.kenit.lib.c.b j;

        public void c() {
            ApplicationLike applicationLike = this.e;
            if (applicationLike != null && this.d != null) {
                c.a(applicationLike);
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f;
                if (uncaughtExceptionHandler == null) {
                    uncaughtExceptionHandler = new f();
                }
                c.c(uncaughtExceptionHandler);
                c.d(this.g);
                ShareKenitThread.setImpl(new com.xunmeng.pinduoduo.volantis.kenithelper.b.c());
                c.f(this.e, this.h, this.i, this.j);
                xmg.mobilebase.kenit.lib.a.a.o(this.d);
                return;
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075zq", "0");
        }

        public C0929a(ApplicationLike applicationLike) {
            this.e = applicationLike;
            this.d = applicationLike.getApplication();
        }

        public C0929a a(boolean z) {
            this.g = z;
            return this;
        }

        public C0929a b(xmg.mobilebase.kenit.lib.c.b bVar) {
            this.j = bVar;
            return this;
        }
    }

    public static void j(Context context, String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075z1\u0005\u0007%s", "0", str);
        c.i(context, str);
    }

    public static C0929a g(ApplicationLike applicationLike) {
        return new C0929a(applicationLike);
    }

    public static void n(a.InterfaceC0981a interfaceC0981a) {
        if (interfaceC0981a == null) {
            interfaceC0981a = new com.xunmeng.pinduoduo.volantis.kenithelper.a.c();
        }
        c.e(interfaceC0981a);
    }

    public static boolean c(ApplicationLike applicationLike, String str) {
        return c.g(applicationLike, str);
    }

    public static boolean d() {
        return c.j();
    }

    public static int e() {
        return c.k();
    }

    public static boolean f() {
        Intent tinkerResultIntent;
        ApplicationLike h = h();
        if (h == null || (tinkerResultIntent = h.getTinkerResultIntent()) == null) {
            return false;
        }
        return j.a(tinkerResultIntent, "intent_patch_oat_file_exist", false);
    }

    public static ApplicationLike h() {
        return c.b();
    }

    public static String m() {
        return c.l();
    }

    public static void i(Context context) {
        c.h(context);
    }

    public static void k(long j) {
        f25254a = j;
    }

    public static void l(long j) {
        b = j;
    }
}
