package com.xunmeng.pinduoduo.apm.common.c;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    public static int a(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Throwable unused) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Safe", "parseInt input str is: " + str);
            return 0;
        }
    }
}
