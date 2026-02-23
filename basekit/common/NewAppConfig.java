package com.xunmeng.pinduoduo.basekit.common;

import com.xunmeng.pinduoduo.basekit.log.LogUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class NewAppConfig {
    private static Map<String, Object> h;
    private static final boolean f = i();

    /* renamed from: a  reason: collision with root package name */
    public static boolean f8736a = false;
    private static boolean g = false;
    public static boolean b = false;

    static {
        LogUtils.isDebug = debuggable();
        TimeStamp.isDebug = debuggable();
        h = new HashMap();
    }

    public static boolean c() {
        return com.xunmeng.pinduoduo.bridge.a.k();
    }

    public static boolean d() {
        return com.xunmeng.pinduoduo.bridge.a.l();
    }

    public static boolean debuggable() {
        return f;
    }

    public static boolean e() {
        return com.aimi.android.common.build.a.q;
    }

    private static boolean i() {
        return com.aimi.android.common.build.a.f883a;
    }
}
