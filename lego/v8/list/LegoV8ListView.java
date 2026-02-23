package com.xunmeng.pinduoduo.lego.v8.list;

import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.ae;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.alibaba.android.vlayout.VirtualLayoutManager;
import com.xunmeng.pdd_av_foundation.pddimagekit_android.utils.e$$ExternalSynthetic0;
import com.xunmeng.pinduoduo.lego.v8.list.LegoPtrHeader;
import com.xunmeng.pinduoduo.lego.v8.list.s;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import in.srain.cube.views.ptr.PtrFrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class LegoV8ListView extends FrameLayout implements d, s, in.srain.cube.views.ptr.b {
    private RecyclerView B;
    private View C;
    private boolean D;
    private int E;
    private b F;
    private PtrFrameLayout G;
    private int H;
    private com.xunmeng.pinduoduo.lego.v8.core.c I;
    private int J;
    private String K;
    private List<r> L;
    private int M;
    private t N;
    private LegoPtrHeader O;
    private boolean P;
    private View Q;

    /* renamed from: a  reason: collision with root package name */
    protected l f16909a;
    ae d;

    public LegoV8ListView(Context context) {
        this(context, null);
    }

    public LegoV8ListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void R(Node node) {
        boolean z;
        int i;
        if (node != null) {
            com.xunmeng.pinduoduo.lego.v8.parser.a attributeModel = node.getAttributeModel();
            if (attributeModel != null && attributeModel.fb) {
                this.P = true;
            }
            if (attributeModel != null && attributeModel.fO.d(326)) {
                i = attributeModel.fr;
            } else {
                i = 0;
            }
            if (attributeModel != null && attributeModel.fW(344) && attributeModel.fJ != null) {
                z = attributeModel.fJ.optBoolean("enableListOverflow", false);
            } else {
                z = false;
            }
        } else {
            z = false;
            i = 0;
        }
        if (i != 1 && i != 2) {
            if (this.P) {
                RecyclerView E = com.xunmeng.pinduoduo.lego.dependency.a.g().E(getContext(), this);
                this.B = E;
                E.setId(R.id.pdd_res_0x7f090d07);
            } else {
                inflate(getContext(), R.layout.pdd_res_0x7f0c0855, this);
                this.B = (RecyclerView) findViewById(R.id.pdd_res_0x7f090d07);
            }
        } else {
            if (i == 1) {
                this.B = com.xunmeng.pinduoduo.lego.dependency.a.g().F(getContext());
            } else {
                this.B = com.xunmeng.pinduoduo.lego.dependency.a.g().G(getContext());
            }
            this.B.setId(R.id.pdd_res_0x7f090d07);
            addView(this.B, new ViewGroup.LayoutParams(-1, -1));
        }
        if (z) {
            this.B.setClipChildren(false);
        }
        if (i == 0) {
            this.B.clearOnScrollListeners();
        }
        this.B.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.lego.v8.list.LegoV8ListView.1
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i2, int i3) {
                boolean z2;
                super.onScrolled(recyclerView, i2, i3);
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if (layoutManager instanceof VirtualLayoutManager) {
                    VirtualLayoutManager virtualLayoutManager = (VirtualLayoutManager) layoutManager;
                    int findFirstVisibleItemPosition = virtualLayoutManager.findFirstVisibleItemPosition();
                    LegoV8ListView legoV8ListView = LegoV8ListView.this;
                    if (findFirstVisibleItemPosition >= legoV8ListView.E) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    legoV8ListView.ab(z2);
                    try {
                        LegoV8ListView.this.T(e$$ExternalSynthetic0.m0(i3, 0), virtualLayoutManager);
                    } catch (Exception e) {
                        com.xunmeng.pinduoduo.lego.log.d.h("LegoPageView", "onSectionChange exception:" + com.xunmeng.pinduoduo.aop_defensor.l.s(e));
                    }
                }
            }

            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i2) {
                super.onScrollStateChanged(recyclerView, i2);
            }
        });
        PtrFrameLayout ptrFrameLayout = (PtrFrameLayout) findViewById(R.id.pdd_res_0x7f09127e);
        this.G = ptrFrameLayout;
        if (ptrFrameLayout != null) {
            ptrFrameLayout.n(true);
            v vVar = new v();
            vVar.a(getContext(), this.G, this);
            LegoPtrHeader legoPtrHeader = new LegoPtrHeader(getContext());
            this.O = legoPtrHeader;
            vVar.c(legoPtrHeader);
            this.G.setOffsetToKeepHeaderWhileLoading(com.xunmeng.pinduoduo.lego.v8.utils.b.m(56.0f));
        }
        l g = g(this.I);
        this.f16909a = g;
        g.i(this.B);
        RecyclerView.Adapter adapter = this.B.getAdapter();
        if (adapter != null) {
            adapter.registerAdapterDataObserver(new RecyclerView.b() { // from class: com.xunmeng.pinduoduo.lego.v8.list.LegoV8ListView.2
                @Override // android.support.v7.widget.RecyclerView.b
                public void a() {
                    super.a();
                    LegoV8ListView.this.j();
                    LegoV8ListView.this.f16909a.v();
                }
            });
        }
        this.K = h.b();
        this.F = com.xunmeng.pinduoduo.lego.dependency.a.g().B(this.B, this);
    }

    private boolean U(int i, VirtualLayoutManager virtualLayoutManager) {
        boolean z;
        View view;
        if (i < 0 || i >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.L)) {
            return false;
        }
        int findFirstCompletelyVisibleItemPosition = virtualLayoutManager.findFirstCompletelyVisibleItemPosition();
        int findLastCompletelyVisibleItemPosition = virtualLayoutManager.findLastCompletelyVisibleItemPosition();
        r rVar = (r) com.xunmeng.pinduoduo.aop_defensor.l.y(this.L, i);
        if (rVar.f16926a >= findFirstCompletelyVisibleItemPosition && rVar.b <= findLastCompletelyVisibleItemPosition) {
            z = true;
        } else {
            z = false;
        }
        if (z && rVar.f16926a == findFirstCompletelyVisibleItemPosition) {
            if (this.B.getLayoutManager() != null) {
                view = this.B.getLayoutManager().findViewByPosition(rVar.f16926a);
            } else {
                view = null;
            }
            return view != null && view.getTop() >= this.M;
        }
        return z;
    }

    private boolean W(int i, int i2, int i3) {
        boolean z;
        View view;
        if (i < 0 || i >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.L)) {
            return false;
        }
        r rVar = (r) com.xunmeng.pinduoduo.aop_defensor.l.y(this.L, i);
        if (rVar.f16926a <= i3 && rVar.b >= i2) {
            z = true;
        } else {
            z = false;
        }
        if (z && rVar.b == i2) {
            if (this.B.getLayoutManager() != null) {
                view = this.B.getLayoutManager().findViewByPosition(rVar.b);
            } else {
                view = null;
            }
            return view != null && view.getBottom() >= this.M;
        }
        return z;
    }

    private void S() {
        if (this.C != null) {
            return;
        }
        View C = com.xunmeng.pinduoduo.lego.dependency.a.g().C(this);
        this.C = C;
        C.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.lego.v8.list.a

            /* renamed from: a  reason: collision with root package name */
            private final LegoV8ListView f16917a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f16917a.s(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16917a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(int i, VirtualLayoutManager virtualLayoutManager) {
        boolean z;
        View view;
        if (!this.N.p() && com.xunmeng.pinduoduo.aop_defensor.l.u(this.L) != 0 && i != 0) {
            int findFirstVisibleItemPosition = virtualLayoutManager.findFirstVisibleItemPosition();
            int findLastVisibleItemPosition = virtualLayoutManager.findLastVisibleItemPosition();
            int i2 = this.J;
            if (i2 >= 0) {
                r rVar = (r) com.xunmeng.pinduoduo.aop_defensor.l.y(this.L, i2);
                int i3 = rVar.f16926a;
                int i4 = rVar.b;
                boolean z2 = true;
                if (i4 < findFirstVisibleItemPosition) {
                    z = true;
                } else {
                    z = false;
                }
                if (i4 == findFirstVisibleItemPosition) {
                    if (this.B.getLayoutManager() != null) {
                        view = this.B.getLayoutManager().findViewByPosition(i4);
                    } else {
                        view = null;
                    }
                    if (view != null) {
                        if (view.getBottom() >= this.M) {
                            z2 = false;
                        }
                        z = z2;
                    }
                }
                if (i > 0 && z) {
                    i2 = V(i, findFirstVisibleItemPosition, findLastVisibleItemPosition);
                }
                if (i < 0 && i3 > findLastVisibleItemPosition) {
                    i2 = V(i, findFirstVisibleItemPosition, findLastVisibleItemPosition);
                }
                if (i2 >= 0) {
                    int i5 = i + i2;
                    if (U(i5, virtualLayoutManager)) {
                        i2 = i5;
                    }
                }
            } else {
                i2 = V(i, findFirstVisibleItemPosition, findLastVisibleItemPosition);
            }
            if (i2 >= 0 && i2 != this.J) {
                this.N.r(((r) com.xunmeng.pinduoduo.aop_defensor.l.y(this.L, i2)).c);
                this.J = i2;
            }
        }
    }

    private int V(int i, int i2, int i3) {
        int u;
        int i4;
        if (i > 0) {
            u = 0;
        } else {
            u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.L) - 1;
        }
        if (i > 0) {
            i4 = com.xunmeng.pinduoduo.aop_defensor.l.u(this.L);
        } else {
            i4 = -1;
        }
        while (u != i4) {
            if (W(u, i2, i3)) {
                return u;
            }
            u += i;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ab(boolean z) {
        View view = this.C;
        if (view != null && this.D) {
            if (z && view.getVisibility() != 0) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.C, 0);
            } else if (!z && this.C.getVisibility() != 8) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.C, 8);
            }
        }
    }

    private void ac() {
        if (this.N.s()) {
            return;
        }
        this.L.clear();
        List<String> B = this.f16909a.B();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(B); i++) {
            if (!TextUtils.isEmpty((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(B, i))) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) > 0) {
            for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList); i2++) {
                if (i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) - 1) {
                    int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, i2));
                    this.L.add(new r(b, com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, i2 + 1)) - 1, (String) com.xunmeng.pinduoduo.aop_defensor.l.y(B, b)));
                } else {
                    int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, i2));
                    this.L.add(new r(b2, com.xunmeng.pinduoduo.aop_defensor.l.u(B) - 1, (String) com.xunmeng.pinduoduo.aop_defensor.l.y(B, b2)));
                }
            }
        }
    }

    private boolean ad() {
        View view = this.Q;
        if (view != null) {
            if (view.getScrollY() != 0) {
                return false;
            }
            return true;
        }
        ViewParent parent = getParent();
        while (parent != null && !(parent instanceof android.support.v4.view.n)) {
            parent = parent.getParent();
        }
        if (!(parent instanceof android.support.v4.view.n) || !(parent instanceof View)) {
            return true;
        }
        View view2 = (View) parent;
        this.Q = view2;
        if (view2.getScrollY() != 0) {
            return false;
        }
        return true;
    }

    @Override // in.srain.cube.views.ptr.b
    public boolean b(PtrFrameLayout ptrFrameLayout, View view, View view2) {
        boolean z;
        RecyclerView recyclerView;
        if (this.N.p() && (recyclerView = this.B) != null && !recyclerView.canScrollVertically(-1)) {
            z = true;
        } else {
            z = false;
        }
        if (z && (!this.P || ad())) {
            return true;
        }
        return false;
    }

    @Override // in.srain.cube.views.ptr.b
    public void c(PtrFrameLayout ptrFrameLayout) {
        if (this.N.p()) {
            this.N.o();
        }
        this.K = h.b();
    }

    public void e(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        this.I = cVar;
        R(node);
    }

    protected l g(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        return new l(cVar);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.s
    public List<s.a> getVisibleCells() {
        ArrayList arrayList = new ArrayList();
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.B.getLayoutManager();
        m mVar = (m) this.B.getAdapter();
        if (linearLayoutManager != null && mVar != null) {
            int findLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            for (int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition(); findFirstVisibleItemPosition <= findLastVisibleItemPosition; findFirstVisibleItemPosition++) {
                s.a aVar = new s.a();
                aVar.f16927a = mVar.v(findFirstVisibleItemPosition);
                aVar.b = mVar.l(findFirstVisibleItemPosition);
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    public void h() {
        RecyclerView recyclerView = this.B;
        if (recyclerView != null) {
            recyclerView.scrollToPosition(0);
        }
    }

    public void j() {
        PtrFrameLayout ptrFrameLayout = this.G;
        if (ptrFrameLayout != null && ptrFrameLayout.g()) {
            this.G.h();
        }
    }

    public void k(boolean z, int i, int i2, float f) {
        RecyclerView.LayoutManager layoutManager = this.B.getLayoutManager();
        if (layoutManager instanceof VirtualLayoutManager) {
            VirtualLayoutManager virtualLayoutManager = (VirtualLayoutManager) layoutManager;
            if (z) {
                w I = w.I(getContext(), i2, "LegoV8ListView", f);
                I.u(i);
                virtualLayoutManager.startSmoothScroll(I);
                return;
            }
            virtualLayoutManager.scrollToPositionWithOffset(i, i2);
            this.f16909a.h();
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.s
    public void l(int i, boolean z) {
        VirtualLayoutManager virtualLayoutManager = (VirtualLayoutManager) this.B.getLayoutManager();
        if (virtualLayoutManager != null) {
            if (z) {
                this.B.smoothScrollBy(0, (-i) - virtualLayoutManager.F());
                return;
            }
            virtualLayoutManager.scrollToPositionWithOffset(0, i);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.s
    public void m(String str, boolean z, final int i) {
        int i2;
        if (this.B.getAdapter() != null) {
            i2 = this.B.getAdapter().getItemCount();
        } else {
            i2 = 0;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            k A = this.f16909a.A(i3);
            if (A != null && !TextUtils.isEmpty(A.p()) && TextUtils.equals(str, A.p())) {
                RecyclerView.LayoutManager layoutManager = this.B.getLayoutManager();
                if (layoutManager instanceof VirtualLayoutManager) {
                    VirtualLayoutManager virtualLayoutManager = (VirtualLayoutManager) layoutManager;
                    if (z) {
                        w wVar = new w(getContext()) { // from class: com.xunmeng.pinduoduo.lego.v8.list.LegoV8ListView.3
                            @Override // android.support.v7.widget.aa
                            public int p(int i4, int i5, int i6, int i7, int i8) {
                                if (i8 != -1) {
                                    if (i8 != 0) {
                                        if (i8 == 1) {
                                            return i7 - i5;
                                        }
                                        throw com.xunmeng.el.v8.function.d.c("LegoV8ListView", "snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
                                    }
                                    int i9 = i6 - i4;
                                    if (i9 > 0) {
                                        return i9;
                                    }
                                    int i10 = i7 - i5;
                                    if (i10 < 0) {
                                        return i10;
                                    }
                                    return 0;
                                }
                                return (i6 + i) - i4;
                            }
                        };
                        wVar.u(i3);
                        virtualLayoutManager.startSmoothScroll(wVar);
                        return;
                    }
                    virtualLayoutManager.scrollToPositionWithOffset(i3, i);
                    this.f16909a.h();
                    return;
                }
                return;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.s
    public void n(s.a aVar, boolean z, int i) {
        int C = this.f16909a.C(aVar.f16927a, aVar.b);
        if (C == -1) {
            return;
        }
        k(z, C, i, -1.0f);
    }

    public void o(RecyclerView.OnScrollListener onScrollListener) {
        this.B.addOnScrollListener(onScrollListener);
    }

    public void p(RecyclerView.OnScrollListener onScrollListener) {
        this.B.removeOnScrollListener(onScrollListener);
    }

    public void q(List<Node> list, boolean z) {
        this.f16909a.l(list, z);
        ac();
        j();
    }

    public void r(boolean z) {
        this.f16909a.m(z);
    }

    public void setCanScrollVertically(boolean z) {
        RecyclerView.LayoutManager layoutManager = this.B.getLayoutManager();
        if (layoutManager instanceof VirtualLayoutManager) {
            ((VirtualLayoutManager) layoutManager).w(z);
        }
    }

    public void setFootTips(String str) {
        this.f16909a.w(str);
    }

    public void setLoadMore(com.xunmeng.pinduoduo.lego.b bVar) {
        this.f16909a.u(bVar);
    }

    public void setLoadMoreColor(int i) {
        this.f16909a.x(i);
    }

    public void setLoadMoreOffset(int i) {
        this.f16909a.y(i);
    }

    public void setPageEnable(boolean z) {
        if (z && this.B != null) {
            if (this.d == null) {
                this.d = new ae();
            }
            this.d.g(this.B);
        }
    }

    public void setPositionChangeListener(LegoPtrHeader.a aVar) {
        LegoPtrHeader legoPtrHeader = this.O;
        if (legoPtrHeader != null) {
            legoPtrHeader.setPositionChangeListener(aVar);
        }
    }

    public void setShowScrollBar(boolean z) {
        this.B.setVerticalScrollBarEnabled(z);
    }

    public void setUseNewTrack(boolean z) {
        b bVar = this.F;
        if (bVar != null) {
            bVar.c(z);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.s
    public void t(Node node) {
        this.f16909a.p(node);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.s
    public void u(int i, Node node) {
        this.f16909a.q(i, node);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.s
    public void v(int i, Node node) {
        this.f16909a.r(i, node);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.s
    public void w(int i) {
        this.f16909a.s(i);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.s
    public Node x(int i) {
        return this.f16909a.t(i);
    }

    public LegoV8ListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.D = true;
        this.E = 12;
        this.J = -1;
        this.L = new ArrayList();
        this.P = false;
    }

    private void aa() {
        S();
        com.xunmeng.pinduoduo.lego.dependency.a.g().D(getContext(), this.C, this.H);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.d
    public List<Node> f(List<Integer> list) {
        List<k> z = getV8Engine().z(list);
        if (z == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(z);
        while (V.hasNext()) {
            arrayList.add(((k) V.next()).d());
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        b bVar = this.F;
        if (bVar != null) {
            bVar.a();
        }
        aa();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b bVar = this.F;
        if (bVar != null) {
            bVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(View view) {
        h();
        ab(false);
        this.N.q();
    }

    public void setLastActiveIndex(int i) {
        this.J = i;
    }

    public void setListEventListener(t tVar) {
        this.N = tVar;
    }

    public void setSectionChangeOffset(int i) {
        this.M = i;
    }

    public void setShowTopButton(boolean z) {
        this.D = z;
    }

    public void setShowTopViewPosition(int i) {
        this.E = i;
    }

    public void setTopViewOffset(int i) {
        this.H = i;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.d
    public com.xunmeng.pinduoduo.lego.v8.core.c getLegoContext() {
        return this.I;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.d
    public String getListId() {
        return this.K;
    }

    public View getListView() {
        return this.B;
    }

    public l getV8Engine() {
        return this.f16909a;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.list.s
    public void i(int i, int i2, boolean z, float f) {
        k(z, i, i2, f);
    }
}
