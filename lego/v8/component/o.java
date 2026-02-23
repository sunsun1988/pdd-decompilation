package com.xunmeng.pinduoduo.lego.v8.component;

import android.app.Application;
import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.a.a;
import android.view.View;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.lego.v8.component.a;
import com.xunmeng.pinduoduo.lego.v8.list.LegoV8HListView;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.pddplaycontrol.data.LivePlayUrlEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class o extends com.xunmeng.pinduoduo.lego.v8.component.a<LegoV8HListView> {
    static a.b g = new a.b("horizontal-list", 331);
    RecyclerView.OnScrollListener b;
    RecyclerView.OnScrollListener c;
    RecyclerView.OnScrollListener d;
    List<Node> e;
    public Parser.Node f;
    private android.support.v7.widget.a.a o;
    private final Set<RecyclerView.OnScrollListener> p;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a implements a.InterfaceC0700a {
        @Override // com.xunmeng.pinduoduo.lego.v8.component.a.InterfaceC0700a
        /* renamed from: a */
        public o b(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
            return new o(cVar, node);
        }
    }

    private android.support.v7.widget.a.a q() {
        if (this.o == null) {
            this.o = new android.support.v7.widget.a.a(new a.AbstractC0051a() { // from class: com.xunmeng.pinduoduo.lego.v8.component.o.1
                @Override // android.support.v7.widget.a.a.AbstractC0051a
                public int d(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
                    int i;
                    if (o.this.f != null) {
                        try {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(new Parser.Node(viewHolder.getAdapterPosition()));
                            if (o.this.legoContext.cf().s(o.this.f.getHashMap().get(new Parser.Node("canDrag")), arrayList).toBool()) {
                                i = 15;
                            } else {
                                i = 0;
                            }
                            return b(i, 0);
                        } catch (Exception e) {
                            ThrowableExtension.printStackTrace(e);
                            com.xunmeng.pinduoduo.lego.log.d.d("HListComponent", "ItemTouchHelper.getMovementFlags fail", e);
                            com.xunmeng.pinduoduo.lego.v8.core.a bz = o.this.legoContext.bz();
                            com.xunmeng.pinduoduo.lego.v8.core.c cVar = o.this.legoContext;
                            Context bI = o.this.legoContext.bI();
                            bz.f(cVar, bI, 1002, "ItemTouchHelper.getMovementFlags fail: " + com.xunmeng.pinduoduo.aop_defensor.l.s(e));
                        }
                    }
                    return 0;
                }

                @Override // android.support.v7.widget.a.a.AbstractC0051a
                public boolean i(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
                    if (o.this.f != null) {
                        int adapterPosition = viewHolder.getAdapterPosition();
                        int adapterPosition2 = viewHolder2.getAdapterPosition();
                        try {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(new Parser.Node(adapterPosition));
                            arrayList.add(new Parser.Node(adapterPosition2));
                            if (o.this.legoContext.cf().s(o.this.f.getHashMap().get(new Parser.Node("onDrag")), arrayList).toBool()) {
                                if (adapterPosition < adapterPosition2) {
                                    int i = adapterPosition;
                                    while (i < adapterPosition2) {
                                        int i2 = i + 1;
                                        Collections.swap(((LegoV8HListView) o.this.mView).getCells(), i, i2);
                                        Collections.swap(o.this.e, i, i2);
                                        i = i2;
                                    }
                                } else {
                                    for (int i3 = adapterPosition; i3 > adapterPosition2; i3--) {
                                        int i4 = i3 - 1;
                                        Collections.swap(((LegoV8HListView) o.this.mView).getCells(), i3, i4);
                                        Collections.swap(o.this.e, i3, i4);
                                    }
                                }
                                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                                if (adapter != null) {
                                    adapter.notifyItemMoved(adapterPosition, adapterPosition2);
                                    return true;
                                }
                                return true;
                            }
                            return false;
                        } catch (Exception e) {
                            ThrowableExtension.printStackTrace(e);
                            com.xunmeng.pinduoduo.lego.log.d.d("HListComponent", "ItemTouchHelper.onMove fail", e);
                            o.this.legoContext.bz().f(o.this.legoContext, o.this.legoContext.bI(), 1002, "ItemTouchHelper.onMove fail: " + com.xunmeng.pinduoduo.aop_defensor.l.s(e));
                            return false;
                        }
                    }
                    return false;
                }

                @Override // android.support.v7.widget.a.a.AbstractC0051a
                public void s(RecyclerView.ViewHolder viewHolder, int i) {
                    Parser.Node undefinedNode;
                    super.s(viewHolder, i);
                    if (o.this.f != null && o.this.f.getHashMap() != null && com.xunmeng.pinduoduo.aop_defensor.l.L(o.this.f.getHashMap(), new Parser.Node("beginDrag")) != null && i == 2) {
                        try {
                            ArrayList arrayList = new ArrayList();
                            if (viewHolder != null) {
                                undefinedNode = new Parser.Node(viewHolder.getAdapterPosition());
                            } else {
                                undefinedNode = Parser.Node.undefinedNode();
                            }
                            arrayList.add(undefinedNode);
                            o.this.legoContext.cf().s(o.this.f.getHashMap().get(new Parser.Node("beginDrag")), arrayList);
                        } catch (Exception e) {
                            ThrowableExtension.printStackTrace(e);
                            com.xunmeng.pinduoduo.lego.log.d.d("HListComponent", "ItemTouchHelper.onSelectedChanged fail", e);
                            com.xunmeng.pinduoduo.lego.v8.core.a bz = o.this.legoContext.bz();
                            com.xunmeng.pinduoduo.lego.v8.core.c cVar = o.this.legoContext;
                            Context bI = o.this.legoContext.bI();
                            bz.f(cVar, bI, 1002, "ItemTouchHelper.onSelectedChanged fail: " + com.xunmeng.pinduoduo.aop_defensor.l.s(e));
                        }
                    }
                }

                @Override // android.support.v7.widget.a.a.AbstractC0051a
                public void w(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
                    super.w(recyclerView, viewHolder);
                    RecyclerView.Adapter adapter = recyclerView.getAdapter();
                    if (adapter != null) {
                        adapter.notifyDataSetChanged();
                    }
                    if (o.this.f != null && o.this.f.getHashMap() != null && com.xunmeng.pinduoduo.aop_defensor.l.L(o.this.f.getHashMap(), new Parser.Node("endDrag")) != null) {
                        try {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(new Parser.Node(viewHolder.getAdapterPosition()));
                            o.this.legoContext.cf().s(o.this.f.getHashMap().get(new Parser.Node("endDrag")), arrayList);
                        } catch (Exception e) {
                            ThrowableExtension.printStackTrace(e);
                            com.xunmeng.pinduoduo.lego.log.d.d("HListComponent", "ItemTouchHelper.clearView fail", e);
                            com.xunmeng.pinduoduo.lego.v8.core.a bz = o.this.legoContext.bz();
                            com.xunmeng.pinduoduo.lego.v8.core.c cVar = o.this.legoContext;
                            Context bI = o.this.legoContext.bI();
                            bz.f(cVar, bI, 1002, "ItemTouchHelper.clearView fail: " + com.xunmeng.pinduoduo.aop_defensor.l.s(e));
                        }
                    }
                }

                @Override // android.support.v7.widget.a.a.AbstractC0051a
                public void r(RecyclerView.ViewHolder viewHolder, int i) {
                }
            });
        }
        return this.o;
    }

    private void r(final Parser.Node node) {
        this.b = new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.lego.v8.component.o.2
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                double v;
                double v2;
                double v3;
                double v4;
                super.onScrolled(recyclerView, i, i2);
                boolean z = recyclerView.getLayoutManager() instanceof LinearLayoutManager;
                try {
                    JSONObject jSONObject = new JSONObject();
                    boolean Z = o.this.legoContext.cf().c.Z();
                    Application l = com.xunmeng.pinduoduo.lego.dependency.a.g().l();
                    if (Z) {
                        v = com.xunmeng.pinduoduo.lego.v8.utils.b.w(o.this.legoContext, ((LegoV8HListView) o.this.mView).computeHorizontalScrollOffset());
                    } else {
                        v = com.xunmeng.pinduoduo.lego.v8.utils.b.v(l, ((LegoV8HListView) o.this.mView).computeHorizontalScrollOffset());
                    }
                    jSONObject.put(LivePlayUrlEntity.PLUS_SIGN, v);
                    if (Z) {
                        v2 = com.xunmeng.pinduoduo.lego.v8.utils.b.w(o.this.legoContext, ((LegoV8HListView) o.this.mView).computeVerticalScrollOffset());
                    } else {
                        v2 = com.xunmeng.pinduoduo.lego.v8.utils.b.v(l, ((LegoV8HListView) o.this.mView).computeVerticalScrollOffset());
                    }
                    jSONObject.put("y", v2);
                    if (Z) {
                        v3 = com.xunmeng.pinduoduo.lego.v8.utils.b.w(o.this.legoContext, i);
                    } else {
                        v3 = com.xunmeng.pinduoduo.lego.v8.utils.b.v(l, i);
                    }
                    jSONObject.put("dx", v3);
                    if (Z) {
                        v4 = com.xunmeng.pinduoduo.lego.v8.utils.b.w(o.this.legoContext, i2);
                    } else {
                        v4 = com.xunmeng.pinduoduo.lego.v8.utils.b.v(l, i2);
                    }
                    jSONObject.put("dy", v4);
                    o.this.legoContext.cf().k(node, jSONObject);
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
        };
        for (RecyclerView.OnScrollListener onScrollListener : this.p) {
            ((LegoV8HListView) this.mView).c(onScrollListener);
        }
        this.p.clear();
        this.p.add(this.b);
        ((LegoV8HListView) this.mView).b(this.b);
    }

    private void s(final Parser.Node node) {
        this.c = new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.lego.v8.component.o.3
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                int i3;
                int i4;
                double v;
                super.onScrolled(recyclerView, i, i2);
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if (layoutManager instanceof LinearLayoutManager) {
                    i4 = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
                    View findViewByPosition = layoutManager.findViewByPosition(i4);
                    if (findViewByPosition != null) {
                        i3 = findViewByPosition.getLeft();
                    } else {
                        o.this.legoContext.bw().e("HListComponent", "onScrollPosition: firstVisibleChildView is null");
                        i3 = 0;
                    }
                } else {
                    com.xunmeng.pinduoduo.lego.v8.utils.d bw = o.this.legoContext.bw();
                    bw.e("HListComponent", "onScrollPosition: layoutManager is not LinearLayoutManager, is " + layoutManager);
                    i3 = 0;
                    i4 = 0;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    boolean Z = o.this.legoContext.cf().c.Z();
                    Application l = com.xunmeng.pinduoduo.lego.dependency.a.g().l();
                    jSONObject.put("position", i4);
                    if (Z) {
                        v = com.xunmeng.pinduoduo.lego.v8.utils.b.w(o.this.legoContext, i3);
                    } else {
                        v = com.xunmeng.pinduoduo.lego.v8.utils.b.v(l, i3);
                    }
                    jSONObject.put("offsetX", v);
                    jSONObject.put("offsetY", 0);
                    o.this.legoContext.cf().k(node, jSONObject);
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
        };
        ((LegoV8HListView) this.mView).b(this.c);
    }

    private void t(final Parser.Node node) {
        this.d = new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.lego.v8.component.o.4
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                try {
                    o.this.legoContext.cf().q(node, new Parser.Node(i));
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
        };
        ((LegoV8HListView) this.mView).b(this.d);
    }

    private void u() {
        ((LegoV8HListView) this.mView).c(this.b);
        this.b = null;
    }

    private void v() {
        ((LegoV8HListView) this.mView).c(this.c);
        this.c = null;
    }

    private void w() {
        ((LegoV8HListView) this.mView).c(this.d);
        this.d = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public View getTouchHostView() {
        return ((LegoV8HListView) this.mView).getListView();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0072 A[LOOP:1: B:20:0x0070->B:21:0x0072, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<com.xunmeng.pinduoduo.lego.v8.node.Node> i(int r11, int r12, java.util.List<com.xunmeng.pinduoduo.lego.v8.node.Node> r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.lego.v8.component.o.i(int, int, java.util.List, boolean):java.util.List");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    /* renamed from: j */
    public LegoV8HListView createView(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        LegoV8HListView legoV8HListView = new LegoV8HListView(cVar.bI());
        legoV8HListView.a(cVar, node);
        return legoV8HListView;
    }

    public void l(int i, boolean z) {
        ((LegoV8HListView) this.mView).d(i, z);
    }

    public void m(int i, int i2, boolean z, float f) {
        RecyclerView.LayoutManager layoutManager = ((LegoV8HListView) this.mView).getListView().getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            if (z) {
                com.xunmeng.pinduoduo.lego.v8.list.w I = com.xunmeng.pinduoduo.lego.v8.list.w.I(this.legoContext.bI(), i2, "HListComponent", f);
                I.u(i);
                layoutManager.startSmoothScroll(I);
                return;
            }
            ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i, i2);
            return;
        }
        com.xunmeng.pinduoduo.lego.v8.utils.d bw = this.legoContext.bw();
        bw.e("HListComponent", "scrollToPositionWithOffset: layoutManager is not LinearLayoutManager, is " + layoutManager);
    }

    public List<Integer> n() {
        return ((LegoV8HListView) this.mView).getVisibleCells();
    }

    public o(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        super(cVar, node);
        this.p = new HashSet();
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public void applyAttribute(com.xunmeng.pinduoduo.lego.v8.parser.a aVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar) {
        boolean z;
        boolean z2;
        super.applyAttribute(aVar, acVar);
        if (aVar == null) {
            return;
        }
        if (aVar.fW(272)) {
            ((LegoV8HListView) this.mView).setNested(aVar.eq);
        }
        if (aVar.fW(37)) {
            r(aVar.P);
        }
        if (aVar.fW(336)) {
            s(aVar.fB);
        }
        if (aVar.fW(298)) {
            this.f = aVar.eP;
            q().q(((LegoV8HListView) this.mView).getListView());
        }
        if (aVar.fW(118)) {
            t(aVar.bs);
        }
        boolean fW = aVar.fW(133);
        boolean z3 = false;
        if (aVar.fW(91)) {
            z = aVar.aR;
        } else {
            z = false;
        }
        if (this.e != aVar.f16929a) {
            LegoV8HListView legoV8HListView = (LegoV8HListView) this.mView;
            List<Node> list = aVar.f16929a;
            if (!fW && !z) {
                z2 = true;
            } else {
                z2 = false;
            }
            legoV8HListView.e(list, z2);
            this.e = aVar.f16929a;
        }
        if (fW) {
            l(-aVar.bH, false);
        }
        if (aVar.fW(323)) {
            LegoV8HListView legoV8HListView2 = (LegoV8HListView) this.mView;
            if (aVar.fo == 1) {
                z3 = true;
            }
            legoV8HListView2.setUseNewTrack(z3);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public void clearAttribute(com.xunmeng.pinduoduo.lego.v8.parser.ac acVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar2) {
        super.clearAttribute(acVar, acVar2);
        if (acVar.d(272)) {
            ((LegoV8HListView) this.mView).setNested(false);
        }
        if (acVar.d(37)) {
            u();
        }
        if (acVar.d(336)) {
            v();
        }
        if (acVar.d(298)) {
            this.f = null;
        }
        if (acVar.d(118)) {
            w();
        }
        if (acVar.d(323)) {
            ((LegoV8HListView) this.mView).setUseNewTrack(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    protected a.b getNodeDescription() {
        return g;
    }
}
