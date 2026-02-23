package com.xunmeng.pinduoduo.util;

import android.app.Activity;
import android.app.PddActivityThread;
import android.content.Context;
import android.text.TextUtils;
import cc.suitalk.ipcinvoker.IPCTask;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.h;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class h {

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface a {
        void a(boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class b implements cc.suitalk.ipcinvoker.b<Boolean, Boolean> {
        @Override // cc.suitalk.ipcinvoker.b
        /* renamed from: b */
        public void a(Boolean bool, cc.suitalk.ipcinvoker.c<Boolean> cVar) {
            if (cVar != null) {
                boolean c = h.c(cc.suitalk.ipcinvoker.e.c());
                Logger.logI("AppOnForegroundUtils", cc.suitalk.ipcinvoker.e.g() + " isForeground:" + c, "0");
                cVar.i(Boolean.valueOf(c));
            }
        }

        private b() {
        }
    }

    public static void b(a aVar) {
        a(aVar, true);
    }

    public static void a(final a aVar, boolean z) {
        if (!com.aimi.android.common.util.n.d(PddActivityThread.getApplication(), com.aimi.android.common.build.a.b)) {
            if (z) {
                if (ThreadPool.isMainThread()) {
                    aVar.a(false);
                    return;
                } else {
                    ThreadPool.getInstance().uiTask(ThreadBiz.PddUI, "AppOnForegroundUtils#getAppOnForegroundStatus", new Runnable(aVar) { // from class: com.xunmeng.pinduoduo.util.i

                        /* renamed from: a  reason: collision with root package name */
                        private final h.a f25195a;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f25195a.a(false);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f25195a = aVar;
                        }
                    });
                    return;
                }
            } else if (!ThreadPool.isMainThread()) {
                aVar.a(false);
                return;
            } else {
                ThreadPool.getInstance().computeTask(ThreadBiz.PddUI, "AppOnForegroundUtils#getAppOnForegroundStatus", new Runnable(aVar) { // from class: com.xunmeng.pinduoduo.util.j

                    /* renamed from: a  reason: collision with root package name */
                    private final h.a f25204a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f25204a.a(false);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25204a = aVar;
                    }
                });
                return;
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075vr", "0");
        IPCTask.h(com.aimi.android.common.build.a.b).k(b.class).d(false).e(Boolean.FALSE).c(z, new cc.suitalk.ipcinvoker.c<Boolean>() { // from class: com.xunmeng.pinduoduo.util.h.1
            @Override // cc.suitalk.ipcinvoker.c
            /* renamed from: b */
            public void i(Boolean bool) {
                if (a.this != null) {
                    if (bool == null) {
                        bool = Boolean.FALSE;
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075vV\u0005\u0007%b", "0", bool);
                    a.this.a(com.xunmeng.pinduoduo.aop_defensor.p.g(bool));
                }
            }
        }).f();
    }

    public static boolean c(Context context) {
        Activity g;
        boolean z = !com.aimi.android.common.g.c.f().g();
        if (!z && (g = com.xunmeng.pinduoduo.util.a.f().g()) != null && TextUtils.equals("MainFrameActivity", g.getClass().getSimpleName())) {
            Logger.logI("AppOnForegroundUtils", "hot start time" + com.xunmeng.pinduoduo.util.a.f().g(), "0");
            return AppUtils.a(context);
        }
        return z;
    }
}
