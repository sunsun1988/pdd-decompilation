package com.xunmeng.pinduoduo.arch.quickcall;

import android.os.SystemClock;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class PreConnectionQuickCallManager {
    private static volatile PreConnectionQuickCallManager n;
    private static d p;

    /* renamed from: a  reason: collision with root package name */
    public ConcurrentHashMap<String, PreConnectQuickCall> f8339a = new ConcurrentHashMap<>();
    public PreConnectionConfig b = new PreConnectionConfig();
    private boolean o = false;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static final class PreConnectionConfig {
        @SerializedName("initDelay")
        int initDelay = 0;
        @SerializedName("keepAliveDuration")
        int keepAliveDuration = 50000;

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer("PreConnectionConfig{");
            stringBuffer.append("initDelay=");
            stringBuffer.append(this.initDelay);
            stringBuffer.append(", keepAliveDuration=");
            stringBuffer.append(this.keepAliveDuration);
            stringBuffer.append('}');
            return stringBuffer.toString();
        }
    }

    public boolean f(PreConnectQuickCall preConnectQuickCall) {
        boolean z;
        synchronized (this) {
            z = !this.f8339a.containsKey(preConnectQuickCall.m());
        }
        if (z) {
            this.f8339a.put(preConnectQuickCall.m(), preConnectQuickCall);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072ra\u0005\u0007%s", "0", Boolean.valueOf(z));
        return z;
    }

    public static PreConnectionQuickCallManager h() {
        if (n == null) {
            synchronized (PreConnectionQuickCallManager.class) {
                if (n == null) {
                    n = new PreConnectionQuickCallManager();
                }
            }
        }
        return n;
    }

    public void e(String str, boolean z) {
        try {
            if (!TextUtils.isEmpty(str)) {
                this.b = (PreConnectionConfig) JSONFormatUtils.fromJson(str, PreConnectionConfig.class);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072r7\u0005\u0007%s\u0005\u0007%s", "0", str, Boolean.valueOf(z));
            }
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072r9\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z), th.getMessage());
        }
    }

    public void g(PreConnectQuickCall preConnectQuickCall) {
        this.f8339a.remove(preConnectQuickCall.m());
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072rH\u0005\u0007%s\u0005\u0007%s", "0", preConnectQuickCall.l(), preConnectQuickCall.m());
    }

    public int i() {
        return this.b.initDelay;
    }

    public int j() {
        return this.b.keepAliveDuration;
    }

    public void l() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072rI", "0");
        this.o = true;
        com.xunmeng.pinduoduo.net_interface.hera.c.a().post("PreConnectionQuickCallManager#onForeground", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.PreConnectionQuickCallManager.2
            @Override // java.lang.Runnable
            public void run() {
                int i;
                for (Map.Entry<String, PreConnectQuickCall> entry : PreConnectionQuickCallManager.this.f8339a.entrySet()) {
                    if (entry.getValue() != null) {
                        long elapsedRealtime = SystemClock.elapsedRealtime() - entry.getValue().n();
                        int i2 = PreConnectionQuickCallManager.this.b.keepAliveDuration;
                        if (elapsedRealtime > i2) {
                            i = 0;
                        } else {
                            i = i2 - ((int) elapsedRealtime);
                        }
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072r1\u0005\u0007%d", "0", Integer.valueOf(i));
                        entry.getValue().r(i);
                    }
                }
            }
        });
    }

    public void m() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072rK", "0");
        this.o = false;
        com.xunmeng.pinduoduo.net_interface.hera.c.a().post("PreConnectionQuickCallManager#onBackground", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.PreConnectionQuickCallManager.3
            @Override // java.lang.Runnable
            public void run() {
                for (Map.Entry<String, PreConnectQuickCall> entry : PreConnectionQuickCallManager.this.f8339a.entrySet()) {
                    if (entry.getValue() != null) {
                        entry.getValue().q(2);
                    }
                }
            }
        });
    }

    private PreConnectionQuickCallManager() {
        e(Configuration.getInstance().getConfiguration("Network.preconnection_config_6500", com.pushsdk.a.d), true);
        Configuration.getInstance().registerListener("Network.preconnection_config_6500", new com.xunmeng.core.config.d() { // from class: com.xunmeng.pinduoduo.arch.quickcall.PreConnectionQuickCallManager.1
            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                PreConnectionQuickCallManager.this.e(str3, false);
            }
        });
    }

    public List<String> d(String str) {
        if (!AbTest.instance().isFlowControl("ab_gray_enable_web_multi_active_6460", false)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072r5", "0");
            return null;
        } else if (TextUtils.isEmpty(str)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072r6", "0");
            return null;
        } else {
            d dVar = p;
            if (dVar == null) {
                return null;
            }
            return dVar.b(str);
        }
    }

    public static void c(d dVar) {
        p = dVar;
    }

    public boolean k() {
        return this.o;
    }
}
