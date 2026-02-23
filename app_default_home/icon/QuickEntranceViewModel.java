package com.xunmeng.pinduoduo.app_default_home.icon;

import android.app.Application;
import android.arch.lifecycle.AndroidViewModel;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class QuickEntranceViewModel extends AndroidViewModel {
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void h() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000723z", "0");
        com.xunmeng.pinduoduo.app_default_home.d.a.a().b("home_first_message");
    }

    private void o() {
        HandlerBuilder.getMainHandler(ThreadBiz.Home).postAtFrontOfQueue("QuickEntranceViewModel#onQuickEntranceRenderEnd", b.f7229a);
    }

    public void a() {
        if (this.j) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000722B", "0");
        this.j = true;
        com.xunmeng.pinduoduo.app_default_home.d.a.a().b("home_10icon_on_layout_change");
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007230", "0");
        com.xunmeng.pinduoduo.q.b.a().j("home_activity_visible_new");
        com.xunmeng.pinduoduo.q.b.a().o("commonKey23", "1");
        ThreadPool.getInstance().uiTask(ThreadBiz.Home, "QuickEntranceViewHolder#onLayoutChange", c.f7230a);
    }

    public void b(com.xunmeng.pinduoduo.app_default_home.h hVar, boolean z, boolean z2, com.xunmeng.pinduoduo.glide.monitor.c cVar) {
        String str;
        String str2;
        String str3;
        if (this.k) {
            return;
        }
        this.k = true;
        StringBuilder sb = new StringBuilder();
        sb.append("mark on image ready, isReady = ");
        sb.append(z);
        sb.append(", isFromMemoryCache = ");
        sb.append(z2);
        sb.append(", ResourceType: ");
        if (cVar != null) {
            str = cVar.c();
        } else {
            str = com.pushsdk.a.d;
        }
        sb.append(str);
        String str4 = "0";
        PLog.logI("PddHome.QuickEntranceViewModel", sb.toString(), "0");
        com.xunmeng.pinduoduo.app_default_home.d.a a2 = com.xunmeng.pinduoduo.app_default_home.d.a.a();
        if (!z2) {
            str2 = "0";
        } else {
            str2 = "1";
        }
        a2.d("home_10icon_preload", str2);
        if (cVar != null) {
            com.xunmeng.pinduoduo.app_default_home.d.a a3 = com.xunmeng.pinduoduo.app_default_home.d.a.a();
            if (!TextUtils.equals(cVar.c(), "internet")) {
                str3 = "0";
            } else {
                str3 = "1";
            }
            a3.d("home_10icon_resource", str3);
        }
        if (!z) {
            com.xunmeng.pinduoduo.app_default_home.d.a.a().d("home_10icon_exception", "1");
        }
        if (hVar instanceof PDDFragment) {
            boolean hasBecomeVisible = ((PDDFragment) hVar).hasBecomeVisible();
            PLog.logI("PddHome.QuickEntranceViewModel", "isVisible =" + hasBecomeVisible, "0");
            com.xunmeng.pinduoduo.app_default_home.d.a a4 = com.xunmeng.pinduoduo.app_default_home.d.a.a();
            if (hasBecomeVisible) {
                str4 = "1";
            }
            a4.d("is_default_home_visible", str4);
        }
        o();
        if (this.n) {
            c(hVar, z);
        }
    }

    public void c(com.xunmeng.pinduoduo.app_default_home.h hVar, boolean z) {
        if (this.l) {
            return;
        }
        this.l = true;
        PLog.logI(com.pushsdk.a.d, "\u0005\u000723a", "0");
        com.xunmeng.pinduoduo.app_default_home.d.a.a().b("head_first_request_10icon_ready");
        if (!z) {
            com.xunmeng.pinduoduo.app_default_home.d.a.a().d("head_first_request_10icon_exception", "1");
        }
        hVar.X();
    }

    public void d() {
        if (this.m) {
            return;
        }
        this.m = true;
        PLog.logI(com.pushsdk.a.d, "\u0005\u000723y", "0");
        com.xunmeng.pinduoduo.app_default_home.d.a.a().b("home_10icon_on_draw");
    }

    public QuickEntranceViewModel(Application application) {
        super(application);
        this.j = false;
        this.k = false;
        this.l = false;
        this.m = false;
        this.n = false;
    }

    public void e(boolean z) {
        this.n = z;
    }

    public boolean f() {
        return this.k;
    }

    public boolean g() {
        return this.l;
    }
}
