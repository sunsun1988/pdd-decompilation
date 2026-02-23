package com.xunmeng.pinduoduo.pddxing.abtest;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ABTest {
    protected static a provider = new b();

    public static boolean isEnable(String str, boolean z) {
        return provider.a(str, z);
    }

    public static void setProvider(a aVar) {
        provider = aVar;
    }
}
