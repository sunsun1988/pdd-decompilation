package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.StarFriendEntity;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.entity.UgcEntity;
import com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment;
import com.xunmeng.pinduoduo.timeline.view.MomentUgcIndicatorWrapper;
import com.xunmeng.pinduoduo.timeline.view.NewTopUgcGuideLayout;
import com.xunmeng.pinduoduo.timeline.view.ObservableOverHorizontalScrollView;
import com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableStateManager;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class pe extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.new_moments.b.k> implements com.xunmeng.pinduoduo.timeline.service.du {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f24219a;
    private static final int r = ScreenUtil.dip2px(10.0f);
    private final NewTopUgcGuideLayout P;
    private final com.xunmeng.pinduoduo.timeline.c.bu Q;
    private com.xunmeng.pinduoduo.timeline.j.b R;
    private View S;
    private List<UgcEntity> T;
    private int U;
    public final ProductListView f;
    private com.xunmeng.pinduoduo.timeline.listener.h s;
    private final MomentUgcIndicatorWrapper t;

    private boolean V(DynamicViewEntity dynamicViewEntity) {
        int l;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{dynamicViewEntity}, this, f24219a, false, 23883);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return dynamicViewEntity == null || (l = com.xunmeng.pinduoduo.timeline.manager.n.l(dynamicViewEntity)) <= 0 || !h(l);
    }

    private boolean W(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f24219a, false, 23886);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.T != null && i > 0) {
            for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.T); i2++) {
                if (i == ((UgcEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.T, i2)).getType()) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean X() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f24219a, false, 23895);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        List<UgcEntity> list = this.T;
        if (list == null) {
            return false;
        }
        return com.xunmeng.pinduoduo.timeline.b.bj.j(com.xunmeng.pinduoduo.timeline.b.bj.c(list));
    }

    private HashMap<Integer, Pair<Integer, Integer>> Y(RecyclerView recyclerView) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{recyclerView}, this, f24219a, false, 23915);
        if (c.f1422a) {
            return (HashMap) c.b;
        }
        HashMap<Integer, Pair<Integer, Integer>> hashMap = new HashMap<>();
        if (recyclerView == null) {
            return hashMap;
        }
        LinearLayoutManager linearLayoutManager = null;
        if (recyclerView.getLayoutManager() instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
        }
        if (linearLayoutManager != null) {
            int findLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            for (int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition(); findFirstVisibleItemPosition <= findLastVisibleItemPosition; findFirstVisibleItemPosition++) {
                RecyclerView.ViewHolder findViewHolderForLayoutPosition = recyclerView.findViewHolderForLayoutPosition(findFirstVisibleItemPosition);
                if (findViewHolderForLayoutPosition != null && (findViewHolderForLayoutPosition.itemView.getTag() instanceof UgcEntity)) {
                    int type = ((UgcEntity) findViewHolderForLayoutPosition.itemView.getTag()).getType();
                    int[] iArr = new int[2];
                    findViewHolderForLayoutPosition.itemView.getLocationInWindow(iArr);
                    int b = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0) + r;
                    int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0) + (findViewHolderForLayoutPosition.itemView.getWidth() / 2);
                    PLog.logI("ModuleNewTopUgcCell", "getMomentsRelatedWrapperLocation:ugcType=" + type + ",location[0]=" + com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0) + ",half width=" + (findViewHolderForLayoutPosition.itemView.getWidth() / 2), "0");
                    com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, Integer.valueOf(type), new Pair(Integer.valueOf(b), Integer.valueOf(b2)));
                }
            }
        }
        return hashMap;
    }

    private int Z(RecyclerView recyclerView) {
        int b;
        int i;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{recyclerView}, this, f24219a, false, 23920);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        LinearLayoutManager linearLayoutManager = null;
        if (recyclerView.getLayoutManager() instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
        }
        if (linearLayoutManager == null) {
            return 0;
        }
        int findLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        for (int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition(); findFirstVisibleItemPosition <= findLastVisibleItemPosition; findFirstVisibleItemPosition++) {
            RecyclerView.ViewHolder findViewHolderForLayoutPosition = recyclerView.findViewHolderForLayoutPosition(findFirstVisibleItemPosition);
            if (findViewHolderForLayoutPosition != null) {
                if (!(findViewHolderForLayoutPosition instanceof com.xunmeng.pinduoduo.timeline.j.a.f) && !(findViewHolderForLayoutPosition instanceof com.xunmeng.pinduoduo.timeline.j.a.k)) {
                    if (findViewHolderForLayoutPosition instanceof com.xunmeng.pinduoduo.timeline.j.a.d) {
                        Object tag = findViewHolderForLayoutPosition.itemView.getTag();
                        if ((tag instanceof String) && TextUtils.equals((CharSequence) tag, "add")) {
                            int[] iArr = new int[2];
                            findViewHolderForLayoutPosition.itemView.getLocationInWindow(iArr);
                            b = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0);
                            i = r;
                            return b + i;
                        }
                    } else {
                        continue;
                    }
                } else if (findViewHolderForLayoutPosition.itemView.getTag() instanceof StarFriendEntity) {
                    int[] iArr2 = new int[2];
                    findViewHolderForLayoutPosition.itemView.getLocationInWindow(iArr2);
                    b = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 0);
                    i = r;
                    return b + i;
                }
            }
        }
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: g */
    public void e(com.xunmeng.pinduoduo.timeline.new_moments.b.k kVar) {
        int i;
        int i2 = 0;
        if (com.android.efix.d.c(new Object[]{kVar}, this, f24219a, false, 23874).f1422a) {
            return;
        }
        DynamicViewEntity dynamicViewEntity = null;
        if (this.y instanceof com.xunmeng.pinduoduo.timeline.new_moments.c.a) {
            com.xunmeng.pinduoduo.timeline.new_moments.c.a aVar = (com.xunmeng.pinduoduo.timeline.new_moments.c.a) this.y;
            this.s = aVar.aw();
            dynamicViewEntity = aVar.ax();
        } else {
            this.s = null;
        }
        com.xunmeng.pinduoduo.timeline.j.b bVar = this.R;
        if (bVar != null) {
            bVar.b = this.s;
        }
        NewTopUgcGuideLayout newTopUgcGuideLayout = this.P;
        if (newTopUgcGuideLayout != null) {
            newTopUgcGuideLayout.setListener(this.s);
        }
        if (dynamicViewEntity != null) {
            i = com.xunmeng.pinduoduo.timeline.manager.n.l(dynamicViewEntity);
        } else {
            i = -1;
        }
        kVar.f23873a = i;
        this.T = kVar.b();
        this.U = -1;
        int i3 = kVar.f23873a;
        if (this.T != null && i3 > 0) {
            for (int i4 = 0; i4 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.T); i4++) {
                UgcEntity ugcEntity = (UgcEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.T, i4);
                if (ugcEntity != null && ugcEntity.getType() == i3) {
                    this.U = i3;
                }
            }
        }
        this.t.a(this.T);
        this.Q.f23051a = this.s;
        this.Q.d(this.T);
        View view = this.S;
        if (!V(dynamicViewEntity)) {
            i2 = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i2);
        aa();
        ThreadPool.getInstance().uiTaskWithView(this.f, ThreadBiz.PXQ, "ModuleNewTopUgcCell#afterOnBind", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.pg

            /* renamed from: a  reason: collision with root package name */
            private final pe f24221a;

            @Override // java.lang.Runnable
            public void run() {
                this.f24221a.p();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24221a = this;
            }
        });
    }

    public boolean h(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f24219a, false, 23896);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return W(i) && !X();
    }

    public void l() {
        if (com.android.efix.d.c(new Object[0], this, f24219a, false, 23898).f1422a) {
            return;
        }
        this.t.a(this.T);
        this.Q.d(this.T);
        m();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.du
    public void m() {
        if (com.android.efix.d.c(new Object[0], this, f24219a, false, 23910).f1422a) {
            return;
        }
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ph
            private final pe b;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.o();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).c("ModuleNewTopUgcCell");
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.du
    public void n(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f24219a, false, 23921).f1422a) {
            return;
        }
        aa();
        if (z && this.y != null && (this.y instanceof com.xunmeng.pinduoduo.timeline.new_moments.c.a)) {
            ((com.xunmeng.pinduoduo.timeline.new_moments.c.a) this.y).bg(28);
        }
    }

    private void aa() {
        if (com.android.efix.d.c(new Object[0], this, f24219a, false, 23922).f1422a) {
            return;
        }
        try {
            boolean j = com.xunmeng.pinduoduo.timeline.b.bj.j(com.xunmeng.pinduoduo.timeline.b.bj.c(this.T));
            PLog.logI("ModuleNewTopUgcCell", "initUgcGuideLayout needShowStarFriendGuide = " + j + ", pointModuleType = " + this.U, "0");
            NewTopUgcGuideLayout newTopUgcGuideLayout = this.P;
            if (newTopUgcGuideLayout != null) {
                newTopUgcGuideLayout.n(j, this.U);
            }
        } catch (Exception e) {
            NewTopUgcGuideLayout newTopUgcGuideLayout2 = this.P;
            if (newTopUgcGuideLayout2 != null) {
                newTopUgcGuideLayout2.setVisibility(8);
            }
            PLog.e("ModuleNewTopUgcCell", "initUgcGuideLayout exception", e);
        }
    }

    public pe(View view) {
        super(view);
        RecyclerView al;
        this.T = new ArrayList(0);
        this.U = -1;
        com.xunmeng.pinduoduo.timeline.c.bu buVar = new com.xunmeng.pinduoduo.timeline.c.bu(view.getContext());
        this.Q = buVar;
        ObservableOverHorizontalScrollView observableOverHorizontalScrollView = (ObservableOverHorizontalScrollView) view.findViewById(R.id.pdd_res_0x7f09073f);
        if (observableOverHorizontalScrollView != null) {
            observableOverHorizontalScrollView.setOnObservableScrollListener(new ObservableOverHorizontalScrollView.a(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.pf
                private final pe b;

                @Override // com.xunmeng.pinduoduo.timeline.view.ObservableOverHorizontalScrollView.a
                public void a(View view2, int i, int i2, int i3, int i4) {
                    this.b.q(view2, i, i2, i3, i4);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }
        this.t = (MomentUgcIndicatorWrapper) view.findViewById(R.id.pdd_res_0x7f090683);
        ProductListView productListView = (ProductListView) view.findViewById(R.id.pdd_res_0x7f091472);
        this.f = productListView;
        if (productListView != null) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(view.getContext());
            linearLayoutManager.setOrientation(0);
            productListView.setLayoutManager(linearLayoutManager);
            productListView.addItemDecoration(new com.xunmeng.pinduoduo.timeline.j.a(view.getContext()));
            productListView.setAdapter(buVar);
            productListView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.pe.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f24220a;

                @Override // android.support.v7.widget.RecyclerView.OnScrollListener
                public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                    if (com.android.efix.d.c(new Object[]{recyclerView, new Integer(i)}, this, f24220a, false, 23872).f1422a) {
                        return;
                    }
                    super.onScrollStateChanged(recyclerView, i);
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075k6", "0");
                    pe.this.m();
                }

                @Override // android.support.v7.widget.RecyclerView.OnScrollListener
                public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                    if (com.android.efix.d.c(new Object[]{recyclerView, new Integer(i), new Integer(i2)}, this, f24220a, false, 23875).f1422a) {
                        return;
                    }
                    super.onScrolled(recyclerView, i, i2);
                    pe.this.m();
                }
            });
            productListView.setItemAnimator(null);
        }
        NewTopUgcGuideLayout newTopUgcGuideLayout = (NewTopUgcGuideLayout) view.findViewById(R.id.pdd_res_0x7f0910c9);
        this.P = newTopUgcGuideLayout;
        if (newTopUgcGuideLayout != null) {
            newTopUgcGuideLayout.setCallback(this);
        }
        this.S = view.findViewById(R.id.pdd_res_0x7f091ed1);
        ChildRecyclerViewTrackableManager childRecyclerViewTrackableManager = new ChildRecyclerViewTrackableManager(productListView, buVar, buVar);
        childRecyclerViewTrackableManager.setMinVisibleRatio(0.75f);
        ImpressionTracker impressionTracker = new ImpressionTracker(childRecyclerViewTrackableManager);
        ChildRecyclerViewTrackableStateManager childRecyclerViewTrackableStateManager = new ChildRecyclerViewTrackableStateManager();
        if ((this.v instanceof BaseSocialFragment) && (al = ((BaseSocialFragment) this.v).al()) != null) {
            childRecyclerViewTrackableStateManager.init(impressionTracker, productListView, al, this.v);
        }
        if (this.R == null) {
            this.R = new com.xunmeng.pinduoduo.timeline.j.b(view, buVar, this.s);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o() {
        int i;
        if (!L_()) {
            return;
        }
        HashMap<Integer, Pair<Integer, Integer>> Y = Y(this.f);
        int Z = Z(this.f);
        this.t.b(Y);
        NewTopUgcGuideLayout newTopUgcGuideLayout = this.P;
        if (newTopUgcGuideLayout != null && newTopUgcGuideLayout.getVisibility() == 0) {
            Pair pair = null;
            int i2 = this.U;
            if (i2 > 0) {
                pair = (Pair) com.xunmeng.pinduoduo.aop_defensor.l.L(Y, Integer.valueOf(i2));
            }
            if (pair != null) {
                i = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) pair.second);
            } else {
                i = 0;
            }
            int dip2px = ScreenUtil.dip2px(24.0f) + Z;
            NewTopUgcGuideLayout newTopUgcGuideLayout2 = this.P;
            if (newTopUgcGuideLayout2.p()) {
                i = dip2px;
            }
            newTopUgcGuideLayout2.o(i);
        }
        this.t.e(Z);
        com.xunmeng.pinduoduo.timeline.j.b bVar = this.R;
        if (bVar != null) {
            bVar.d(this.f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p() {
        if (!L_()) {
            return;
        }
        m();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(View view, int i, int i2, int i3, int i4) {
        m();
    }
}
