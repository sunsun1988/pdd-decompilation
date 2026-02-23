package com.xunmeng.pinduoduo.address.lbs.location;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.address.lbs.a.p;
import com.xunmeng.pinduoduo.address.lbs.location.a;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.permission.PmmCheckPermission;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static volatile boolean b;
    private static boolean n;

    /* renamed from: a  reason: collision with root package name */
    public static final byte[] f6146a = {73, 106, 76, 48, 122, 107, 104, 116, 90, 101, 88, 86, 101, 48, 48, 48};
    public static final List<WeakReference<InterfaceC0331a>> c = new CopyOnWriteArrayList();
    private static List<l_1> o = null;
    private static long p = 0;
    public static int d = 0;
    private static boolean q = false;
    private static JSONArray r = null;
    private static long s = 0;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.address.lbs.location.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public interface InterfaceC0331a {
        void a();
    }

    public static boolean m(float f, float f2) {
        if (f > 0.0f && f < f2) {
            return true;
        }
        return false;
    }

    public static String e(Map<String, String> map) {
        return (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "providers");
    }

    public static int f(Context context) {
        return com.xunmeng.pinduoduo.sensitive_api.j.c.q(context, "com.xunmeng.pinduoduo.address.lbs.location.LocationUtil");
    }

    public static List<l_1> h(String str, String str2) {
        boolean z;
        WifiManager wifiManager;
        List<l_1> list;
        ArrayList arrayList = new ArrayList();
        if (com.xunmeng.pinduoduo.address.lbs.h.A() && !com.xunmeng.pinduoduo.app_status.c.a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071PR\u0005\u0007%s", "0", str);
            return arrayList;
        }
        Application c2 = NewBaseApplication.c();
        if (!com.xunmeng.pinduoduo.address.lbs.h.P() ? !(Build.VERSION.SDK_INT < 23 || (!PmmCheckPermission.needRequestPermissionPmm(c2, "com.xunmeng.pinduoduo.address.lbs.location.LocationUtil", "a", "android.permission.ACCESS_COARSE_LOCATION") && !PmmCheckPermission.needRequestPermissionPmm(c2, "com.xunmeng.pinduoduo.address.lbs.location.LocationUtil", "a", "android.permission.ACCESS_FINE_LOCATION"))) : !(Build.VERSION.SDK_INT < 23 || (com.xunmeng.pinduoduo.address.lbs.e.c(str2, 1) && com.xunmeng.pinduoduo.address.lbs.e.c(str2, 2)))) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071PZ\u0005\u0007%s", "0", str);
            return arrayList;
        }
        long realLocalTimeV2 = TimeStamp.getRealLocalTimeV2();
        if (realLocalTimeV2 - p < com.xunmeng.pinduoduo.address.lbs.h.h() && (list = o) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Qr\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(o)), str);
            return o;
        }
        try {
            wifiManager = (WifiManager) c2.getApplicationContext().getSystemService("wifi");
        } catch (Throwable th) {
            Logger.logE("Pdd.LocationUtil", "getScanWifiList:" + th, "0");
        }
        if (wifiManager == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071Qw", "0");
            return arrayList;
        }
        for (ScanResult scanResult : d.c(wifiManager, str2)) {
            if (scanResult != null && !TextUtils.isEmpty(scanResult.BSSID) && !"02:00:00:00:00:00".equals(scanResult.BSSID.trim()) && !"00:00:00:00:00:00".equals(scanResult.BSSID.trim())) {
                arrayList.add(l_1.e(scanResult));
            }
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00071QW\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(arrayList.size()), str);
        o = arrayList;
        d = arrayList.size();
        p = realLocalTimeV2;
        return arrayList;
    }

    public static void g(final Context context, InterfaceC0331a interfaceC0331a, final String str) {
        if (com.xunmeng.pinduoduo.address.lbs.h.P()) {
            if (Build.VERSION.SDK_INT >= 23 && (!com.xunmeng.pinduoduo.address.lbs.e.c(str, 2) || !com.xunmeng.pinduoduo.address.lbs.e.c(str, 1) || PmmCheckPermission.needRequestPermissionPmm(context, "com.xunmeng.pinduoduo.address.lbs.location.LocationUtil", "a", "android.permission.ACCESS_WIFI_STATE") || PmmCheckPermission.needRequestPermissionPmm(context, "com.xunmeng.pinduoduo.address.lbs.location.LocationUtil", "a", "android.permission.CHANGE_WIFI_STATE"))) {
                return;
            }
        } else if (Build.VERSION.SDK_INT >= 23 && (PmmCheckPermission.needRequestPermissionPmm(context, "com.xunmeng.pinduoduo.address.lbs.location.LocationUtil", "a", "android.permission.ACCESS_COARSE_LOCATION") || PmmCheckPermission.needRequestPermissionPmm(context, "com.xunmeng.pinduoduo.address.lbs.location.LocationUtil", "a", "android.permission.ACCESS_FINE_LOCATION") || PmmCheckPermission.needRequestPermissionPmm(context, "com.xunmeng.pinduoduo.address.lbs.location.LocationUtil", "a", "android.permission.ACCESS_WIFI_STATE") || PmmCheckPermission.needRequestPermissionPmm(context, "com.xunmeng.pinduoduo.address.lbs.location.LocationUtil", "a", "android.permission.CHANGE_WIFI_STATE"))) {
            return;
        }
        if (com.xunmeng.pinduoduo.address.lbs.h.M() && (!com.xunmeng.pinduoduo.address.lbs.d.b(context) || n || !com.xunmeng.pinduoduo.app_status.c.a())) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Ow", "0");
        if (interfaceC0331a != null) {
            c.add(new WeakReference<>(interfaceC0331a));
        }
        synchronized (a.class) {
            b bVar = new b();
            long d2 = bVar.d();
            long realLocalTimeV2 = TimeStamp.getRealLocalTimeV2();
            if (realLocalTimeV2 - d2 >= 60000 && !b) {
                b = true;
                bVar.c(realLocalTimeV2);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071Pe", "0");
                final long realLocalTimeV22 = TimeStamp.getRealLocalTimeV2();
                final BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.xunmeng.pinduoduo.address.lbs.location.LocationUtil$1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context2, Intent intent) {
                        boolean a2 = com.xunmeng.pinduoduo.aop_defensor.j.a(intent, "resultsUpdated", false);
                        long realLocalTimeV23 = TimeStamp.getRealLocalTimeV2() - realLocalTimeV22;
                        Logger.logI("Pdd.LocationUtil", "wifiScanReceiver.scanWifi success=" + a2 + ", costTime=" + realLocalTimeV23, "0");
                        com.xunmeng.pinduoduo.address.lbs.b.c.i(102, realLocalTimeV23, a2, str);
                        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(a.c);
                        while (V.hasNext()) {
                            a.InterfaceC0331a interfaceC0331a2 = (a.InterfaceC0331a) ((WeakReference) V.next()).get();
                            if (interfaceC0331a2 != null) {
                                interfaceC0331a2.a();
                            }
                        }
                        synchronized (a.class) {
                            if (a.b) {
                                try {
                                    a.b = false;
                                    context.unregisterReceiver(this);
                                    a.c.clear();
                                } catch (Exception e) {
                                    Logger.e("Pdd.LocationUtil", e);
                                }
                            }
                        }
                    }
                };
                WifiManager wifiManager = (WifiManager) com.xunmeng.pinduoduo.aop_defensor.l.P(context, "wifi");
                if (wifiManager != null) {
                    try {
                        com.xunmeng.pinduoduo.sensitive_api.j.i(wifiManager, "com.xunmeng.pinduoduo.address.lbs.location.LocationUtil");
                        n = true;
                    } catch (Throwable th) {
                        Logger.e("Pdd.LocationUtil", th);
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00071Ow", "0");
                }
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
                try {
                    context.registerReceiver(broadcastReceiver, intentFilter);
                } catch (Exception e) {
                    Logger.logI("Pdd.LocationUtil", Log.getStackTraceString(e), "0");
                }
                ThreadPool.getInstance().newWorkerHandler(ThreadBiz.HX).postDelayed("LocationUtil#ScanWifi", new Runnable() { // from class: com.xunmeng.pinduoduo.address.lbs.location.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        synchronized (a.class) {
                            if (a.b) {
                                try {
                                    a.b = false;
                                    context.unregisterReceiver(broadcastReceiver);
                                    a.c.clear();
                                } catch (Exception e2) {
                                    Logger.e("Pdd.LocationUtil", e2);
                                }
                            }
                        }
                    }
                }, 5000L);
            }
        }
    }

    public static l_1 i(String str) {
        if (com.xunmeng.pinduoduo.address.lbs.h.A() && !com.xunmeng.pinduoduo.app_status.c.a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071QX", "0");
            return null;
        }
        Context context = NewBaseApplication.getContext();
        String u = com.aimi.android.common.util.j.u(context, "com.xunmeng.pinduoduo.address.lbs.location.LocationUtil");
        if (TextUtils.isEmpty(u) || com.xunmeng.pinduoduo.aop_defensor.l.R("02:00:00:00:00:00", com.xunmeng.pinduoduo.aop_defensor.l.l(u)) || com.xunmeng.pinduoduo.aop_defensor.l.R("00:00:00:00:00:00", com.xunmeng.pinduoduo.aop_defensor.l.l(u))) {
            return null;
        }
        String t = com.aimi.android.common.util.j.t(context, "com.xunmeng.pinduoduo.address.lbs.location.LocationUtil");
        int v = com.aimi.android.common.util.j.v(context, "com.xunmeng.pinduoduo.address.lbs.location.LocationUtil");
        if (!q) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071QZ\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, u, t, Integer.valueOf(v));
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071QZ\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, u, t, Integer.valueOf(v));
        }
        q = true;
        if (com.xunmeng.pinduoduo.address.lbs.h.L()) {
            return new l_1(t, u, v, com.aimi.android.common.http.j.b(false));
        }
        return new l_1(t, u, v);
    }

    public static JSONArray j(String str) {
        int length;
        JSONArray jSONArray;
        long realLocalTimeV2 = TimeStamp.getRealLocalTimeV2();
        if (realLocalTimeV2 - s < com.xunmeng.pinduoduo.address.lbs.h.h() && (jSONArray = r) != null && jSONArray.length() > 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Qr\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(r.length()), str);
            return r;
        } else if (com.xunmeng.pinduoduo.address.lbs.h.A() && !com.xunmeng.pinduoduo.app_status.c.a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Rs\u0005\u0007%s", "0", str);
            return null;
        } else {
            JSONArray c2 = com.xunmeng.pinduoduo.secure.a.a().c(NewBaseApplication.getContext());
            r = c2;
            s = realLocalTimeV2;
            Object[] objArr = new Object[2];
            if (c2 == null) {
                length = -1;
            } else {
                length = c2.length();
            }
            objArr[0] = Integer.valueOf(length);
            objArr[1] = str;
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071RU\u0005\u0007%s\u0005\u0007%s", "0", objArr);
            return r;
        }
    }

    public static boolean k(String str) {
        if (com.xunmeng.pinduoduo.address.lbs.h.P()) {
            if (!com.xunmeng.pinduoduo.address.lbs.e.c(str, 2) && !com.xunmeng.pinduoduo.address.lbs.e.c(str, 1)) {
                return false;
            }
            return true;
        } else if (p.a()) {
            return p.c(str, true);
        } else {
            if (PmmCheckPermission.needRequestPermissionPmm(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.address.lbs.location.LocationUtil", "hasPermission", "android.permission.ACCESS_COARSE_LOCATION") && PmmCheckPermission.needRequestPermissionPmm(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.address.lbs.location.LocationUtil", "hasPermission", "android.permission.ACCESS_FINE_LOCATION")) {
                return false;
            }
            return true;
        }
    }

    public static boolean l(String str) {
        if (com.xunmeng.pinduoduo.address.lbs.h.P()) {
            if (!com.xunmeng.pinduoduo.address.lbs.e.c(str, 2) && !com.xunmeng.pinduoduo.address.lbs.e.c(str, 1)) {
                return false;
            }
            return true;
        } else if (PmmCheckPermission.needRequestPermissionPmm(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.address.lbs.location.LocationUtil", "c", "android.permission.ACCESS_COARSE_LOCATION") && PmmCheckPermission.needRequestPermissionPmm(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.address.lbs.location.LocationUtil", "c", "android.permission.ACCESS_FINE_LOCATION")) {
            return false;
        } else {
            return true;
        }
    }
}
