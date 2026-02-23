package com.xunmeng.pinduoduo.timeline.g.a;

import android.support.v4.app.Fragment;
import android.view.View;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.g.a.c;
import com.xunmeng.pinduoduo.timeline.service.di;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f23236a;
    private boolean d = true;

    public void b(View view, long j, Fragment fragment) {
        if (fragment == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075bZ", "0");
        } else if (AbTest.isTrue("ab_timeline_remove_open_tip_6630", true)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075c0", "0");
        } else if (!this.d) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ct", "0");
        } else {
            PLog.logI("TIMELINE_NEW_CHECKER.FirstGuidePopupHelper", "checkShowGuidePopup openTimeline is " + f23236a, "0");
            if (!di.d() && f23236a) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075cw", "0");
                this.d = false;
                ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PXQ, "TIMELINE_NEW_CHECKER.FirstGuidePopupHelper#showGuidePopup", new f(view, fragment, new c.a(this) { // from class: com.xunmeng.pinduoduo.timeline.g.a.b
                    private final a b;

                    @Override // com.xunmeng.pinduoduo.timeline.g.a.c.a
                    public void a(boolean z) {
                        this.b.c(z);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                }), j);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(boolean z) {
        boolean z2 = !z;
        this.d = z2;
        f23236a = z2;
    }
}
