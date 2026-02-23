package com.xunmeng.pinduoduo.adapter_sdk.utils;

import com.xunmeng.pinduoduo.bridge.a;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BotHtjBridge {
    public static Boolean getBooleanValue(String str) {
        return getBooleanValue(str, false);
    }

    public static int getIntegerValue(String str) {
        return getIntegerValue(str, 0);
    }

    public static long getLongValue(String str) {
        return getLongValue(str, 0);
    }

    public static Boolean getBooleanValue(String str, boolean z) {
        return a.y(str, z);
    }

    public static int getIntegerValue(String str, int i) {
        return a.A(str, i);
    }

    public static long getLongValue(String str, int i) {
        return a.B(str, i);
    }

    public static String getStringValue(String str) {
        return a.w(str);
    }

    public static boolean isHtj() {
        return a.k();
    }

    public static boolean isReady() {
        return a.e();
    }
}
