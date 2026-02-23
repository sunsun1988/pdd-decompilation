package com.xunmeng.pinduoduo.amui.b;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e {
    public static String a(String str, int i, int i2) {
        try {
            return str.substring(str.offsetByCodePoints(0, i), str.offsetByCodePoints(0, i2));
        } catch (Exception unused) {
            return str;
        }
    }
}
