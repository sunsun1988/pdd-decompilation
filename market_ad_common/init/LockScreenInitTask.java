package com.xunmeng.pinduoduo.market_ad_common.init;

import android.content.Context;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.market_ad_common.util.e;
import com.xunmeng.pinduoduo.shortcut.utils.DynamicShortcutUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class LockScreenInitTask implements com.xunmeng.pinduoduo.appinit.annotations.a {

    /* renamed from: a  reason: collision with root package name */
    static boolean f18050a;
    static com.xunmeng.pinduoduo.market_ad_common.a b = new com.xunmeng.pinduoduo.market_ad_common.a();

    static void c(Context context) {
        if (f18050a) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Wp", "0");
            return;
        }
        f18050a = true;
        Logger.logI("MRS.initTask", "init ", "0");
        b.a(context);
    }

    @Override // com.xunmeng.pinduoduo.appinit.annotations.a
    public void run(final Context context) {
        e.d(new Runnable(context) { // from class: com.xunmeng.pinduoduo.market_ad_common.init.a

            /* renamed from: a  reason: collision with root package name */
            private final Context f18052a;

            @Override // java.lang.Runnable
            public void run() {
                LockScreenInitTask.d(this.f18052a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18052a = context;
            }
        });
        ThreadPool.getInstance().delayTask(ThreadBiz.CS, "MAC#initSc", new Runnable() { // from class: com.xunmeng.pinduoduo.market_ad_common.init.LockScreenInitTask.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    DynamicShortcutUtils.a(context);
                } catch (Throwable th) {
                    try {
                        Logger.e("MRS.initTask", "setDynamicShortcuts error", th);
                        com.xunmeng.pinduoduo.apm.crash.core.a.l().x(th);
                    } catch (Throwable unused) {
                    }
                }
            }
        }, 3000L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(Context context) {
        try {
            c(context);
        } catch (Throwable th) {
            try {
                Logger.e("MRS.initTask", "init error", th);
                com.xunmeng.pinduoduo.apm.crash.core.a.l().x(th);
            } catch (Throwable unused) {
            }
        }
    }
}
