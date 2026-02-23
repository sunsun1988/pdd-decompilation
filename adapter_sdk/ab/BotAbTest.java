package com.xunmeng.pinduoduo.adapter_sdk.ab;

import com.xunmeng.pinduoduo.arch.config.m;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BotAbTest {
    public static String getExpVal(String str, String str2) {
        return b.b(str, str2);
    }

    public static boolean getGrayValue(String str, boolean z) {
        return b.a(str, z);
    }

    public static String getRemoteConfigExpValue(String str, String str2) {
        return m.j().y(str, str2);
    }

    public static boolean isFlowControl(String str, boolean z) {
        return b.c(str, z);
    }

    public static void addAbChangeListener(IBotOnAbChangeListener iBotOnAbChangeListener) {
        b.d(iBotOnAbChangeListener);
    }

    public static void removeAbChangeListener(IBotOnAbChangeListener iBotOnAbChangeListener) {
        b.e(iBotOnAbChangeListener);
    }
}
