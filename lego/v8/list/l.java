package com.xunmeng.pinduoduo.lego.v8.list;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.android.vlayout.VirtualLayoutManager;
import com.alibaba.android.vlayout.a.g;
import com.alibaba.android.vlayout.a.o;
import com.alibaba.android.vlayout.b;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.lego.a.a;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    protected RecyclerView f16920a;
    VirtualLayoutManager b;
    public m c;
    o d;
    public com.xunmeng.pinduoduo.lego.v8.core.c e;
    protected n f = new n();
    private Map<String, k> D = new HashMap();
    protected List<Node> g = new ArrayList();

    private String E(Parser.Node node) {
        Parser.Node node2;
        List<Parser.Node> list = node.r;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i += 2) {
                Parser.Node node3 = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
                if (node3 != null && com.xunmeng.pinduoduo.aop_defensor.l.R("__sid__", node3.toString()) && (node2 = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i + 1)) != null) {
                    if (node2.t == 4) {
                        return String.valueOf(node2.toInt());
                    }
                    if (node2.t == 2) {
                        return node2.getString();
                    }
                }
            }
        }
        return null;
    }

    public k A(int i) {
        return this.c.t(i);
    }

    public List<String> B() {
        return this.c.u();
    }

    public int C(int i, int i2) {
        if (i < 0) {
            com.xunmeng.pinduoduo.lego.log.d.b("getTotalPosition", "sectionIndex非法，值为:" + i);
        }
        if (i >= this.c.k()) {
            com.xunmeng.pinduoduo.lego.log.d.b("getTotalPosition", "sectionIndex:" + i + ", list的section个数:" + this.c.k() + ", 超过list的section个数了");
            return -1;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            i3 += this.c.o(i4).getItemCount();
        }
        return i3 + i2;
    }

    public void h() {
        o oVar = this.d;
        if (oVar != null) {
            oVar.f();
        }
    }

    public void i(RecyclerView recyclerView) {
        this.f16920a = recyclerView;
        VirtualLayoutManager virtualLayoutManager = new VirtualLayoutManager(recyclerView.getContext());
        this.b = virtualLayoutManager;
        recyclerView.setLayoutManager(virtualLayoutManager);
        recyclerView.setItemAnimator(null);
        recyclerView.setOverScrollMode(2);
        RecyclerView.j jVar = new RecyclerView.j();
        recyclerView.setRecycledViewPool(jVar);
        for (int i = 0; i < 30; i++) {
            jVar.c(i, 10);
        }
        m mVar = new m(this.b, true);
        this.c = mVar;
        recyclerView.setAdapter(mVar);
        o oVar = new o();
        this.d = oVar;
        oVar.l(this.f16920a);
    }

    public void m(boolean z) {
        o oVar = this.d;
        if (oVar != null) {
            oVar.h();
            this.d.k(z);
            this.d.s();
        }
    }

    public void p(Node node) {
        this.g.add(node);
        int k = this.c.k();
        if (this.d.n()) {
            k--;
        }
        this.c.f(k, n(node, k));
        this.c.notifyDataSetChanged();
    }

    public void q(int i, Node node) {
        int i2;
        int i3;
        if (i > com.xunmeng.pinduoduo.aop_defensor.l.u(this.g)) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.u(this.g);
        } else {
            i2 = i;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.C(this.g, i2, node);
        int k = this.c.k();
        if (this.d.n() && i > k - 1) {
            i = i3;
        }
        this.c.f(i, n(node, i2));
        this.c.notifyDataSetChanged();
    }

    public void r(int i, Node node) {
        int k = this.c.k();
        if ((this.d.n() && i > k - 2) || i > k - 1) {
            return;
        }
        this.g.remove(i);
        com.xunmeng.pinduoduo.aop_defensor.l.C(this.g, i, node);
        this.c.g(i);
        this.c.f(i, n(node, i));
        this.c.notifyDataSetChanged();
    }

    public void s(int i) {
        int k = this.c.k();
        if ((this.d.n() && i > k - 2) || i > k - 1) {
            return;
        }
        this.g.remove(i);
        this.c.g(i);
        this.c.notifyDataSetChanged();
    }

    public Node t(int i) {
        if (i >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.g)) {
            return null;
        }
        return (Node) com.xunmeng.pinduoduo.aop_defensor.l.y(this.g, i);
    }

    public void u(com.xunmeng.pinduoduo.lego.b bVar) {
        o oVar = this.d;
        if (oVar != null) {
            oVar.m(bVar);
        }
    }

    public void v() {
        o oVar = this.d;
        if (oVar != null) {
            oVar.h();
        }
    }

    public void w(String str) {
        o oVar = this.d;
        if (oVar != null) {
            oVar.i(str);
        }
    }

    public void x(int i) {
        o oVar = this.d;
        if (oVar != null) {
            oVar.j(i);
        }
    }

    public void y(int i) {
        o oVar = this.d;
        if (oVar != null) {
            oVar.g(i);
        }
    }

    public List<k> z(List<Integer> list) {
        return this.c.s(list);
    }

    public l(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        this.e = cVar;
    }

    public void l(List<Node> list, boolean z) {
        boolean j = j(list);
        if (list != null) {
            this.g.clear();
            this.g.addAll(list);
        }
        if (j) {
            k(list);
            this.c.notifyDataSetChanged();
            o oVar = this.d;
            if (oVar != null) {
                oVar.h();
                this.d.k(z);
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            this.c.d(arrayList);
            this.c.notifyDataSetChanged();
            return;
        }
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            arrayList.add(n((Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i), i));
        }
        if (this.d.n()) {
            arrayList.add(this.d);
        }
        this.c.d(arrayList);
        this.c.notifyDataSetChanged();
        o oVar2 = this.d;
        if (oVar2 != null) {
            oVar2.h();
            this.d.k(z);
        }
    }

    protected b.a n(Node node, int i) {
        Parser.Node q;
        com.alibaba.android.vlayout.a.b a2 = f.a(node.getOp(), node.getAttributeModel(), this.e);
        if (a2 instanceof com.alibaba.android.vlayout.a.g) {
            ((com.alibaba.android.vlayout.a.g) a2).E(new g.b() { // from class: com.xunmeng.pinduoduo.lego.v8.list.l.1
                @Override // com.alibaba.android.vlayout.a.g.b
                public int a(int i2) {
                    k t = l.this.c.t(i2);
                    if (t != null) {
                        return t.n();
                    }
                    return 1;
                }
            });
        }
        if ((a2 instanceof com.xunmeng.pinduoduo.lego.a.a) && node.getOp() != 19) {
            ((com.xunmeng.pinduoduo.lego.a.a) a2).z(new a.b() { // from class: com.xunmeng.pinduoduo.lego.v8.list.l.2
                @Override // com.xunmeng.pinduoduo.lego.a.a.b
                public int a(int i2) {
                    k t = l.this.c.t(i2);
                    if (t != null) {
                        return t.n();
                    }
                    return 1;
                }
            });
        }
        if ((a2 instanceof com.xunmeng.pinduoduo.lego.a.d) && node.getAttributeModel().bJ != null) {
            final Parser.Node node2 = node.getAttributeModel().bJ;
            ((com.xunmeng.pinduoduo.lego.a.d) a2).C(new o.a() { // from class: com.xunmeng.pinduoduo.lego.v8.list.l.3
                @Override // com.alibaba.android.vlayout.a.o.a
                public void a(int i2, View view) {
                    try {
                        l.this.e.cf().q(node2, new Parser.Node(true));
                    } catch (Exception e) {
                        ThrowableExtension.printStackTrace(e);
                    }
                }

                @Override // com.alibaba.android.vlayout.a.o.a
                public void b(int i2, View view) {
                    try {
                        l.this.e.cf().q(node2, new Parser.Node(false));
                    } catch (Exception e) {
                        ThrowableExtension.printStackTrace(e);
                    }
                }
            });
        }
        String str = node.getAttributeModel().bD;
        j jVar = new j(a2, this.e, this.f, this.f16920a, i);
        ArrayList arrayList = new ArrayList();
        if (node.getAttributeModel().Y != null) {
            List<Parser.Node> list = node.getAttributeModel().Z.q;
            Parser.Node node3 = node.getAttributeModel().Y;
            if (list != null) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V.hasNext()) {
                    Object next = V.next();
                    String E = E((Parser.Node) next);
                    if (!TextUtils.isEmpty(E) && com.xunmeng.pinduoduo.aop_defensor.l.h(this.D, E) != null) {
                        arrayList.add((k) com.xunmeng.pinduoduo.aop_defensor.l.h(this.D, E));
                    } else {
                        k kVar = new k();
                        try {
                            q = this.e.cf().q(node3, (Parser.Node) next);
                        } catch (Exception e) {
                            com.xunmeng.pinduoduo.lego.v8.core.a bz = this.e.bz();
                            com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.e;
                            Context bI = cVar.bI();
                            bz.f(cVar, bI, 1004, "render Cell node fail:" + com.xunmeng.pinduoduo.aop_defensor.l.s(e));
                            ThrowableExtension.printStackTrace(e);
                        }
                        if (q.l instanceof Node) {
                            Node node4 = (Node) q.l;
                            kVar.e(node4);
                            kVar.c(node4.getAttributeModel().bC);
                            kVar.k(node4.getAttributeModel().bR);
                            kVar.m(node4.getAttributeModel().cT);
                            kVar.g(str);
                            if (node4.getAttributeModel().bO > 0) {
                                kVar.o(node4.getAttributeModel().bO);
                            }
                            arrayList.add(kVar);
                            if (!TextUtils.isEmpty(E)) {
                                com.xunmeng.pinduoduo.aop_defensor.l.I(this.D, E, kVar);
                            }
                        } else {
                            throw com.xunmeng.el.v8.function.d.c("LegoV8Engine", "error parserNode when createAdapterFromSection: " + next);
                            break;
                        }
                    }
                }
            }
        } else {
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(node.getElements());
            while (V2.hasNext()) {
                k kVar2 = new k();
                o((Node) V2.next(), kVar2, str);
                arrayList.add(kVar2);
            }
        }
        jVar.h(arrayList);
        node.tag = jVar;
        return jVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void o(Node node, k kVar, String str) {
        kVar.e(node);
        kVar.c(node.getAttributeModel().bC);
        kVar.k(node.getAttributeModel().bR);
        kVar.m(node.getAttributeModel().cT);
        kVar.q(node.getAttributeModel().ar);
        kVar.g(str);
        if (node.getAttributeModel().bO > 0) {
            kVar.o(node.getAttributeModel().bO);
        }
    }

    protected boolean j(List<Node> list) {
        return false;
    }

    protected void k(List<Node> list) {
    }
}
