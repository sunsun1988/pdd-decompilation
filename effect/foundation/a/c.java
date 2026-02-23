package com.xunmeng.pinduoduo.effect.foundation.a;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.effect_core_api.foundation.x;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c implements x {
    private static final Map<String, Boolean> c = new ConcurrentHashMap();
    private static final boolean d = AbTest.instance().isFlowControl("ab_effect_enable_new_ab_test_api_66300", true);
    private static final boolean e = AbTest.instance().isFlowControl("ab_effect_enable_report_ab_default_69100", true);
    private com.xunmeng.pinduoduo.effect.e_component.c.c f;

    @Override // com.xunmeng.effect_core_api.foundation.x
    public boolean b(String str, boolean z) {
        try {
            Map<String, Boolean> map = c;
            Boolean bool = (Boolean) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str);
            if (bool == null) {
                bool = Boolean.valueOf(a(str, z));
                map.put(str, bool);
            } else {
                com.xunmeng.effect_core_api.foundation.d.a().configurationMonitorService().b(str, Boolean.valueOf(z), bool.booleanValue());
            }
            g(str, z);
            return bool.booleanValue();
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.effect.e_component.c.a.e().g(th);
            return a(str, z);
        }
    }

    private void g(String str, boolean z) {
        if (com.xunmeng.pinduoduo.effect.foundation.utils.a.a().b(str)) {
            com.xunmeng.pinduoduo.effect.e_component.c.a e2 = com.xunmeng.pinduoduo.effect.e_component.c.a.e();
            e2.f(new RuntimeException(str + ":" + z), com.xunmeng.pinduoduo.effect.e_component.a.b.a("NativeAbCache"));
        }
    }

    @Override // com.xunmeng.effect_core_api.foundation.x
    public boolean a(String str, boolean z) {
        boolean isFlowControl = AbTest.instance().isFlowControl(str, z);
        if (d) {
            isFlowControl = AbTest.isTrue(str, isFlowControl);
        }
        com.xunmeng.effect_core_api.foundation.d.a().configurationMonitorService().b(str, Boolean.valueOf(z), isFlowControl);
        if (e) {
            synchronized (this) {
                if (this.f == null) {
                    this.f = com.xunmeng.pinduoduo.effect.e_component.c.c.b();
                }
            }
            if (isFlowControl != z) {
                this.f.d(str, String.valueOf(isFlowControl));
            }
        }
        g(str, z);
        return isFlowControl;
    }
}
