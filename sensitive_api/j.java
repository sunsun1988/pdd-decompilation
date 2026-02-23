package com.xunmeng.pinduoduo.sensitive_api;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.telephony.CellInfo;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class j {

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {
        private static volatile i b;

        public static i a() {
            if (b == null) {
                synchronized (a.class) {
                    if (b == null) {
                        try {
                            b = com.xunmeng.pinduoduo.sensitive_api.e.b.h().e().newInstance();
                        } catch (Exception e) {
                            ThrowableExtension.printStackTrace(e);
                        }
                    }
                }
            }
            return b;
        }
    }

    public static void a(LocationManager locationManager, String str, long j, float f, LocationListener locationListener, String str2) {
        com.xunmeng.pinduoduo.sensitive_api_impl.b.b("5", "51", str2);
        locationManager.requestLocationUpdates(str, j, f, locationListener);
    }

    public static boolean e(int i) {
        if ((i & 1041) != 0) {
            return true;
        }
        return false;
    }

    public static Location b(LocationManager locationManager, String str, String str2) {
        if (!com.xunmeng.pinduoduo.sensitive_api.e.b.d()) {
            Logger.logE("SAPDD.LocationApi", "intercept 53,caller:" + str2, "0");
            return null;
        } else if (com.xunmeng.pinduoduo.sensitive_api.m.b.a().b("5", "53", str2)) {
            return null;
        } else {
            com.xunmeng.pinduoduo.sensitive_api.h.a.a("5", "53", str2);
            return locationManager.getLastKnownLocation(str);
        }
    }

    public static List<CellInfo> c(TelephonyManager telephonyManager, String str) {
        if (!com.xunmeng.pinduoduo.sensitive_api.e.b.d()) {
            Logger.logE("SAPDD.LocationApi", "intercept 56,caller:" + str, "0");
            return null;
        } else if (com.xunmeng.pinduoduo.sensitive_api.m.b.a().b("5", "56", str)) {
            return null;
        } else {
            com.xunmeng.pinduoduo.sensitive_api.h.a.a("5", "56", str);
            return telephonyManager.getAllCellInfo();
        }
    }

    public static void d(TelephonyManager telephonyManager, PhoneStateListener phoneStateListener, int i, String str) {
        if (e(i)) {
            com.xunmeng.pinduoduo.sensitive_api.h.a.a("5", "57", str);
        }
        telephonyManager.listen(phoneStateListener, i);
    }

    public static WifiInfo f(WifiManager wifiManager, String str) {
        if (com.xunmeng.pinduoduo.sensitive_api.m.b.a().b("5", "getConnectionInfo", str)) {
            return null;
        }
        return a.a().a(wifiManager, str);
    }

    public static String g(NetworkInfo networkInfo, String str) {
        if (!com.xunmeng.pinduoduo.sensitive_api.e.b.d()) {
            Logger.logE("SAPDD.LocationApi", "intercept getExtraInfo ,caller:" + str, "0");
            return com.pushsdk.a.d;
        }
        return networkInfo.getExtraInfo();
    }

    public static List<ScanResult> h(WifiManager wifiManager, String str) {
        if (!com.xunmeng.pinduoduo.sensitive_api.e.b.d()) {
            Logger.logE("SAPDD.LocationApi", "intercept 96,caller:" + str, "0");
            return null;
        } else if (com.xunmeng.pinduoduo.sensitive_api.m.b.a().b("5", "96", str)) {
            return null;
        } else {
            return a.a().c(wifiManager, str);
        }
    }

    public static boolean i(WifiManager wifiManager, String str) {
        if (!com.xunmeng.pinduoduo.sensitive_api.e.b.d()) {
            Logger.logE("SAPDD.LocationApi", "intercept 97,caller:" + str, "0");
            return false;
        } else if (com.xunmeng.pinduoduo.sensitive_api.m.b.a().b("5", "97", str)) {
            return false;
        } else {
            com.xunmeng.pinduoduo.sensitive_api.h.a.a("5", "97", str);
            return wifiManager.startScan();
        }
    }

    public static List<WifiConfiguration> j(WifiManager wifiManager, String str) {
        if (!com.xunmeng.pinduoduo.sensitive_api.e.b.d()) {
            Logger.logE("SAPDD.LocationApi", "intercept 98,caller:" + str, "0");
            return null;
        } else if (com.xunmeng.pinduoduo.sensitive_api.m.b.a().b("5", "98", str)) {
            return null;
        } else {
            return a.a().d(wifiManager, str);
        }
    }

    public static String k(WifiInfo wifiInfo, String str) {
        return wifiInfo.getSSID();
    }

    public static String l(WifiInfo wifiInfo, String str) {
        return wifiInfo.getBSSID();
    }

    public static int m(WifiInfo wifiInfo, String str) {
        return wifiInfo.getRssi();
    }

    public static int n(WifiInfo wifiInfo, String str) {
        return wifiInfo.getIpAddress();
    }

    public static WifiInfo o(String str) {
        return a.a().b(str);
    }
}
