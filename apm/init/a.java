package com.xunmeng.pinduoduo.apm.init;

import android.app.Application;
import com.xunmeng.pinduoduo.apm.common.thread.PapmThreadPool;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f6623a;

    public static void b(Application application, String str, long j) {
        if (com.android.efix.d.c(new Object[]{application, str, new Long(j)}, null, f6623a, true, 3175).f1422a) {
            return;
        }
        if (str == null) {
            str = com.pushsdk.a.d;
        }
        com.xunmeng.pinduoduo.apm.common.c.h().i(application, str, new n(), j);
        com.xunmeng.pinduoduo.apm.crash.core.a.l().m(new f());
    }

    public static void c() {
        if (com.android.efix.d.c(new Object[0], null, f6623a, true, 3177).f1422a || !com.xunmeng.pinduoduo.apm.crash.core.a.l().o()) {
            return;
        }
        com.xunmeng.pinduoduo.apm.crash.core.a.l().n();
        PapmThreadPool.b().c(new Runnable() { // from class: com.xunmeng.pinduoduo.apm.init.a.1
            @Override // java.lang.Runnable
            public void run() {
                PddPapmHelper.e();
                com.xunmeng.pinduoduo.apm.crash.core.b.c();
                PddPapmHelper.d();
                PddPapmHelper.n();
                PddPapmHelper.p();
                com.xunmeng.pinduoduo.apm.c.d.b();
            }
        });
        com.xunmeng.pinduoduo.appstartup.components.startupcomplete.g.c(new b());
        com.xunmeng.pinduoduo.apm.common.c.h().B(new l());
        com.xunmeng.pinduoduo.apm.crash.core.a.l().J(new k());
        com.xunmeng.pinduoduo.apm.crash.core.a.l().H(new m());
    }

    public static void d(Application application, String str, long j) {
        if (com.android.efix.d.c(new Object[]{application, str, new Long(j)}, null, f6623a, true, 3179).f1422a) {
            return;
        }
        b(application, str, j);
        c();
    }
}
