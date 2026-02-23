package com.xunmeng.pinduoduo.effect.e_component.c;

import com.xunmeng.effect_core_api.foundation.o;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e implements f {
    private static final String b = com.xunmeng.pinduoduo.effect.e_component.a.b.a("RhinoUploader");

    @Override // com.xunmeng.pinduoduo.effect.e_component.c.f
    public void a(Throwable th, String str, com.xunmeng.pinduoduo.effect.e_component.c.a.a aVar) throws Exception {
        o LOG = com.xunmeng.effect_core_api.foundation.d.a().LOG();
        String str2 = b;
        LOG.e(str2, "exception() called with: throwable = [" + th + "], tag = [" + str + "], config = [" + aVar + "]");
        if (aVar.a()) {
            com.xunmeng.effect_core_api.foundation.d.a().EXCEPTION().b(th);
        }
    }
}
