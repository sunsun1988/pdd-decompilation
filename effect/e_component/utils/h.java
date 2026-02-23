package com.xunmeng.pinduoduo.effect.e_component.utils;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h {
    public static boolean a(String str) {
        return com.xunmeng.effect_core_api.foundation.d.a().MMKV("render_engine_sdk").f(str, false);
    }

    public static void b(String str, boolean z) {
        com.xunmeng.effect_core_api.foundation.d.a().MMKV("render_engine_sdk").k(str, z);
    }

    public static int c(String str) {
        return com.xunmeng.effect_core_api.foundation.d.a().MMKV("render_engine_sdk").b(str);
    }

    public static int d(String str, int i) {
        return com.xunmeng.effect_core_api.foundation.d.a().MMKV("render_engine_sdk").c(str, i);
    }

    public static void e(String str, int i) {
        com.xunmeng.effect_core_api.foundation.d.a().MMKV("render_engine_sdk").i(str, i);
    }
}
