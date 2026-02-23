package com.xunmeng.pinduoduo.xlog_wrapper;

import android.content.Context;
import com.tencent.mars.xlog.PLog;
import com.tencent.mars.xlog.Xlog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class XlogABConfigInitTask implements com.xunmeng.pinduoduo.appinit.annotations.a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f26260a;
    private final XlogMainThreadCacheManager e = new XlogMainThreadCacheManager();

    private void f() {
        if (com.android.efix.d.c(new Object[0], this, f26260a, false, 18992).f1422a) {
            return;
        }
        String b = com.xunmeng.pinduoduo.e.i.b("exp_xlog_main_thread_cache_log_report_config_69400", com.pushsdk.a.d);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076dR\u0005\u0007%s", "0", b);
        if (b != null) {
            try {
                if (!b.isEmpty()) {
                    Xlog.appenderMainThreadCacheLogReportConfig(Integer.parseInt(b));
                }
            } catch (Exception e) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076ex\u0005\u0007%s", "0", l.s(e));
            }
        }
        AbTest.registerKeyChangeListener("exp_xlog_main_thread_cache_log_report_config_69400", false, f.f26270a);
    }

    public void b(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f26260a, false, 18990).f1422a) {
            return;
        }
        try {
            File abFile = Xlog.getAbFile();
            if (z) {
                if (!abFile.exists()) {
                    StorageApi.a(abFile, "com.xunmeng.pinduoduo.xlog_wrapper.XlogABConfigInitTask");
                }
            } else if (abFile.exists()) {
                StorageApi.h(abFile, "com.xunmeng.pinduoduo.xlog_wrapper.XlogABConfigInitTask");
            }
        } catch (Throwable th) {
            PLog.i("XlogABConfigInitTask", "setEnableMainThreadTimeout error:%s", th);
        }
        Xlog.setEnableMainThreadTimeout(z);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076dQ\u0005\u0007%b", "0", Boolean.valueOf(z));
    }

    @Override // com.xunmeng.pinduoduo.appinit.annotations.a
    public void run(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, f26260a, false, 18987).f1422a) {
            return;
        }
        b(com.xunmeng.pinduoduo.e.e.c("ab_xlog_enable_main_thread_timeout_6410", false));
        AbTest.instance().staticRegisterABChangeListener("ab_xlog_enable_main_thread_timeout_6410", false, new com.xunmeng.core.ab.api.a() { // from class: com.xunmeng.pinduoduo.xlog_wrapper.XlogABConfigInitTask.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f26261a;

            @Override // com.xunmeng.core.ab.api.a
            public void c() {
                if (com.android.efix.d.c(new Object[0], this, f26261a, false, 18985).f1422a) {
                    return;
                }
                XlogABConfigInitTask.this.b(AbTest.instance().isFlowControl("ab_xlog_enable_main_thread_timeout_6410", false));
            }
        });
        String b = com.xunmeng.pinduoduo.e.i.b("exp_xlog_main_thread_lock_timeout_68200", "2000");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076dM\u0005\u0007%s", "0", b);
        if (b != null) {
            try {
                Xlog.appenderMainThreadLockTimeout(Integer.parseInt(b));
            } catch (Exception e) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076dN\u0005\u0007%s", "0", l.s(e));
            }
        }
        AbTest.registerKeyChangeListener("exp_xlog_main_thread_lock_timeout_68200", false, e.f26269a);
        f();
        XlogMainThreadCacheManager xlogMainThreadCacheManager = this.e;
        if (xlogMainThreadCacheManager != null) {
            xlogMainThreadCacheManager.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c() {
        String b = com.xunmeng.pinduoduo.e.i.b("exp_xlog_main_thread_cache_log_report_config_69400", com.pushsdk.a.d);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076ey\u0005\u0007%s", "0", b);
        if (b != null) {
            try {
                if (!b.isEmpty()) {
                    Xlog.appenderMainThreadCacheLogReportConfig(Integer.parseInt(b));
                }
            } catch (Exception e) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076eA\u0005\u0007%s", "0", l.s(e));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d() {
        String b = com.xunmeng.pinduoduo.e.i.b("exp_xlog_main_thread_lock_timeout_68200", "2000");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076eB\u0005\u0007%s", "0", b);
        if (b != null) {
            try {
                Xlog.appenderMainThreadLockTimeout(Integer.parseInt(b));
            } catch (Exception e) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076f9\u0005\u0007%s", "0", l.s(e));
            }
        }
    }
}
