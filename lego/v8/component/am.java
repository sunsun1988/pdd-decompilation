package com.xunmeng.pinduoduo.lego.v8.component;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.alibaba.android.vlayout.VirtualLayoutManager;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.lego.v8.component.a;
import com.xunmeng.pinduoduo.lego.v8.list.LegoPtrHeader;
import com.xunmeng.pinduoduo.lego.v8.list.LegoV8ListView;
import com.xunmeng.pinduoduo.lego.v8.list.s;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.pddplaycontrol.data.LivePlayUrlEntity;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class am extends com.xunmeng.pinduoduo.lego.v8.component.a<LegoV8ListView> implements com.xunmeng.pinduoduo.lego.v8.list.s, com.xunmeng.pinduoduo.lego.v8.list.t {
    static a.b g = new a.b("list", 18);
    RecyclerView.OnScrollListener b;
    RecyclerView.OnScrollListener c;
    RecyclerView.OnScrollListener d;
    List<Node> e;
    final boolean f;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a implements a.InterfaceC0700a {
        @Override // com.xunmeng.pinduoduo.lego.v8.component.a.InterfaceC0700a
        /* renamed from: a */
        public am b(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
            return new am(cVar, node);
        }
    }

    private void A(final Parser.Node node) {
        if (this.d != null) {
            ((LegoV8ListView) this.mView).p(this.d);
        }
        this.d = new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.lego.v8.component.am.5
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                try {
                    am.this.legoContext.cf().q(node, new Parser.Node(i));
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
        };
        ((LegoV8ListView) this.mView).o(this.d);
    }

    private void B() {
        ((LegoV8ListView) this.mView).p(this.b);
        this.b = null;
    }

    private void C() {
        ((LegoV8ListView) this.mView).p(this.c);
        this.c = null;
    }

    private void D() {
        ((LegoV8ListView) this.mView).p(this.d);
        this.d = null;
    }

    private void y(final Parser.Node node) {
        if (this.b != null) {
            ((LegoV8ListView) this.mView).p(this.b);
        }
        this.b = new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.lego.v8.component.am.3
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                int i3;
                super.onScrolled(recyclerView, i, i2);
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if (layoutManager instanceof VirtualLayoutManager) {
                    i3 = ((VirtualLayoutManager) layoutManager).F();
                } else {
                    i3 = 0;
                }
                if (am.this.legoContext.da() && am.this.legoContext.aw()) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        float f = i3;
                        jSONObject.put(LivePlayUrlEntity.PLUS_SIGN, com.xunmeng.pinduoduo.lego.v8.utils.b.z(am.this.legoContext, f, am.this.legoContext.dc()));
                        jSONObject.put("y", com.xunmeng.pinduoduo.lego.v8.utils.b.z(am.this.legoContext, f, am.this.legoContext.dc()));
                        jSONObject.put("dx", com.xunmeng.pinduoduo.lego.v8.utils.b.z(am.this.legoContext, i, am.this.legoContext.dc()));
                        jSONObject.put("dy", com.xunmeng.pinduoduo.lego.v8.utils.b.z(am.this.legoContext, i2, am.this.legoContext.dc()));
                        am.this.legoContext.cf().k(node, jSONObject);
                        return;
                    } catch (Exception e) {
                        ThrowableExtension.printStackTrace(e);
                        return;
                    }
                }
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    float f2 = i3;
                    jSONObject2.put(LivePlayUrlEntity.PLUS_SIGN, com.xunmeng.pinduoduo.lego.v8.utils.b.w(am.this.legoContext, f2));
                    jSONObject2.put("y", com.xunmeng.pinduoduo.lego.v8.utils.b.w(am.this.legoContext, f2));
                    jSONObject2.put("dx", com.xunmeng.pinduoduo.lego.v8.utils.b.w(am.this.legoContext, i));
                    jSONObject2.put("dy", com.xunmeng.pinduoduo.lego.v8.utils.b.w(am.this.legoContext, i2));
                    am.this.legoContext.cf().k(node, jSONObject2);
                } catch (Exception e2) {
                    ThrowableExtension.printStackTrace(e2);
                }
            }
        };
        ((LegoV8ListView) this.mView).o(this.b);
    }

    private void z(final Parser.Node node) {
        if (this.c != null) {
            ((LegoV8ListView) this.mView).p(this.c);
        }
        this.c = new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.lego.v8.component.am.4
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                int i3;
                int i4;
                super.onScrolled(recyclerView, i, i2);
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if (layoutManager instanceof VirtualLayoutManager) {
                    i4 = ((VirtualLayoutManager) layoutManager).findFirstVisibleItemPosition();
                    View findViewByPosition = layoutManager.findViewByPosition(i4);
                    if (findViewByPosition != null) {
                        i3 = findViewByPosition.getTop();
                    } else {
                        am.this.legoContext.bw().e("PListComponent", "onScrollPosition: firstVisibleChildView is null");
                        i3 = 0;
                    }
                } else {
                    com.xunmeng.pinduoduo.lego.v8.utils.d bw = am.this.legoContext.bw();
                    bw.e("PListComponent", "onScrollPosition: layoutManager is not VirtualLayoutManager, is " + layoutManager);
                    i3 = 0;
                    i4 = 0;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("position", i4);
                    jSONObject.put("offsetY", com.xunmeng.pinduoduo.lego.v8.utils.b.z(am.this.legoContext, i3, am.this.legoContext.dc()));
                    jSONObject.put("offsetX", 0);
                    am.this.legoContext.cf().k(node, jSONObject);
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
        };
        ((LegoV8ListView) this.mView).o(this.c);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public View getTouchHostView() {
        return ((LegoV8ListView) this.mView).getListView();
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.s
    public List<s.a> getVisibleCells() {
        return ((LegoV8ListView) this.mView).getVisibleCells();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    /* renamed from: j */
    public LegoV8ListView createView(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        LegoV8ListView legoV8ListView = new LegoV8ListView(cVar.bI());
        legoV8ListView.e(cVar, node);
        return legoV8ListView;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.s
    public void l(int i, boolean z) {
        ((LegoV8ListView) this.mView).l(i, z);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.s
    public void m(String str, boolean z, int i) {
        ((LegoV8ListView) this.mView).m(str, z, i);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.s
    public void n(s.a aVar, boolean z, int i) {
        ((LegoV8ListView) this.mView).n(aVar, z, i);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.t
    public void o() {
        if (this.attr != null) {
            try {
                this.legoContext.cf().q(this.attr.O, null);
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        this.legoContext.bl().w();
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.t
    public boolean p() {
        if (this.attr != null && this.attr.fO.d(36) && this.attr.O != null && this.attr.O.t != 7) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.t
    public void q() {
        if (this.attr != null && this.attr.bv != null) {
            try {
                this.legoContext.cf().q(this.attr.bv, null);
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.t
    public void r(String str) {
        JSONObject jSONObject;
        if (this.attr != null && this.attr.by != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                if (jSONObject2.has("__params")) {
                    jSONObject = jSONObject2.getJSONObject("__params");
                } else {
                    jSONObject = new JSONObject();
                }
                jSONObject.put("sectionId", str);
                jSONObject2.put("__params", jSONObject);
                this.legoContext.cf().k(this.attr.by, jSONObject2);
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.t
    public boolean s() {
        if (this.attr != null && this.attr.fO.d(124)) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.s
    public void t(Node node) {
        ((LegoV8ListView) this.mView).t(node);
        this.attr.f16929a.add(node);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.s
    public void u(int i, Node node) {
        ((LegoV8ListView) this.mView).u(i, node);
        List<Node> list = this.attr.f16929a;
        if (i > com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.C(list, i, node);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.s
    public void v(int i, Node node) {
        ((LegoV8ListView) this.mView).v(i, node);
        List<Node> list = this.attr.f16929a;
        if (i >= com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
            return;
        }
        list.remove(i);
        com.xunmeng.pinduoduo.aop_defensor.l.C(list, i, node);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.s
    public void w(int i) {
        ((LegoV8ListView) this.mView).w(i);
        List<Node> list = this.attr.f16929a;
        if (i >= com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
            return;
        }
        list.remove(i);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.s
    public Node x(int i) {
        return ((LegoV8ListView) this.mView).x(i);
    }

    public am(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        super(cVar, node);
        ((LegoV8ListView) this.mView).setListEventListener(this);
        this.f = false;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public void applyAttribute(final com.xunmeng.pinduoduo.lego.v8.parser.a aVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar) {
        super.applyAttribute(aVar, acVar);
        if (aVar == null) {
            return;
        }
        int[] f = acVar.f();
        int length = f.length;
        boolean z = false;
        for (int i = 0; i < length; i++) {
            int b = com.xunmeng.pinduoduo.aop_defensor.l.b(f, i);
            boolean z2 = true;
            if (b != 37) {
                if (b != 118) {
                    if (b != 120) {
                        if (b != 125) {
                            if (b != 171) {
                                if (b != 301) {
                                    if (b != 323) {
                                        if (b != 336) {
                                            if (b != 346) {
                                                if (b != 61) {
                                                    if (b != 62) {
                                                        if (b != 115) {
                                                            if (b != 116) {
                                                                if (b != 122) {
                                                                    if (b != 123) {
                                                                        if (b != 327) {
                                                                            if (b == 328) {
                                                                                ((LegoV8ListView) this.mView).setCanScrollVertically(aVar.ft);
                                                                            }
                                                                        } else {
                                                                            final Parser.Node node = aVar.fs;
                                                                            ((LegoV8ListView) this.mView).setPositionChangeListener(new LegoPtrHeader.a() { // from class: com.xunmeng.pinduoduo.lego.v8.component.am.2
                                                                                @Override // com.xunmeng.pinduoduo.lego.v8.list.LegoPtrHeader.a
                                                                                public void c(int i2) {
                                                                                    if (node != null) {
                                                                                        double z3 = com.xunmeng.pinduoduo.lego.v8.utils.b.z(am.this.legoContext, i2, am.this.legoContext.dc());
                                                                                        JSONObject jSONObject = new JSONObject();
                                                                                        try {
                                                                                            jSONObject.put("height", z3);
                                                                                            com.xunmeng.el.v8.core.a cf = am.this.legoContext.cf();
                                                                                            if (cf != null) {
                                                                                                cf.k(node, jSONObject);
                                                                                            }
                                                                                        } catch (Exception e) {
                                                                                            ThrowableExtension.printStackTrace(e);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            });
                                                                        }
                                                                    } else {
                                                                        ((LegoV8ListView) this.mView).setFootTips(aVar.bx);
                                                                    }
                                                                } else {
                                                                    ((LegoV8ListView) this.mView).setTopViewOffset(aVar.bw);
                                                                }
                                                            } else {
                                                                ((LegoV8ListView) this.mView).setLoadMoreOffset(aVar.bq);
                                                            }
                                                        } else {
                                                            ((LegoV8ListView) this.mView).setShowScrollBar(aVar.bp);
                                                        }
                                                    } else {
                                                        z = true;
                                                    }
                                                } else {
                                                    ((LegoV8ListView) this.mView).setLoadMore(new com.xunmeng.pinduoduo.lego.b() { // from class: com.xunmeng.pinduoduo.lego.v8.component.am.1
                                                        @Override // com.xunmeng.pinduoduo.lego.b
                                                        public void a() {
                                                            try {
                                                                am.this.legoContext.cf().q(aVar.an, null);
                                                            } catch (Exception e) {
                                                                ThrowableExtension.printStackTrace(e);
                                                            }
                                                        }
                                                    });
                                                }
                                            } else {
                                                ((LegoV8ListView) this.mView).setLoadMoreColor(aVar.fL);
                                            }
                                        } else {
                                            z(aVar.fB);
                                        }
                                    } else {
                                        LegoV8ListView legoV8ListView = (LegoV8ListView) this.mView;
                                        if (aVar.fo != 1) {
                                            z2 = false;
                                        }
                                        legoV8ListView.setUseNewTrack(z2);
                                    }
                                } else {
                                    ((LegoV8ListView) this.mView).setPageEnable(aVar.eS);
                                }
                            } else if (this.f && !acVar.d(328)) {
                                ((LegoV8ListView) this.mView).setCanScrollVertically(aVar.ct);
                            }
                        } else {
                            this.legoContext.bE(this);
                        }
                    } else {
                        ((LegoV8ListView) this.mView).setShowTopButton(aVar.bu);
                    }
                } else {
                    A(aVar.bs);
                }
            } else {
                y(aVar.P);
            }
        }
        if (this.e != aVar.f16929a) {
            ((LegoV8ListView) this.mView).q(aVar.f16929a, aVar.ao);
            this.e = aVar.f16929a;
        } else if (z) {
            ((LegoV8ListView) this.mView).r(aVar.ao);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public void clearAttribute(com.xunmeng.pinduoduo.lego.v8.parser.ac acVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar2) {
        super.clearAttribute(acVar, acVar2);
        int[] f = acVar.f();
        int length = f.length;
        boolean z = false;
        for (int i = 0; i < length; i++) {
            int b = com.xunmeng.pinduoduo.aop_defensor.l.b(f, i);
            if (b != 37) {
                if (b != 118) {
                    if (b != 120) {
                        if (b != 125) {
                            if (b != 171) {
                                if (b != 323) {
                                    if (b != 336) {
                                        if (b != 346) {
                                            if (b != 61) {
                                                if (b != 62) {
                                                    if (b != 115) {
                                                        if (b != 116) {
                                                            if (b != 122) {
                                                                if (b != 123) {
                                                                    if (b != 327) {
                                                                        if (b == 328) {
                                                                            ((LegoV8ListView) this.mView).setCanScrollVertically(true);
                                                                        }
                                                                    } else {
                                                                        ((LegoV8ListView) this.mView).setPositionChangeListener(null);
                                                                    }
                                                                } else {
                                                                    ((LegoV8ListView) this.mView).setFootTips(null);
                                                                }
                                                            } else {
                                                                ((LegoV8ListView) this.mView).setTopViewOffset(0);
                                                            }
                                                        } else {
                                                            ((LegoV8ListView) this.mView).setLoadMoreOffset(4);
                                                        }
                                                    } else {
                                                        ((LegoV8ListView) this.mView).setShowScrollBar(false);
                                                    }
                                                } else {
                                                    z = true;
                                                }
                                            } else {
                                                ((LegoV8ListView) this.mView).setLoadMore(null);
                                            }
                                        } else {
                                            ((LegoV8ListView) this.mView).setLoadMoreColor(0);
                                        }
                                    } else {
                                        C();
                                    }
                                } else {
                                    ((LegoV8ListView) this.mView).setUseNewTrack(false);
                                }
                            } else if (this.f) {
                                ((LegoV8ListView) this.mView).setCanScrollVertically(true);
                            }
                        } else {
                            this.legoContext.bF();
                        }
                    } else {
                        ((LegoV8ListView) this.mView).setShowTopButton(true);
                    }
                } else {
                    D();
                }
            } else {
                B();
            }
        }
        if (z) {
            ((LegoV8ListView) this.mView).r(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public void finish() {
        super.finish();
        ((LegoV8ListView) this.mView).j();
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.s
    public void i(int i, int i2, boolean z, float f) {
        getView().i(i, i2, z, f);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    protected a.b getNodeDescription() {
        return g;
    }
}
