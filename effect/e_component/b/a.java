package com.xunmeng.pinduoduo.effect.e_component.b;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f14386a;

    public static boolean c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f14386a, true, 5984);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.effect_core_api.foundation.d.a().AB().a("ab_effect_set_device_level_65100", true);
    }

    public static boolean d(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f14386a, true, 5987);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.effect_core_api.foundation.d.a().AB().a("ab_effect_enable_debug_config_64700", true) && com.xunmeng.effect_core_api.foundation.d.a().APP_TOOLS().i() && com.xunmeng.effect_core_api.foundation.d.a().APP_TOOLS().h(str, false);
    }

    public static boolean b() {
        return true;
    }
}
