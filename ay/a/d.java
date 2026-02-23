package com.xunmeng.pinduoduo.ay.a;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d extends Thread {
    public static String b(String str) {
        if (str == null) {
            return com.pushsdk.a.d;
        }
        if (str.startsWith("\u200b")) {
            return str.replaceAll("\\.", "-");
        }
        return "\u200b" + str.replaceAll("\\.", "-");
    }

    public static String c(String str, String str2) {
        if (str != null) {
            if (str.startsWith("\u200b")) {
                return str.replaceAll("\\.", "-");
            }
            return str2 + "#" + str.replaceAll("\\.", "-");
        }
        return str2;
    }

    public d(Runnable runnable, String str) {
        super(runnable, b(str));
    }

    public d(Runnable runnable, String str, String str2) {
        super(runnable, c(str, str2));
    }

    public static Thread a(Thread thread, String str) {
        thread.setName(c(thread.getName(), str));
        return thread;
    }
}
