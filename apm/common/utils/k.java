package com.xunmeng.pinduoduo.apm.common.utils;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class k {
    public static String a(boolean z) {
        InetAddress inetAddress;
        String str;
        boolean z2;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            loop0: while (networkInterfaces != null && networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses != null && inetAddresses.hasMoreElements()) {
                    inetAddress = inetAddresses.nextElement();
                    if ((z && (inetAddress instanceof Inet6Address)) || (!z && (inetAddress instanceof Inet4Address))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2 && !f(inetAddress)) {
                        break loop0;
                    }
                }
            }
            inetAddress = null;
            if (inetAddress != null) {
                str = inetAddress.getHostAddress();
                int indexOf = str.indexOf(37);
                if (indexOf > 0) {
                    str = com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, indexOf);
                }
            } else {
                str = null;
            }
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.NetUtils", com.xunmeng.pinduoduo.aop_defensor.h.h("getLocalIPAddress cost:%d, v6:%s ipAddr:%s", Long.valueOf(System.currentTimeMillis() - currentTimeMillis), Boolean.valueOf(z), str));
            return str;
        } catch (SocketException e) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.NetUtils", com.xunmeng.pinduoduo.aop_defensor.h.h("getNetworkInterfaces cost:%d e:%s", Long.valueOf(System.currentTimeMillis() - currentTimeMillis), e.toString()));
            return null;
        }
    }

    public static NetworkInfo d() {
        ConnectivityManager connectivityManager = (ConnectivityManager) com.xunmeng.pinduoduo.apm.common.c.c.a("connectivity");
        if (connectivityManager == null) {
            return null;
        }
        try {
            return connectivityManager.getActiveNetworkInfo();
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.h("Papm.NetUtils", "getActiveNetworkInfo error!", th);
            return null;
        }
    }

    public static boolean b() {
        return com.xunmeng.pinduoduo.aop_defensor.l.R("WIFI", e());
    }

    public static boolean c() {
        NetworkInfo d = d();
        if (d != null) {
            return d.isConnected();
        }
        return false;
    }

    public static String e() {
        NetworkInfo d = d();
        if (d == null) {
            return "NON_NETWORK";
        }
        if (d.getType() == 1) {
            return "WIFI";
        }
        if (d.getExtraInfo() != null) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.S("uninet", d.getExtraInfo())) {
                return "uninet";
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.S("uniwap", d.getExtraInfo())) {
                return "uniwap";
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.S("3gwap", d.getExtraInfo())) {
                return "3gwap";
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.S("3gnet", d.getExtraInfo())) {
                return "3gnet";
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.S("cmwap", d.getExtraInfo())) {
                return "cmwap";
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.S("cmnet", d.getExtraInfo())) {
                return "cmnet";
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.S("ctwap", d.getExtraInfo())) {
                return "ctwap";
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.S("ctnet", d.getExtraInfo())) {
                return "ctnet";
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.S("LTE", d.getExtraInfo())) {
                return "LTE";
            }
            return "MOBILE";
        }
        return "MOBILE";
    }

    private static boolean f(InetAddress inetAddress) {
        if (!inetAddress.isAnyLocalAddress() && !inetAddress.isLinkLocalAddress() && !inetAddress.isLoopbackAddress()) {
            return false;
        }
        return true;
    }
}
