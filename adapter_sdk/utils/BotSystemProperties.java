package com.xunmeng.pinduoduo.adapter_sdk.utils;

import android.os.PddSystemProperties;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BotSystemProperties {
    public static String get(String str) {
        return PddSystemProperties.get(str);
    }

    public static String get(String str, String str2) {
        return PddSystemProperties.get(str, str2);
    }

    public static boolean getBoolean(String str, boolean z) {
        return PddSystemProperties.getBoolean(str, z);
    }

    public static int getInt(String str, int i) {
        return PddSystemProperties.getInt(str, i);
    }

    public static long getLong(String str, long j) {
        return PddSystemProperties.getLong(str, j);
    }
}
