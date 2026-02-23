package com.xunmeng.pinduoduo.rocket.b.a;

import com.xunmeng.pinduoduo.rocket.core.c;
import com.xunmeng.pinduoduo.rocket.core.h;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    public void a(com.xunmeng.pinduoduo.rocket.core.a aVar, Object... objArr) {
        if (objArr != null && objArr[0] != null) {
            final a aVar2 = new a(aVar, ((Long) objArr[0]).longValue());
            aVar2.g();
            final c.a aVar3 = new c.a() { // from class: com.xunmeng.pinduoduo.rocket.b.a.b.1
                @Override // com.xunmeng.pinduoduo.rocket.core.c.a
                public void b(c cVar) {
                    aVar2.g();
                }

                @Override // com.xunmeng.pinduoduo.rocket.core.c.a
                public void a(c cVar) {
                }
            };
            aVar.k(aVar3);
            aVar.i(new h.b() { // from class: com.xunmeng.pinduoduo.rocket.b.a.b.2
                @Override // com.xunmeng.pinduoduo.rocket.core.h.b, com.xunmeng.pinduoduo.rocket.core.h.a
                public void a(com.xunmeng.pinduoduo.rocket.core.a aVar4, List<c> list) {
                    super.a(aVar4, list);
                    aVar4.j(this);
                    aVar4.l(aVar3);
                    aVar2.h();
                }
            });
            return;
        }
        throw new IllegalArgumentException("PauseWhenMainThreadBusy.apply params == null || params[0] == null");
    }
}
