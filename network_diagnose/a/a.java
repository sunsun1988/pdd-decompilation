package com.xunmeng.pinduoduo.network_diagnose.a;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.DhcpInfo;
import android.net.NetworkInfo;
import android.net.Proxy;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import com.aimi.android.common.http.j;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.album.plugin.support.base.EBizType;
import com.xunmeng.pinduoduo.aop_defensor.d;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.net_aop.NetAopImpl;
import com.xunmeng.pinduoduo.sensitive_api.j.c;
import com.xunmeng.pinduoduo.sensitive_api.m;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.UnknownHostException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static String c() {
        return j.b(false);
    }

    public static String a(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) l.P(context, "connectivity");
        if (connectivityManager == null) {
            return "ConnectivityManager not found";
        }
        NetworkInfo h = d.h(connectivityManager);
        if (h != null && h.isConnected()) {
            String typeName = h.getTypeName();
            if (l.S("WIFI", typeName)) {
                return "WIFI";
            }
            if (l.S("MOBILE", typeName)) {
                if (TextUtils.isEmpty(Proxy.getDefaultHost())) {
                    return g(context);
                }
                return "WAP";
            }
            return null;
        }
        return EBizType.UNKNOWN_BIZCODE;
    }

    public static Map<String, Object> f(String str) {
        String str2;
        long j;
        String str3;
        HashMap hashMap = new HashMap();
        String str4 = null;
        try {
            try {
                j = System.currentTimeMillis();
                try {
                    InetAddress[] allByName = NetAopImpl.getAllByName(str, "com.xunmeng.pinduoduo.network_diagnose.a.a_0");
                    if (allByName != null) {
                        try {
                            try {
                                long currentTimeMillis = System.currentTimeMillis();
                                str4 = (currentTimeMillis - j) + com.pushsdk.a.d;
                            } catch (Throwable th) {
                                th = th;
                                str4 = str3;
                                str2 = null;
                                l.I(hashMap, "remoteInet", str4);
                                l.I(hashMap, "useTime", str2);
                                throw th;
                            }
                        } catch (UnknownHostException e) {
                            e = e;
                            long currentTimeMillis2 = System.currentTimeMillis();
                            str2 = (currentTimeMillis2 - j) + com.pushsdk.a.d;
                            try {
                                ThrowableExtension.printStackTrace(e);
                                l.I(hashMap, "remoteInet", null);
                                l.I(hashMap, "useTime", str2);
                                return hashMap;
                            } catch (Throwable th2) {
                                th = th2;
                                l.I(hashMap, "remoteInet", str4);
                                l.I(hashMap, "useTime", str2);
                                throw th;
                            }
                        }
                    }
                    l.I(hashMap, "remoteInet", allByName);
                    l.I(hashMap, "useTime", str4);
                } catch (UnknownHostException e2) {
                    e = e2;
                    long currentTimeMillis22 = System.currentTimeMillis();
                    str2 = (currentTimeMillis22 - j) + com.pushsdk.a.d;
                    ThrowableExtension.printStackTrace(e);
                    l.I(hashMap, "remoteInet", null);
                    l.I(hashMap, "useTime", str2);
                    return hashMap;
                }
            } catch (Throwable th3) {
                th = th3;
                str2 = null;
                l.I(hashMap, "remoteInet", str4);
                l.I(hashMap, "useTime", str2);
                throw th;
            }
        } catch (UnknownHostException e3) {
            e = e3;
            j = 0;
        }
        return hashMap;
    }

    private static String g(Context context) {
        if (context == null) {
            return "ctx == null";
        }
        try {
            switch (c.q(context, a.class.getName())) {
                case 0:
                    return EBizType.UNKNOWN_BIZCODE;
                case 1:
                case 2:
                    return "2G";
                case 3:
                    return "3G";
                case 4:
                    return "2G";
                case 5:
                case 6:
                    return "3G";
                case 7:
                    return "2G";
                case 8:
                case 9:
                case 10:
                    return "3G";
                case 11:
                    return "2G";
                case 12:
                    return "3G";
                case 13:
                    return "4G";
                case 14:
                case 15:
                    return "3G";
                default:
                    return "4G";
            }
        } catch (SecurityException | Exception unused) {
            return EBizType.UNKNOWN_BIZCODE;
        }
    }

    public static Boolean b(Context context) {
        NetworkInfo h;
        ConnectivityManager connectivityManager = (ConnectivityManager) l.P(context.getApplicationContext(), "connectivity");
        if (connectivityManager == null || (h = d.h(connectivityManager)) == null || !h.isAvailable()) {
            return false;
        }
        return true;
    }

    public static String d() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> s = m.s(networkInterfaces.nextElement(), "com.xunmeng.pinduoduo.network_diagnose.a.a_0");
                while (s.hasMoreElements()) {
                    InetAddress nextElement = s.nextElement();
                    if (!nextElement.isLoopbackAddress() && (nextElement instanceof Inet4Address)) {
                        return nextElement.getHostAddress();
                    }
                }
            }
            return null;
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            return null;
        }
    }

    public static String e(Context context) {
        WifiManager wifiManager = (WifiManager) l.P(context.getApplicationContext(), "wifi");
        if (wifiManager == null) {
            return "wifiManager not found";
        }
        DhcpInfo dhcpInfo = wifiManager.getDhcpInfo();
        if (dhcpInfo != null) {
            int i = dhcpInfo.gateway;
            return h.h("%d.%d.%d.%d", Integer.valueOf(i & 255), Integer.valueOf((i >> 8) & 255), Integer.valueOf((i >> 16) & 255), Integer.valueOf((i >> 24) & 255));
        }
        return null;
    }
}
