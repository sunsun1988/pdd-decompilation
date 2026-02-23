package com.xunmeng.pinduoduo.lego.v8.list.recycler;

import android.text.TextUtils;
import android.view.View;
import com.alibaba.android.vlayout.a.g;
import com.alibaba.android.vlayout.a.o;
import com.alibaba.android.vlayout.b;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.lego.a.a;
import com.xunmeng.pinduoduo.lego.v8.list.f;
import com.xunmeng.pinduoduo.lego.v8.list.k;
import com.xunmeng.pinduoduo.lego.v8.list.l;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends l {
    private boolean I;

    @Override // com.xunmeng.pinduoduo.lego.v8.list.l
    protected void k(List<Node> list) {
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            b.a o = this.c.o(i);
            Node node = (Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
            String str = node.getAttributeModel().bD;
            Parser.Node node2 = node.getAttributeModel().eo;
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < node.getAttributeModel().en; i2++) {
                c cVar = new c(this.e);
                cVar.g(str);
                cVar.t(node2);
                cVar.s(i2);
                cVar.u(this.I);
                arrayList.add(cVar);
            }
            if (o instanceof a) {
                ((a) o).h(arrayList);
                node.tag = o;
                o.notifyDataSetChanged();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.l
    protected boolean j(List<Node> list) {
        if (this.g == null || com.xunmeng.pinduoduo.aop_defensor.l.u(this.g) == 0 || list == null || com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 0 || com.xunmeng.pinduoduo.aop_defensor.l.u(this.g) != com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
            return false;
        }
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            String str = ((Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).getAttributeModel().bD;
            String str2 = ((Node) com.xunmeng.pinduoduo.aop_defensor.l.y(this.g, i)).getAttributeModel().bD;
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !com.xunmeng.pinduoduo.aop_defensor.l.R(str, str2)) {
                return false;
            }
        }
        return true;
    }

    public b(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        super(cVar);
        this.I = false;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.l
    protected b.a n(Node node, int i) {
        com.alibaba.android.vlayout.a.b a2 = f.a(node.getOp(), node.getAttributeModel(), this.e);
        if (a2 instanceof g) {
            ((g) a2).E(new g.b() { // from class: com.xunmeng.pinduoduo.lego.v8.list.recycler.b.1
                @Override // com.alibaba.android.vlayout.a.g.b
                public int a(int i2) {
                    k t = b.this.c.t(i2);
                    if (t != null) {
                        return t.n();
                    }
                    return 1;
                }
            });
        }
        if ((a2 instanceof com.xunmeng.pinduoduo.lego.a.a) && node.getOp() != 19) {
            ((com.xunmeng.pinduoduo.lego.a.a) a2).z(new a.b() { // from class: com.xunmeng.pinduoduo.lego.v8.list.recycler.b.2
                @Override // com.xunmeng.pinduoduo.lego.a.a.b
                public int a(int i2) {
                    k t = b.this.c.t(i2);
                    if (t != null) {
                        return t.n();
                    }
                    return 1;
                }
            });
        }
        if ((a2 instanceof com.xunmeng.pinduoduo.lego.a.d) && node.getAttributeModel().bJ != null) {
            final Parser.Node node2 = node.getAttributeModel().bJ;
            ((com.xunmeng.pinduoduo.lego.a.d) a2).C(new o.a() { // from class: com.xunmeng.pinduoduo.lego.v8.list.recycler.b.3
                @Override // com.alibaba.android.vlayout.a.o.a
                public void a(int i2, View view) {
                    try {
                        b.this.e.cf().q(node2, new Parser.Node(true));
                    } catch (Exception e) {
                        ThrowableExtension.printStackTrace(e);
                    }
                }

                @Override // com.alibaba.android.vlayout.a.o.a
                public void b(int i2, View view) {
                    try {
                        b.this.e.cf().q(node2, new Parser.Node(false));
                    } catch (Exception e) {
                        ThrowableExtension.printStackTrace(e);
                    }
                }
            });
        }
        String str = node.getAttributeModel().bD;
        a aVar = new a(a2, this.e, this.f, this.f16920a, i);
        aVar.p(this.I);
        Parser.Node node3 = node.getAttributeModel().eo;
        ArrayList arrayList = new ArrayList();
        if (node3 != null) {
            for (int i2 = 0; i2 < node.getAttributeModel().en; i2++) {
                c cVar = new c(this.e);
                cVar.g(str);
                cVar.t(node3);
                cVar.s(i2);
                cVar.u(this.I);
                arrayList.add(cVar);
            }
        } else {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(node.getElements());
            while (V.hasNext()) {
                c cVar2 = new c(this.e);
                o((Node) V.next(), cVar2, str);
                arrayList.add(cVar2);
            }
        }
        aVar.h(arrayList);
        node.tag = aVar;
        return aVar;
    }

    public void D(boolean z) {
        this.I = z;
    }
}
