package com.xunmeng.pinduoduo.vita.adapter.c;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.arch.vita.b;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c implements com.xunmeng.pinduoduo.arch.vita.b {
    @Override // com.xunmeng.pinduoduo.arch.vita.b
    public boolean a(String str, boolean z) {
        return m.j().x(str, z);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.b
    public String b(String str, String str2) {
        return m.j().t(str, str2);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.b
    public String c(String str, String str2) {
        return m.j().y(str, str2);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.b
    public boolean d(String str, boolean z) {
        return l.S("true", m.j().Y(str, String.valueOf(z)));
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.b
    public boolean e(final String str, boolean z, final b.a aVar) {
        return m.j().m(str, z, new com.xunmeng.pinduoduo.arch.config.e() { // from class: com.xunmeng.pinduoduo.vita.adapter.c.c.1
            @Override // com.xunmeng.pinduoduo.arch.config.e
            public void a(String str2, String str3, String str4) {
                if (com.xunmeng.pinduoduo.vita.patch.b.d.a(str2, str)) {
                    aVar.a(str, str4);
                }
            }
        });
    }
}
