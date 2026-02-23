package com.xunmeng.pinduoduo.pdddiinterface.network.a.b;

import java.io.IOException;
import okhttp3.aa;
import okhttp3.ag;
import okio.m;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d extends ag {
    private final ag d;
    private com.xunmeng.pinduoduo.pdddiinterface.network.c e;

    @Override // okhttp3.ag
    public aa a() {
        ag agVar = this.d;
        if (agVar == null) {
            return null;
        }
        return agVar.a();
    }

    @Override // okhttp3.ag
    public long b() throws IOException {
        ag agVar = this.d;
        if (agVar == null) {
            return 0L;
        }
        return agVar.b();
    }

    @Override // okhttp3.ag
    public void c(okio.d dVar) throws IOException {
        ag agVar = this.d;
        if (agVar != null) {
            if (this.e == null) {
                agVar.c(dVar);
                return;
            }
            okio.d c = m.c(m.d(new c(dVar.h(), this.e, b())));
            this.d.c(c);
            c.flush();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(ag agVar, com.xunmeng.pinduoduo.pdddiinterface.network.c cVar) {
        this.d = agVar;
        this.e = cVar;
    }
}
