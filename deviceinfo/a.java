package com.xunmeng.pinduoduo.deviceinfo;

import com.xunmeng.pinduoduo.dynamic_so.aa;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static boolean g = false;
    private static String h = "UNKNOWN";

    public static void a() {
        if (g) {
            return;
        }
        try {
            aa.a("pddcpuinfo");
            g = true;
        } catch (Throwable unused) {
        }
    }

    public static String c() {
        if (g) {
            return PddCpuInfo.getSOCVendorName();
        }
        return h;
    }

    public static String d() {
        if (g) {
            return PddCpuInfo.getSOCName();
        }
        return h;
    }

    public static String e() {
        if (g) {
            return PddCpuInfo.getSOCArchitecture();
        }
        return h;
    }

    public static int f() {
        if (g) {
            return PddCpuInfo.getCpuCoreNumber();
        }
        return -1;
    }

    static {
        a();
    }

    public static boolean b() {
        return g;
    }
}
