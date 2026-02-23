package com.xunmeng.pinduoduo.safe_mode_impl;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.safemode.aa;
import com.xunmeng.pinduoduo.safemode.ad;
import com.xunmeng.pinduoduo.safemode.l;
import com.xunmeng.pinduoduo.safemode.o;
import java.io.File;
import xmg.mobilebase.kenit.entry.ApplicationLike;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final Object f20069a = new Object();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.safe_mode_impl.a$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass1 implements aa {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Application f20070a;
        final /* synthetic */ o b;

        @Override // com.xunmeng.pinduoduo.safemode.aa
        public void c(int i) {
            boolean z = true;
            if (i != -2) {
                if (i != -1) {
                    z = false;
                } else {
                    l.b(this.f20070a, c.f20072a);
                    this.b.p();
                }
            } else {
                l.a(this.f20070a, b.f20071a);
                this.b.p();
            }
            if (z) {
                synchronized (a.f20069a) {
                    try {
                        long j = 4000;
                        long h = 4000 - com.aimi.android.common.build.b.h();
                        if (h >= 0) {
                            j = h;
                        }
                        a.f20069a.wait(j);
                    } catch (Exception e) {
                        Logger.e("Pdd.SafeMode", e);
                    }
                }
            }
        }

        AnonymousClass1(Application application, o oVar) {
            this.f20070a = application;
            this.b = oVar;
        }
    }

    public static void e() {
        Object obj = f20069a;
        synchronized (obj) {
            obj.notify();
        }
    }

    public static void b(ApplicationLike applicationLike, String str) {
        Application application = applicationLike.getApplication();
        o oVar = o.e;
        oVar.f(application, str, new d(), new AnonymousClass1(application, oVar));
        if (c()) {
            Log.i("Pdd.SafeMode", "enter safe mode!");
            try {
                xmg.mobilebase.kenit.lib.a.c.a(applicationLike);
            } catch (Exception e) {
                Logger.e("Pdd.SafeMode", e);
            }
        }
    }

    public static boolean c() {
        boolean m = com.aimi.android.common.build.b.m();
        boolean i = o.e.i();
        if (!m && !i) {
            return false;
        }
        return true;
    }

    public static File d(Context context) {
        return ad.f(context);
    }
}
