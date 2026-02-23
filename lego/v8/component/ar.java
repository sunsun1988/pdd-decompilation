package com.xunmeng.pinduoduo.lego.v8.component;

import android.app.Application;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.lego.v8.component.a;
import com.xunmeng.pinduoduo.lego.v8.list.LegoV8RecylerHListView;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.pddplaycontrol.data.LivePlayUrlEntity;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ar extends com.xunmeng.pinduoduo.lego.v8.component.a<LegoV8RecylerHListView> {
    static a.b e = new a.b("recyler-horizontal-list", 336);
    RecyclerView.OnScrollListener b;
    RecyclerView.OnScrollListener c;
    RecyclerView.OnScrollListener d;
    private final Set<RecyclerView.OnScrollListener> n;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a implements a.InterfaceC0700a {
        @Override // com.xunmeng.pinduoduo.lego.v8.component.a.InterfaceC0700a
        /* renamed from: a */
        public ar b(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
            return new ar(cVar, node);
        }
    }

    private void o(final Parser.Node node) {
        this.b = new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.lego.v8.component.ar.1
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
                    boolean Z = ar.this.legoContext.cf().c.Z();
                    Application l = com.xunmeng.pinduoduo.lego.dependency.a.g().l();
                    if (Z) {
                        v = com.xunmeng.pinduoduo.lego.v8.utils.b.w(ar.this.legoContext, ((LegoV8RecylerHListView) ar.this.mView).computeHorizontalScrollOffset());
                    } else {
                        v = com.xunmeng.pinduoduo.lego.v8.utils.b.v(l, ((LegoV8RecylerHListView) ar.this.mView).computeHorizontalScrollOffset());
                    }
                    jSONObject.put(LivePlayUrlEntity.PLUS_SIGN, v);
                    if (Z) {
                        v2 = com.xunmeng.pinduoduo.lego.v8.utils.b.w(ar.this.legoContext, ((LegoV8RecylerHListView) ar.this.mView).computeVerticalScrollOffset());
                    } else {
                        v2 = com.xunmeng.pinduoduo.lego.v8.utils.b.v(l, ((LegoV8RecylerHListView) ar.this.mView).computeVerticalScrollOffset());
                    }
                    jSONObject.put("y", v2);
                    if (Z) {
                        v3 = com.xunmeng.pinduoduo.lego.v8.utils.b.w(ar.this.legoContext, i);
                    } else {
                        v3 = com.xunmeng.pinduoduo.lego.v8.utils.b.v(l, i);
                    }
                    jSONObject.put("dx", v3);
                    if (Z) {
                        v4 = com.xunmeng.pinduoduo.lego.v8.utils.b.w(ar.this.legoContext, i2);
                    } else {
                        v4 = com.xunmeng.pinduoduo.lego.v8.utils.b.v(l, i2);
                    }
                    jSONObject.put("dy", v4);
                    ar.this.legoContext.cf().k(node, jSONObject);
                } catch (Exception e2) {
                    ThrowableExtension.printStackTrace(e2);
                }
            }
        };
        for (RecyclerView.OnScrollListener onScrollListener : this.n) {
            ((LegoV8RecylerHListView) this.mView).e(onScrollListener);
        }
        this.n.clear();
        this.n.add(this.b);
        ((LegoV8RecylerHListView) this.mView).d(this.b);
    }

    private void p(final Parser.Node node) {
        this.c = new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.lego.v8.component.ar.2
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
                        ar.this.legoContext.bw().e("RecylerHListComponent", "onScrollPosition: firstVisibleChildView is null");
                        i3 = 0;
                    }
                } else {
                    com.xunmeng.pinduoduo.lego.v8.utils.d bw = ar.this.legoContext.bw();
                    bw.e("RecylerHListComponent", "onScrollPosition: layoutManager is not LinearLayoutManager, is " + layoutManager);
                    i3 = 0;
                    i4 = 0;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    boolean Z = ar.this.legoContext.cf().c.Z();
                    Application l = com.xunmeng.pinduoduo.lego.dependency.a.g().l();
                    jSONObject.put("position", i4);
                    if (Z) {
                        v = com.xunmeng.pinduoduo.lego.v8.utils.b.w(ar.this.legoContext, i3);
                    } else {
                        v = com.xunmeng.pinduoduo.lego.v8.utils.b.v(l, i3);
                    }
                    jSONObject.put("offsetX", v);
                    jSONObject.put("offsetY", 0);
                    ar.this.legoContext.cf().k(node, jSONObject);
                } catch (Exception e2) {
                    ThrowableExtension.printStackTrace(e2);
                }
            }
        };
        ((LegoV8RecylerHListView) this.mView).d(this.c);
    }

    private void r() {
        ((LegoV8RecylerHListView) this.mView).e(this.b);
        this.b = null;
    }

    private void s() {
        ((LegoV8RecylerHListView) this.mView).e(this.c);
        this.c = null;
    }

    private void t() {
        ((LegoV8RecylerHListView) this.mView).e(this.d);
        this.d = null;
    }

    public List<Node> f(int i, int i2, int i3, boolean z) {
        int i4;
        int i5;
        int i6;
        int i7;
        int itemCount = ((LegoV8RecylerHListView) this.mView).getItemCount();
        int min = Math.min(i, itemCount);
        if (min < 0) {
            min += itemCount;
        }
        int max = Math.max(min, 0);
        int min2 = Math.min(i2, itemCount - max);
        int i8 = (itemCount - min2) + i3;
        if (z) {
            int itemCount2 = ((LegoV8RecylerHListView) this.mView).getItemCount();
            int min3 = Math.min(min2, i3);
            if (min2 > i3) {
                i7 = min3;
                i6 = itemCount2;
                i5 = min2 - i3;
                i4 = 0;
            } else {
                i4 = i3 - min2;
                i7 = min3;
                i6 = itemCount2;
                i5 = 0;
            }
        } else {
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
        }
        ArrayList arrayList = new ArrayList();
        int i9 = max;
        while (min2 > 0 && i9 < itemCount) {
            arrayList.add(((LegoV8RecylerHListView) this.mView).b(i9));
            i9++;
            min2--;
        }
        ((LegoV8RecylerHListView) this.mView).setItemCount(i8);
        this.attr.en = i8;
        if (!z) {
            ((LegoV8RecylerHListView) this.mView).setSections(false);
        } else {
            RecyclerView.Adapter adapter = ((LegoV8RecylerHListView) this.mView).getListView().getAdapter();
            if (adapter != null) {
                if (i7 > 0) {
                    adapter.notifyItemRangeChanged(max, i7);
                    PLog.logI("RecylerHListComponent", "notifyItemRangeChanged, start:" + max + ", changeCount:" + i7, "0");
                }
                if (i4 > 0) {
                    int i10 = max + i7;
                    adapter.notifyItemRangeInserted(i10, i4);
                    PLog.logI("RecylerHListComponent", "notifyItemRangeInserted, start:" + i10 + ", changeCount:" + i4, "0");
                }
                if (i5 > 0) {
                    int i11 = max + i7;
                    adapter.notifyItemRangeRemoved(i11, i5);
                    PLog.logI("RecylerHListComponent", "notifyItemRangeRemoved, start:" + i11 + ", changeCount:" + i5, "0");
                }
                if (i4 != i5) {
                    int i12 = max + i7;
                    int i13 = i6 - i12;
                    adapter.notifyItemRangeChanged(i12, i13);
                    PLog.logI("RecylerHListComponent", "notifyItemRangeChanged, start:" + i12 + ", changeCount:" + i13, "0");
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    /* renamed from: g */
    public LegoV8RecylerHListView createView(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        LegoV8RecylerHListView legoV8RecylerHListView = new LegoV8RecylerHListView(cVar.bI());
        legoV8RecylerHListView.c(cVar, node);
        return legoV8RecylerHListView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public View getTouchHostView() {
        return ((LegoV8RecylerHListView) this.mView).getListView();
    }

    public void i(int i, boolean z) {
        ((LegoV8RecylerHListView) this.mView).g(i, z);
    }

    public void j(int i, int i2, boolean z, float f) {
        RecyclerView.LayoutManager layoutManager = ((LegoV8RecylerHListView) this.mView).getListView().getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            if (z) {
                com.xunmeng.pinduoduo.lego.v8.list.w I = com.xunmeng.pinduoduo.lego.v8.list.w.I(this.legoContext.bI(), i2, "RecylerHListComponent", f);
                I.u(i);
                layoutManager.startSmoothScroll(I);
                return;
            }
            ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i, i2);
            return;
        }
        com.xunmeng.pinduoduo.lego.v8.utils.d bw = this.legoContext.bw();
        bw.e("RecylerHListComponent", "scrollToPositionWithOffset: layoutManager is not LinearLayoutManager, is " + layoutManager);
    }

    public void l(int i, boolean z) {
        ((LegoV8RecylerHListView) this.mView).h(i, z);
    }

    public List<Integer> m() {
        return ((LegoV8RecylerHListView) this.mView).getVisibleCells();
    }

    public ar(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        super(cVar, node);
        this.n = new HashSet();
    }

    private void q(final Parser.Node node) {
        t();
        this.d = new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.lego.v8.component.ar.3
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                try {
                    ar.this.legoContext.cf().q(node, new Parser.Node(i));
                } catch (Exception e2) {
                    ThrowableExtension.printStackTrace(e2);
                }
            }
        };
        ((LegoV8RecylerHListView) this.mView).d(this.d);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public void applyAttribute(com.xunmeng.pinduoduo.lego.v8.parser.a aVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar) {
        super.applyAttribute(aVar, acVar);
        if (aVar == null) {
            return;
        }
        if (aVar.fW(272)) {
            ((LegoV8RecylerHListView) this.mView).setNested(aVar.eq);
        }
        if (aVar.fW(37)) {
            o(aVar.P);
        }
        if (aVar.fW(336)) {
            p(aVar.fB);
        }
        aVar.fW(298);
        if (aVar.fW(118)) {
            q(aVar.bs);
        }
        if (aVar.fW(270)) {
            ((LegoV8RecylerHListView) this.mView).setRenderItem(aVar.eo);
        }
        if (aVar.fW(301)) {
            ((LegoV8RecylerHListView) this.mView).setPageEnable(aVar.eS);
        }
        boolean fW = aVar.fW(133);
        if (aVar.fW(269)) {
            ((LegoV8RecylerHListView) this.mView).setItemCount(aVar.en);
            ((LegoV8RecylerHListView) this.mView).setSections(!fW);
        }
        boolean z = false;
        if (fW) {
            i(-aVar.bH, false);
        }
        if (aVar.fW(323)) {
            LegoV8RecylerHListView legoV8RecylerHListView = (LegoV8RecylerHListView) this.mView;
            if (aVar.fo == 1) {
                z = true;
            }
            legoV8RecylerHListView.setUseNewTrack(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public void clearAttribute(com.xunmeng.pinduoduo.lego.v8.parser.ac acVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar2) {
        super.clearAttribute(acVar, acVar2);
        if (acVar.d(272)) {
            ((LegoV8RecylerHListView) this.mView).setNested(false);
        }
        if (acVar.d(37)) {
            r();
        }
        if (acVar.d(336)) {
            s();
        }
        if (acVar.d(118)) {
            t();
        }
        if (acVar.d(323)) {
            ((LegoV8RecylerHListView) this.mView).setUseNewTrack(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    protected a.b getNodeDescription() {
        return e;
    }
}
