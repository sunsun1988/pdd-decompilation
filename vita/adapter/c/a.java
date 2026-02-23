package com.xunmeng.pinduoduo.vita.adapter.c;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.vita.e;
import com.xunmeng.pinduoduo.arch.vita.n.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements com.xunmeng.pinduoduo.arch.vita.n.a {
    private final com.xunmeng.pinduoduo.arch.vita.e d;
    private final List<a.InterfaceC0472a> e = new ArrayList();
    private boolean f = false;

    @Override // com.xunmeng.pinduoduo.arch.vita.n.a
    public void b(a.InterfaceC0472a interfaceC0472a) {
        Logger.logV(com.pushsdk.a.d, "\u0005\u00075x8\u0005\u0007%s", "0", interfaceC0472a);
        this.e.add(interfaceC0472a);
    }

    private void g(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075x7\u0005\u0007%s", "0", Boolean.valueOf(z));
        Iterator V = l.V(new ArrayList(this.e));
        while (V.hasNext()) {
            ((a.InterfaceC0472a) V.next()).b(this.f);
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.a
    public boolean a() {
        return this.d.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(boolean z) {
        g(!z);
    }

    public a(com.xunmeng.pinduoduo.arch.vita.e eVar) {
        this.d = eVar;
        g(eVar.b());
        eVar.c(new e.a(this) { // from class: com.xunmeng.pinduoduo.vita.adapter.c.b
            private final a b;

            @Override // com.xunmeng.pinduoduo.arch.vita.e.a
            public void a(boolean z) {
                this.b.c(z);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }
}
