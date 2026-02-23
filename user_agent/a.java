package com.xunmeng.pinduoduo.user_agent;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class a implements b {

    /* renamed from: a  reason: collision with root package name */
    protected static com.xunmeng.pinduoduo.mmkv.a f25157a;
    private static boolean k;

    /* JADX INFO: Access modifiers changed from: protected */
    public synchronized boolean h() {
        if (AbTest.instance().isFlowControl("ab_ignore_device_change_for_ua_5920", false)) {
            return false;
        }
        String o = o();
        String n = n();
        if (!TextUtils.isEmpty(o) && TextUtils.equals(o, n)) {
            Logger.logV("Pdd.UserAgentFuture", "cachedDeviceFingerprint:" + o + ",  currentDeviceFingerprint:" + n, "0");
            return false;
        }
        p(n);
        Logger.logI("Pdd.UserAgentFuture", "update currentDeviceFingerprint:" + n, "0");
        return true;
    }

    public static void i() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075uE", "0");
        if (!k && Build.VERSION.SDK_INT >= 17) {
            k = true;
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Network).postDelayed("BaseUserAgentFuture#getDefaultUserAgentFromWebSettings", new Runnable() { // from class: com.xunmeng.pinduoduo.user_agent.a.1
                @Override // java.lang.Runnable
                public void run() {
                    ThreadPool.getInstance().computeTask(ThreadBiz.Network, "BaseUserAgentFuture#getDefaultUserAgentFromWebSettings", new Runnable() { // from class: com.xunmeng.pinduoduo.user_agent.a.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (Build.VERSION.SDK_INT >= 17) {
                                try {
                                    long currentTimeMillis = System.currentTimeMillis();
                                    String systemUserAgent = com.xunmeng.pinduoduo.bc.b.a().b().getSystemUserAgent();
                                    PLog.logI("Pdd.UserAgentFuture", "getDefaultUserAgentFromWebSettings, save userAgent = " + systemUserAgent + ", cost = " + (System.currentTimeMillis() - currentTimeMillis), "0");
                                    a.c(systemUserAgent);
                                } catch (Throwable th) {
                                    PLog.logE(com.pushsdk.a.d, "\u0005\u00075uN\u0005\u0007%s", "0", l.r(th));
                                }
                            }
                        }
                    });
                }
            }, 2000L);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075uF", "0");
    }

    private static synchronized com.xunmeng.pinduoduo.mmkv.a l() {
        com.xunmeng.pinduoduo.mmkv.a aVar;
        synchronized (a.class) {
            if (f25157a == null) {
                f25157a = com.xunmeng.pinduoduo.ag.a.d("UserAgentFutureAboveP", true, "Network");
            }
            aVar = f25157a;
        }
        return aVar;
    }

    private String n() {
        return Build.VERSION.RELEASE + "_" + Build.MODEL + "_" + Build.ID;
    }

    protected boolean g() {
        if (Build.VERSION.SDK_INT < 17) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ua", "0");
            return true;
        }
        String d = d();
        String b = b();
        String m = m();
        if (!TextUtils.isEmpty(d) && !TextUtils.isEmpty(b) && TextUtils.equals(d, m)) {
            PLog.logI("Pdd.UserAgentFuture", "needCreateNewUa 2, cacheDeviceInfo = " + d + ", currentDeviceInfo = " + m, "0");
            return false;
        }
        PLog.logI("Pdd.UserAgentFuture", "needCreateNewUa 1, cacheDeviceInfo = " + d + ", currentDeviceInfo = " + m, "0");
        k = true;
        e(m);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static String b() {
        return l().b("originUA");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void c(String str) {
        l().putString("originUA", str);
    }

    private String m() {
        String p = com.xunmeng.pinduoduo.sensitive_api.j.c.p(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.user_agent.BaseUserAgentFuture");
        if (TextUtils.isEmpty(p)) {
            return null;
        }
        return p + "_" + Build.VERSION.RELEASE + "_" + Build.MODEL + "_" + Build.ID;
    }

    private String o() {
        return l().b("cache_ua_device_fingerprint");
    }

    private void p(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        l().putString("cache_ua_device_fingerprint", str);
    }

    protected String d() {
        return l().b("cache_device_info");
    }

    protected void e(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        l().putString("cache_device_info", str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String f(Context context) {
        if (g()) {
            String systemUserAgent = com.xunmeng.pinduoduo.bc.b.a().b().getSystemUserAgent();
            c(systemUserAgent);
            PLog.logI("Pdd.UserAgentFuture", "getOriginUserAgent 1，useWebviewUaCache and needCreateNewUa, userAgent = " + systemUserAgent, "0");
            return systemUserAgent;
        }
        String b = b();
        PLog.logI("Pdd.UserAgentFuture", "getOriginUserAgent 2，useWebviewUaCache and getCacheOriginUA, userAgent = " + b, "0");
        return b;
    }
}
