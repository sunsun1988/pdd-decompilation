package com.xunmeng.pinduoduo.app_default_home;

import android.os.SystemClock;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e {
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static e f7192a = new e();
    }

    public void b() {
        if (this.i) {
            return;
        }
        this.i = true;
        PLog.logI(com.pushsdk.a.d, "\u0005\u000722p", "0");
        f();
    }

    public void c() {
        if (this.j) {
            return;
        }
        this.j = true;
        PLog.logI(com.pushsdk.a.d, "\u0005\u000722C", "0");
        com.xunmeng.pinduoduo.app_default_home.d.a.a().b("home_template_render_end");
    }

    public void d() {
        if (this.l) {
            return;
        }
        this.l = true;
        PLog.logI(com.pushsdk.a.d, "\u0005\u000722D", "0");
        if (this.l && this.m) {
            g();
        }
    }

    public void e() {
        if (this.m) {
            return;
        }
        this.m = true;
        PLog.logI(com.pushsdk.a.d, "\u0005\u000722E", "0");
        if (this.l && this.m) {
            g();
        }
    }

    public void f() {
        if (this.k) {
            return;
        }
        this.k = true;
        PLog.logI(com.pushsdk.a.d, "\u0005\u000722F", "0");
        com.xunmeng.pinduoduo.app_default_home.d.a.a().b("home_10icon_ready");
        com.xunmeng.pinduoduo.q.b.a().n("home_10icon_ready", SystemClock.elapsedRealtime());
        com.xunmeng.pinduoduo.app_default_home.d.a.a().e();
        com.xunmeng.pinduoduo.appstartup.components.startupcomplete.a.e();
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Home, "DefaultHomeFragmentDouble#onRenderEnd", f.f7212a, VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT);
        com.xunmeng.pinduoduo.at.a.a().c();
    }

    public void g() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000722Z", "0");
        com.xunmeng.pinduoduo.app_default_home.d.a.a().g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void h() {
        com.xunmeng.pinduoduo.app_default_home.d.a.a().d("home_api_render_timeout", "1");
        com.xunmeng.pinduoduo.app_default_home.d.a.a().g();
    }

    public static e a() {
        return a.f7192a;
    }
}
