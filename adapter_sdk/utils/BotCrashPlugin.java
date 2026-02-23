package com.xunmeng.pinduoduo.adapter_sdk.utils;

import com.xunmeng.pinduoduo.apm.crash.core.a;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BotCrashPlugin {
    public static void logAopThrowable(Throwable th) {
        a.l().v(th);
    }

    public static void logAopThrowable(Throwable th, Map<String, String> map) {
        a.l().w(th, map);
    }

    public static void logThrowable(Throwable th, String str, Map<String, String> map) {
        a.l().E(th, str, map);
    }
}
