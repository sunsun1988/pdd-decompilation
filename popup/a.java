package com.xunmeng.pinduoduo.popup;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static final AtomicBoolean g = new AtomicBoolean(false);

    public static void a(Context context) {
        if (com.xunmeng.pinduoduo.e.e.a("ab_uni_popup_async_init_5750", false, false)) {
            c(context);
        } else {
            b(context);
        }
    }

    public static void b(Context context) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074pf", "0");
        if (g.getAndSet(true)) {
            return;
        }
        j.a();
        com.xunmeng.pinduoduo.popup.q.b.b().e();
        com.xunmeng.pinduoduo.aa.a.a().f(new com.xunmeng.pinduoduo.aa.b() { // from class: com.xunmeng.pinduoduo.popup.a.1
            @Override // com.xunmeng.pinduoduo.aa.b
            public void g() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074p7", "0");
                com.xunmeng.pinduoduo.popup.x.b.a();
            }

            @Override // com.xunmeng.pinduoduo.aa.b
            public void m_() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074p8", "0");
                if (com.xunmeng.pinduoduo.popup.base.a.b()) {
                    ToastUtil.showCustomToast("统一弹窗接口Mock已开启！");
                }
            }
        });
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Popup, "PopupInitiator#launch", b.f19378a, 5000L);
    }

    public static void c(final Context context) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074pB", "0");
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ThreadPool.getInstance().computeTask(ThreadBiz.Popup, "Popup#asyncThreadModeInit", new Runnable(context) { // from class: com.xunmeng.pinduoduo.popup.c

            /* renamed from: a  reason: collision with root package name */
            private final Context f19382a;

            @Override // java.lang.Runnable
            public void run() {
                a.d(this.f19382a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19382a = context;
            }
        });
        com.xunmeng.pinduoduo.q.b.a().m("app_task_common_cost_4", SystemClock.elapsedRealtime() - elapsedRealtime);
        com.xunmeng.pinduoduo.aa.a.a().f(new com.xunmeng.pinduoduo.aa.b() { // from class: com.xunmeng.pinduoduo.popup.a.2
            @Override // com.xunmeng.pinduoduo.aa.b
            public void g() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074p7", "0");
                a.d(context);
            }

            @Override // com.xunmeng.pinduoduo.aa.b
            public void m_() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074pH", "0");
                if (com.xunmeng.pinduoduo.popup.base.a.b()) {
                    ToastUtil.showCustomToast("统一弹窗接口Mock已开启！");
                }
            }
        });
    }

    public static synchronized void d(Context context) {
        String str;
        synchronized (a.class) {
            if (g.getAndSet(true)) {
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074pS\u0005\u0007%s", "0", Thread.currentThread().getName());
            j.a();
            com.xunmeng.pinduoduo.popup.q.b.b().e();
            com.xunmeng.pinduoduo.popup.x.b.a();
            com.xunmeng.pinduoduo.q.b a2 = com.xunmeng.pinduoduo.q.b.a();
            if (Looper.myLooper() != Looper.getMainLooper()) {
                str = "1";
            } else {
                str = "0";
            }
            a2.o("commonKey7", str);
        }
    }

    public static void e(Context context) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074pT", "0");
        if (!g.get() && com.xunmeng.pinduoduo.apollo.a.l().s("ab_uni_popup_idle_init_5600", false)) {
            a(context);
            com.xunmeng.pinduoduo.popup.x.b.a();
        }
        com.xunmeng.pinduoduo.popup.x.b.b();
    }
}
