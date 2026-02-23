package com.xunmeng.pinduoduo.lego.v8.list.recycler;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.lego.v8.list.k;
import com.xunmeng.pinduoduo.lego.v8.node.Node;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c extends k {
    public boolean r = false;
    private Parser.Node v;
    private int w;
    private com.xunmeng.pinduoduo.lego.v8.core.c x;

    private void y() {
        if (this.f16919a == null) {
            this.f16919a = z(this.x);
            if (this.f16919a != null) {
                c(this.f16919a.getAttributeModel().bC);
                k(this.f16919a.getAttributeModel().bR);
                m(this.f16919a.getAttributeModel().cT);
                q(this.f16919a.getAttributeModel().ar);
                if (this.f16919a.getAttributeModel().bO > 0) {
                    o(this.f16919a.getAttributeModel().bO);
                }
            }
        }
    }

    private Node z(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        try {
            Parser.Node q = cVar.cf().q(this.v, new Parser.Node(this.w));
            if (q == null || !(q.l instanceof Node)) {
                return null;
            }
            return (Node) q.l;
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            return null;
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.k
    public String b() {
        if (this.r) {
            this.f16919a = null;
        }
        y();
        return super.b();
    }

    public c(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        this.x = cVar;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.k
    public Node d() {
        y();
        return super.d();
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.k
    public Parser.Node j() {
        y();
        return super.j();
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.k
    public Parser.Node l() {
        y();
        return super.l();
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.k
    public int n() {
        y();
        return super.n();
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.k
    public String p() {
        y();
        return super.p();
    }

    public void s(int i) {
        this.w = i;
    }

    public void t(Parser.Node node) {
        this.v = node;
    }

    public void u(boolean z) {
        this.r = z;
    }
}
