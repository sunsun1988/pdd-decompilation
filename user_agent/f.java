package com.xunmeng.pinduoduo.user_agent;

import android.app.PddActivityThread;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.commonutil.VersionUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class f extends a {
    private static String l;
    private volatile FutureTask<String> m;
    private volatile String n;
    private boolean o = true;
    private boolean p = TextUtils.equals(PddActivityThread.currentProcessName(), l.F(NewBaseApplication.getContext()));

    private FutureTask<String> q() {
        if (this.m == null) {
            synchronized (f.class) {
                if (this.m == null) {
                    this.m = new FutureTask<>(r());
                    ThreadPool.getInstance().computeTask(ThreadBiz.Network, "UserAgentFutureAboveP#getFuture", this.m);
                }
            }
        }
        return this.m;
    }

    private Callable<String> r() {
        return new Callable<String>() { // from class: com.xunmeng.pinduoduo.user_agent.f.1
            @Override // java.util.concurrent.Callable
            /* renamed from: b */
            public String call() {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                String k = f.this.k();
                PLog.logI("UserAgentFutureAboveP", "getUserAgent " + k + " cost " + (SystemClock.elapsedRealtime() - elapsedRealtime), "0");
                return k;
            }
        };
    }

    private String s(String str, String str2) {
        String str3;
        if (com.aimi.android.common.build.a.q) {
            str3 = " app_type/lite";
        } else {
            str3 = com.pushsdk.a.d;
        }
        if (TextUtils.isEmpty(str)) {
            return " phh_android_version/" + str2 + " phh_android_channel/" + com.xunmeng.pinduoduo.basekit.a.b.b().c() + str3;
        }
        return " phh_android_version/" + str2 + " phh_android_build/" + str + " phh_android_channel/" + com.xunmeng.pinduoduo.basekit.a.b.b().c() + str3;
    }

    private String u(Context context, boolean z) {
        if (!TextUtils.isEmpty(l)) {
            return l;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            if (z) {
                try {
                    l = f(context);
                } catch (Throwable th) {
                    Logger.w("UserAgentFutureAboveP", th);
                }
            } else {
                l = b();
            }
        }
        if (TextUtils.isEmpty(l)) {
            l = System.getProperty("http.agent");
        }
        if (TextUtils.isEmpty(l)) {
            l = "Mozilla/5.0 (Linux; Android " + Build.VERSION.RELEASE + "; " + Build.MODEL + " Build/" + Build.ID + ")";
        }
        StringBuilder sb = new StringBuilder();
        int m = l.m(l);
        for (int i = 0; i < m; i++) {
            char charAt = l.charAt(i);
            if (charAt > 31 && charAt < 127) {
                sb.append(charAt);
            } else {
                sb.append(h.h("\\u%04x", Integer.valueOf(charAt)));
            }
        }
        String sb2 = sb.toString();
        l = sb2;
        if (z) {
            c(sb2);
        }
        return l;
    }

    public String k() {
        String str;
        if (com.aimi.android.common.build.a.p) {
            str = com.aimi.android.common.build.a.o + "_pdd_patch";
        } else {
            str = com.aimi.android.common.build.a.o;
        }
        String versionName = VersionUtils.getVersionName(NewBaseApplication.getContext());
        String o = com.aimi.android.common.e.b.a().o();
        String c = com.xunmeng.pinduoduo.basekit.a.b.b().c();
        if (this.o && !this.p) {
            this.o = false;
        }
        if (!this.o && o.contains(str) && o.contains(versionName) && o.contains(c) && !h()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075v6", "0");
            return o;
        }
        this.o = false;
        String s = s(str, versionName);
        if (TextUtils.isEmpty(this.n)) {
            this.n = u(NewBaseApplication.getContext(), this.p);
        }
        String str2 = "android " + this.n + " " + s + t();
        com.aimi.android.common.e.b.a().p(str2);
        Logger.logI("UserAgentFutureAboveP", "final ua " + str2, "0");
        Log.i("UserAgentFutureAboveP", "final ua " + str2);
        return str2;
    }

    private String t() {
        if (AbTest.instance().isFlowControl("ua_patch_version_4780", true)) {
            return " pversion/" + com.aimi.android.common.build.a.P;
        }
        return com.pushsdk.a.d;
    }

    @Override // com.xunmeng.pinduoduo.user_agent.b
    public String j() {
        boolean z;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            z = true;
        } else {
            z = false;
        }
        if (this.n == null && z) {
            this.n = u(NewBaseApplication.getContext(), this.p);
        }
        try {
            return q().get(8L, TimeUnit.SECONDS);
        } catch (Exception e) {
            PLog.e("UserAgentFutureAboveP", e);
            return k();
        }
    }
}
