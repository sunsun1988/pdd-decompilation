package com.xunmeng.pinduoduo.effect.e_component.c;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.effect_core_api.foundation.o;
import com.xunmeng.effect_core_api.foundation.x;
import com.xunmeng.pinduoduo.effect.e_component.utils.j;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b implements com.xunmeng.pinduoduo.effect.e_component.c.a.a {
    private static final String e = com.xunmeng.pinduoduo.effect.e_component.a.b.a("GokuConfig");

    @Override // com.xunmeng.pinduoduo.effect.e_component.c.a.a
    public boolean a() {
        return com.xunmeng.effect_core_api.foundation.d.a().AB().a("ab_effect_enable_rhino_report_5700", true);
    }

    @Override // com.xunmeng.pinduoduo.effect.e_component.c.a.a
    public boolean b() {
        return com.xunmeng.effect_core_api.foundation.d.a().AB().a("ab_effect_enable_goku_5700", true);
    }

    @Override // com.xunmeng.pinduoduo.effect.e_component.c.a.a
    public boolean c() {
        return com.xunmeng.effect_core_api.foundation.d.a().AB().a("ab_effect_enable_force_crash_in_debug_5700", true);
    }

    @Override // com.xunmeng.pinduoduo.effect.e_component.c.a.a
    public boolean d(String str) {
        try {
            String[] a2 = j.a(str);
            if (a2 != null) {
                str = a2[2];
            }
        } catch (Exception e2) {
            ThrowableExtension.printStackTrace(e2);
        }
        o LOG = com.xunmeng.effect_core_api.foundation.d.a().LOG();
        String str2 = e;
        LOG.e(str2, "enableGokuByTagName() called with: tag = [" + str + "]");
        x AB = com.xunmeng.effect_core_api.foundation.d.a().AB();
        return AB.a("ab_effect_enable_goku_" + str, true);
    }
}
