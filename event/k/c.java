package com.xunmeng.pinduoduo.event.k;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    public static String a(String str) {
        if (str.startsWith("https://")) {
            return str.replace("https://", com.pushsdk.a.d);
        }
        if (str.startsWith("http://")) {
            return str.replace("http://", com.pushsdk.a.d);
        }
        return str;
    }
}
