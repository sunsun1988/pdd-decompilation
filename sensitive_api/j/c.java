package com.xunmeng.pinduoduo.sensitive_api.j;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.telephony.ServiceState;
import android.telephony.SubscriptionInfo;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    private static class a {
        private static volatile com.xunmeng.pinduoduo.sensitive_api.j.a b;

        public static com.xunmeng.pinduoduo.sensitive_api.j.a a() {
            if (b == null) {
                synchronized (a.class) {
                    if (b == null) {
                        try {
                            b = com.xunmeng.pinduoduo.sensitive_api.e.b.h().g().newInstance();
                        } catch (Exception e) {
                            ThrowableExtension.printStackTrace(e);
                        }
                    }
                }
            }
            return b;
        }

        private a() {
        }
    }

    public static String a(Context context, String str) {
        return a.a().a(context, str);
    }

    public static String b(Context context, String str) {
        return a.a().b(context, str);
    }

    public static String c(Context context, int i, String str) {
        return a.a().c(context, i, str);
    }

    public static String d(Context context, String str) {
        return a.a().d(context, str);
    }

    public static String e(Context context, int i, String str) {
        return a.a().e(context, i, str);
    }

    public static String f(Context context, int i, String str) {
        return a.a().f(context, i, str);
    }

    public static String g(Context context, int i, String str) {
        return a.a().g(context, i, str);
    }

    public static String h(Context context, String str) {
        return a.a().h(context, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String i(WifiInfo wifiInfo, String str) {
        return a.a().i(wifiInfo, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String j(String str) {
        return a.a().j(str);
    }

    public static String k(String str) {
        return a.a().k(str);
    }

    public static String l(Context context, String str) {
        return a.a().x(context, str);
    }

    public static String m(Context context, String str) {
        return a.a().l(context, str);
    }

    public static String n(Context context, String str) {
        return a.a().m(context, str);
    }

    public static String o(Context context, String str) {
        return a.a().n(context, str);
    }

    public static String p(Context context, String str) {
        return a.a().o(context, str);
    }

    public static int q(Context context, String str) {
        return a.a().p(context, str);
    }

    public static String r(Context context, String str) {
        return a.a().q(context, str);
    }

    public static String s(Context context, String str) {
        return a.a().r(context, str);
    }

    public static int t(Context context, String str) {
        return a.a().s(context, str);
    }

    public static List<SubscriptionInfo> u(Context context, String str) {
        return a.a().w(context, str);
    }

    public static String v(Context context, String str) {
        return a.a().t(context, str);
    }

    public static String w(Context context, String str) {
        return a.a().u(context, str);
    }

    public static ServiceState x(Context context, String str) {
        return a.a().v(context, str);
    }

    public static byte[] y(NetworkInterface networkInterface, String str) {
        return a.a().y(networkInterface, str);
    }

    public static Enumeration<InetAddress> z(NetworkInterface networkInterface, String str) {
        return a.a().z(networkInterface, str);
    }
}
