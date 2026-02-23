package com.xunmeng.pinduoduo.apollo;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.apollo.g.e;
import com.xunmeng.pinduoduo.apollo.g.f;
import com.xunmeng.pinduoduo.apollo.g.g;
import com.xunmeng.pinduoduo.arch.config.GlobalListener;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c implements com.xunmeng.pinduoduo.apollo.g.b {
    private List<e> b;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    class a extends GlobalListener {
        a() {
        }

        @Override // com.xunmeng.pinduoduo.arch.config.GlobalListener
        public void b() {
            Message0 message0 = new Message0();
            message0.name = "APOLLO_CONFIG_CHANGED";
            MessageCenter.getInstance().send(message0);
        }

        @Override // com.xunmeng.pinduoduo.arch.config.GlobalListener
        public void c() {
            Message0 message0 = new Message0();
            message0.name = "APOLLO_AB_CHANGED";
            MessageCenter.getInstance().send(message0);
            Iterator V = l.V(c.this.a());
            while (V.hasNext()) {
                ((e) V.next()).e();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.d
    @Deprecated
    public boolean w(String str, f fVar) {
        if (fVar == null) {
            return false;
        }
        return m.j().m(str, false, new g(fVar));
    }

    public List<e> a() {
        if (this.b == null) {
            this.b = new CopyOnWriteArrayList();
        }
        return this.b;
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.a
    public void t(e eVar) {
        if (eVar != null && !a().contains(eVar)) {
            a().add(eVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.a
    public void u(e eVar) {
        if (eVar != null) {
            a().remove(eVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.d
    @Deprecated
    public boolean x(String str, f fVar) {
        if (fVar == null) {
            return false;
        }
        return m.j().n(str, new g(fVar));
    }

    c() {
        m.ah(new a());
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.a
    public void A(com.xunmeng.pinduoduo.arch.config.b bVar) {
        m.j().K(bVar);
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.a
    public void B(com.xunmeng.pinduoduo.arch.config.b bVar) {
        m.j().L(bVar);
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.a
    public long C() {
        return m.j().S();
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.a
    public boolean D(String str, boolean z) {
        return m.j().z(str, z);
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.d
    public void E(com.xunmeng.pinduoduo.arch.config.d dVar) {
        m.j().H(dVar);
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.d
    public void F(com.xunmeng.pinduoduo.arch.config.c cVar) {
        m.j().I(cVar);
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.d
    public void G(com.xunmeng.pinduoduo.arch.config.c cVar) {
        m.j().J(cVar);
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.d
    public String H() {
        return m.j().Q();
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.a
    public boolean s(String str, boolean z) {
        return m.j().x(str, z);
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.d
    public boolean v(String str, boolean z, com.xunmeng.pinduoduo.arch.config.e eVar) {
        return m.j().m(str, z, eVar);
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.d
    public String y(String str, String str2) {
        return m.j().t(str, str2);
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.d
    public void z(com.xunmeng.pinduoduo.arch.config.d dVar) {
        m.j().G(dVar);
    }
}
