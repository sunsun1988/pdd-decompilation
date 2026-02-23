package com.xunmeng.pinduoduo.service_hook;

import android.app.Application;
import android.app.PddActivityThread;
import android.os.Build;
import android.util.Log;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.service_hook.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements com.xunmeng.pinduoduo.device_compat.e.a {

    /* renamed from: a  reason: collision with root package name */
    private boolean f20603a;
    private Map<String, C0844a> c;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.service_hook.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0844a {

        /* renamed from: a  reason: collision with root package name */
        String f20604a;
        String b;
        List<c.a> c = new ArrayList();

        public void d(c.a aVar) {
            this.c.add(aVar);
        }

        public String toString() {
            return "HookData{serviceName='" + this.f20604a + "', aidlClsName='" + this.b + "', interceptors=" + this.c + '}';
        }

        public C0844a(String str, String str2) {
            this.f20604a = str;
            this.b = str2;
        }
    }

    private void e(String str, String str2, c.a aVar) {
        C0844a c0844a = (C0844a) l.h(this.c, str);
        if (c0844a == null) {
            c0844a = new C0844a(str, str2);
        }
        c0844a.d(aVar);
        l.I(this.c, str, c0844a);
    }

    @Override // com.xunmeng.pinduoduo.device_compat.e.a
    public void b() {
        com.aimi.android.common.g.c.h(new com.xunmeng.pinduoduo.service_hook.d.a());
        d();
        f();
        if (Build.VERSION.SDK_INT >= 30) {
            com.xunmeng.pinduoduo.sa.e.b.b();
        }
    }

    public a() {
        boolean z = true;
        this.f20603a = (com.xunmeng.pinduoduo.bridge.a.e() && (Build.VERSION.SDK_INT == 29 || Build.VERSION.SDK_INT == 30) && com.xunmeng.pinduoduo.e.e.a("ab_service_hook_report_5530", false, true)) ? false : false;
        this.c = new HashMap();
    }

    private void d() {
        boolean a2 = e.a();
        if (a2) {
            e("wifi", "android.net.wifi.IWifiManager", new com.xunmeng.pinduoduo.service_hook.g.b(a2));
            e("location", "android.location.ILocationManager", new com.xunmeng.pinduoduo.service_hook.e.a(a2));
            e("telephony.registry", "com.android.internal.telephony.ITelephonyRegistry", new com.xunmeng.pinduoduo.service_hook.f.d(a2));
        }
        boolean b = e.b();
        if (b) {
            e("iphonesubinfo", "com.android.internal.telephony.IPhoneSubInfo", new com.xunmeng.pinduoduo.service_hook.f.a());
        }
        boolean c = e.c();
        Logger.logI(SystemServiceHooker.TAG, "interceptTelephonyServcie " + c, "0");
        if (b || a2 || c || !com.xunmeng.pinduoduo.market_activity_service.a.a()) {
            e("phone", "com.android.internal.telephony.ITelephony", new com.xunmeng.pinduoduo.service_hook.f.b(b, a2, c));
        }
        if (b.a()) {
            e("telephony.registry", "com.android.internal.telephony.ITelephonyRegistry", new com.xunmeng.pinduoduo.service_hook.c.b());
        }
        if (b.b()) {
            e("wifi", "android.net.wifi.IWifiManager", new com.xunmeng.pinduoduo.service_hook.c.c());
        }
        if (this.f20603a) {
            e("wifi", "android.net.wifi.IWifiManager", new com.xunmeng.pinduoduo.service_hook.c.a());
            e("location", "android.location.ILocationManager", new com.xunmeng.pinduoduo.service_hook.c.a());
            e("telephony.registry", "com.android.internal.telephony.ITelephonyRegistry", new com.xunmeng.pinduoduo.service_hook.c.a());
            if (Build.VERSION.SDK_INT >= 18) {
                e("bluetooth_manager", "android.bluetooth.IBluetoothManager", new com.xunmeng.pinduoduo.service_hook.c.a());
            }
            e("iphonesubinfo", "com.android.internal.telephony.IPhoneSubInfo", new com.xunmeng.pinduoduo.service_hook.c.a());
            e("phone", "com.android.internal.telephony.ITelephony", new com.xunmeng.pinduoduo.service_hook.c.a());
            e("device_identifiers", "android.os.IDeviceIdentifiersPolicyService", new com.xunmeng.pinduoduo.service_hook.c.a());
        }
        if (b.d() || !com.xunmeng.pinduoduo.sensitive_api.e.b.d()) {
            e("clipboard", "android.content.IClipboard", new com.xunmeng.pinduoduo.service_hook.b.a());
        }
    }

    private void f() {
        Application application = PddActivityThread.getApplication();
        if (application == null) {
            Log.i(SystemServiceHooker.TAG, "context is null");
            return;
        }
        for (C0844a c0844a : this.c.values()) {
            SystemServiceHooker.hook(application, c0844a.f20604a, c0844a.b, new c(c0844a.f20604a, c0844a.b, c0844a.c));
            Logger.logE(SystemServiceHooker.TAG, c0844a.toString(), "0");
        }
    }
}
