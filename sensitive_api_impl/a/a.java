package com.xunmeng.pinduoduo.sensitive_api_impl.a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.telephony.ServiceState;
import android.telephony.TelephonyManager;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static boolean l;

    /* renamed from: a  reason: collision with root package name */
    C0841a<Integer> f20571a;
    C0841a<String> b;
    C0841a<String> c;
    C0841a<ServiceState> d;
    C0841a<Integer> e;
    private Boolean m;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.sensitive_api_impl.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    static class C0841a<T> {

        /* renamed from: a  reason: collision with root package name */
        public T f20572a = null;
        private boolean d = true;

        public synchronized boolean b() {
            return this.d;
        }

        public synchronized void c(boolean z) {
            this.d = z;
        }

        public String toString() {
            return "RefreshData{data=" + this.f20572a + '}';
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    static class b {

        /* renamed from: a  reason: collision with root package name */
        public static a f20573a = new a();
    }

    private void n() {
        if (l) {
            return;
        }
        l = true;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074NC", "0");
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        try {
            NewBaseApplication.c().registerReceiver(new BroadcastReceiver() { // from class: com.xunmeng.pinduoduo.sensitive_api_impl.a.a_10$1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    String action = intent.getAction();
                    Logger.logI("SAPDDCache", "receive network broadcast,action=" + action, "0");
                    if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                        a.this.f20571a.c(true);
                        a.this.b.c(true);
                        a.this.c.c(true);
                        a.this.d.c(true);
                        a.this.e.c(true);
                    }
                }
            }, intentFilter);
        } catch (Throwable th) {
            Logger.e("SAPDDCache", th);
            l = false;
        }
    }

    private int o(TelephonyManager telephonyManager, String str) {
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                if (p() || q()) {
                    com.xunmeng.pinduoduo.sensitive_api_impl.b.b("4", "getDataNetworkType", str);
                }
                return telephonyManager.getDataNetworkType();
            } catch (Exception e) {
                Logger.e("SAPDDCache", e);
                return 0;
            }
        }
        return 0;
    }

    private boolean q() {
        boolean z;
        if (this.m == null) {
            if (RomOsUtil.a() && Build.VERSION.SDK_INT >= 28) {
                z = true;
            } else {
                z = false;
            }
            this.m = Boolean.valueOf(z);
        }
        return this.m.booleanValue();
    }

    private ServiceState r(TelephonyManager telephonyManager, String str) {
        if (Build.VERSION.SDK_INT < 26 || com.xunmeng.pinduoduo.sensitive_api_impl.c.H()) {
            return null;
        }
        try {
            if (p() || q()) {
                com.xunmeng.pinduoduo.sensitive_api_impl.b.b("4", "getServiceState", str);
            }
            return telephonyManager.getServiceState();
        } catch (Exception e) {
            Logger.e("SAPDDCache", e);
            return null;
        }
    }

    private int s(TelephonyManager telephonyManager, String str) {
        if (com.aimi.android.common.build.a.v >= 29 && p()) {
            com.xunmeng.pinduoduo.sensitive_api_impl.b.b("4", "getNetworkType", str);
        }
        try {
            int networkType = telephonyManager.getNetworkType();
            Logger.logI("SAPDDCache", "getNetworkTypeReal:" + networkType, "0");
            return networkType;
        } catch (Throwable unused) {
            return 0;
        }
    }

    private String t(TelephonyManager telephonyManager, String str) {
        String networkOperator;
        if (com.aimi.android.common.build.a.v >= 29 && p()) {
            com.xunmeng.pinduoduo.sensitive_api_impl.b.b("4", "getNetworkOperator", str);
        }
        if (telephonyManager != null) {
            try {
                networkOperator = telephonyManager.getNetworkOperator();
            } catch (Exception unused) {
                return null;
            }
        } else {
            networkOperator = null;
        }
        Logger.logI("SAPDDCache", "getNetworkOperatorReal:" + networkOperator, "0");
        return networkOperator;
    }

    private String u(TelephonyManager telephonyManager, String str) {
        String networkOperatorName;
        if (com.aimi.android.common.build.a.v >= 29 && p()) {
            com.xunmeng.pinduoduo.sensitive_api_impl.b.b("4", "getNetworkOperatorName", str);
        }
        if (telephonyManager != null) {
            try {
                networkOperatorName = telephonyManager.getNetworkOperatorName();
            } catch (Exception unused) {
                return null;
            }
        } else {
            networkOperatorName = null;
        }
        Logger.logI("SAPDDCache", "getNetworkOperatorNameReal:" + networkOperatorName, "0");
        return networkOperatorName;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [T, java.lang.Integer] */
    public int g(TelephonyManager telephonyManager, String str) {
        if (this.f20571a.b() || this.f20571a.f20572a == null) {
            this.f20571a.f20572a = Integer.valueOf(s(telephonyManager, str));
            this.f20571a.c(false);
        }
        if (com.xunmeng.pinduoduo.bridge.a.e()) {
            Logger.logI("SAPDDCache", "getNetworkType Cache:" + this.f20571a.toString(), "0");
        }
        if (this.f20571a.f20572a == null) {
            return 0;
        }
        return this.f20571a.f20572a.intValue();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.String] */
    public String i(TelephonyManager telephonyManager, String str) {
        if (this.c.b() || this.c.f20572a == null) {
            this.c.f20572a = u(telephonyManager, str);
            this.c.c(false);
        }
        if (com.xunmeng.pinduoduo.bridge.a.e()) {
            Logger.logI("SAPDDCache", "getNetworkOperatorName Cache:" + this.c.toString(), "0");
        }
        if (this.c.f20572a == null) {
            return com.pushsdk.a.d;
        }
        return this.c.f20572a;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [android.telephony.ServiceState, T] */
    public ServiceState j(TelephonyManager telephonyManager, String str) {
        if (this.d.b() || this.d.f20572a == null) {
            this.d.f20572a = r(telephonyManager, str);
            this.d.c(false);
        }
        if (com.xunmeng.pinduoduo.bridge.a.e()) {
            Logger.logI("SAPDDCache", "getServiceState Cache:" + this.d.toString(), "0");
        }
        return this.d.f20572a;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.Integer] */
    public int k(TelephonyManager telephonyManager, String str) {
        if (this.e.b() || this.e.f20572a == null) {
            this.e.f20572a = Integer.valueOf(o(telephonyManager, str));
            this.e.c(false);
        }
        if (com.xunmeng.pinduoduo.bridge.a.e()) {
            Logger.logI("SAPDDCache", "getDataNetworkType Cache:" + this.e.toString(), "0");
        }
        return this.e.f20572a.intValue();
    }

    private a() {
        this.f20571a = new C0841a<>();
        this.b = new C0841a<>();
        this.c = new C0841a<>();
        this.d = new C0841a<>();
        this.e = new C0841a<>();
        this.m = null;
        n();
    }

    private boolean p() {
        return com.xunmeng.pinduoduo.sensitive_api_impl.h.b.b();
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.String] */
    public String h(TelephonyManager telephonyManager, String str) {
        if (!com.xunmeng.pinduoduo.sa.b.a.a() && com.xunmeng.pinduoduo.sa.b.a.b()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Np", "0");
            return com.pushsdk.a.d;
        }
        if (this.b.b() || this.b.f20572a == null) {
            this.b.f20572a = t(telephonyManager, str);
            this.b.c(false);
        }
        if (com.xunmeng.pinduoduo.bridge.a.e()) {
            Logger.logI("SAPDDCache", "getNetworkOperator Cache:" + this.b.toString(), "0");
        }
        if (this.b.f20572a == null) {
            return com.pushsdk.a.d;
        }
        return this.b.f20572a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a f() {
        return b.f20573a;
    }
}
