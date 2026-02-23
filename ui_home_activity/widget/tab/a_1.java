package com.xunmeng.pinduoduo.ui_home_activity.widget.tab;

import com.pushsdk.a;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.home.base.entity.HomeBottomTab;
import com.xunmeng.pinduoduo.home.base.util.g;
import com.xunmeng.pinduoduo.net_interface.hera.b;
import com.xunmeng.pinduoduo.ui.activity.HomeActivity;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a_1 {
    private boolean b;
    private boolean c;
    private boolean d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.c = true;
        PLog.logI(a.d, "\u0005\u00075tg", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(final WeakReference<HomeActivity> weakReference, final b_1 b_1Var) {
        if (this.d) {
            return;
        }
        g.e(new Runnable(this, b_1Var, weakReference) { // from class: com.xunmeng.pinduoduo.ui_home_activity.widget.tab.a_1$$Lambda$0
            private final a_1 arg$1;
            private final b_1 arg$2;
            private final WeakReference arg$3;

            @Override // java.lang.Runnable
            public void run() {
                this.arg$1.lambda$checkTabValidToRefresh$0$a_1(this.arg$2, this.arg$3);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = this;
                this.arg$2 = b_1Var;
                this.arg$3 = weakReference;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$checkTabValidToRefresh$0$a_1(b_1 b_1Var, WeakReference weakReference) {
        if (b_1Var == null) {
            PLog.logW(a.d, "\u0005\u00075tA", "0");
        } else if (!this.b) {
            this.b = true;
            PLog.logI(a.d, "\u0005\u00075tB", "0");
        } else if (!this.c) {
            PLog.logI(a.d, "\u0005\u00075tC", "0");
        } else {
            List<HomeBottomTab> list = b_1Var.getLocalTabs().bottom_tabs;
            if (list == null) {
                PLog.logW(a.d, "\u0005\u00075tD", "0");
                return;
            }
            long j = b.a().f().f18302a;
            PLog.logI("PddHome.HomeTabExpiredHandler", "checkTabValidToRefreshWhenResume current time: " + j, "0");
            Iterator V = l.V(list);
            boolean z = false;
            while (V.hasNext()) {
                HomeBottomTab homeBottomTab = (HomeBottomTab) V.next();
                if (homeBottomTab.end_time > 0) {
                    if (j > homeBottomTab.end_time) {
                        PLog.logI(a.d, "\u0005\u00075tE\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", homeBottomTab.title, Long.valueOf(j), Long.valueOf(homeBottomTab.end_time));
                        z = true;
                    } else {
                        PLog.logI(a.d, "\u0005\u00075tF\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", homeBottomTab.title, Long.valueOf(j), Long.valueOf(homeBottomTab.end_time));
                    }
                }
            }
            if (!z) {
                PLog.logI(a.d, "\u0005\u00075tG", "0");
            } else if (weakReference == null) {
                PLog.logW(a.d, "\u0005\u00075tH", "0");
            } else {
                HomeActivity homeActivity = (HomeActivity) weakReference.get();
                if (homeActivity == null) {
                    PLog.logW(a.d, "\u0005\u00075tI", "0");
                } else if (com.xunmeng.pinduoduo.home.base.util.a.e()) {
                    this.d = true;
                    b_1Var.b();
                    PLog.logI(a.d, "\u0005\u00075tJ", "0");
                } else {
                    PLog.logI(a.d, "\u0005\u00075tK", "0");
                    b_1Var.a(homeActivity.requestTag(), 21);
                }
            }
        }
    }
}
