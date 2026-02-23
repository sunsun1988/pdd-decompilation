package com.xunmeng.pinduoduo.search.sort;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.aimi.android.common.util.BarUtils;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pinduoduo.app_search_common.filter.IExposedFilterTabBarController;
import com.xunmeng.pinduoduo.app_search_common.filter.IExposedFilterViewController;
import com.xunmeng.pinduoduo.app_search_common.filter.outside.a;
import com.xunmeng.pinduoduo.app_search_common.sort.IInnerFilterViewController;
import com.xunmeng.pinduoduo.app_search_common.sort.ISortBarController;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.search.filter.AbstractSearchFilterView;
import com.xunmeng.pinduoduo.search.filter.SearchInnerFilterViewController;
import com.xunmeng.pinduoduo.search.filter.exposed_filter.SearchExposedFilterItemView;
import com.xunmeng.pinduoduo.search.filter.exposed_filter.SearchExposedFilterTabBarController;
import com.xunmeng.pinduoduo.search.filter.exposed_filter.SearchExposedFilterViewController;
import com.xunmeng.pinduoduo.search.sort.dynamic_sort.SearchSortBarController;
import com.xunmeng.pinduoduo.search.widgets.AnchorView;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends SimpleHolder<Object> implements com.xunmeng.pinduoduo.app_search_common.filter.k, com.xunmeng.pinduoduo.app_search_common.sort.h, n, q {
    private static final int Z;
    private static final int aa;
    public static final String g = "com.xunmeng.pinduoduo.search.sort.a";
    private int ab;
    private Context ac;
    private r ad;
    private IInnerFilterViewController ae;
    private View af;
    private boolean ag;
    private com.xunmeng.pinduoduo.search.viewmodel.a ah;
    private View ai;
    private final int aj;
    private boolean ak;
    private final InterfaceC0834a al;
    private com.xunmeng.pinduoduo.app_search_common.filter.h am;
    private int[] an;
    private boolean ao;
    private boolean ap;
    private int[] aq;
    private int ar;
    private View as;
    private int at;
    private com.xunmeng.pinduoduo.app_search_common.filter.g au;
    private final x av;
    private View.OnClickListener aw;
    private com.xunmeng.pinduoduo.app_search_common.filter.j ax;
    public o j;
    public final com.xunmeng.pinduoduo.search.k.j k;
    public IExposedFilterViewController l;
    public IExposedFilterTabBarController m;
    public ISortBarController n;
    public int o;
    public com.xunmeng.pinduoduo.search.filter.g p;
    protected PDDFragment q;
    public boolean r;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.search.sort.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0834a {
        void C();

        void U(int i);
    }

    private void aB(Object obj, boolean z) {
        if (obj != null) {
            if (z && (obj instanceof com.xunmeng.pinduoduo.app_search_common.filter.entity.d)) {
                this.j.e(0);
                this.p.B(false);
                return;
            }
            this.p.B(true);
        } else if (this.p.ai()) {
            this.j.e(0);
            this.p.B(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.search.sort.q
    public void H(com.xunmeng.pinduoduo.search.filter.g gVar, boolean z, int i) {
        A(false);
        this.ae.setData(gVar, i == 2);
    }

    public boolean I(View view, int i) {
        int[] iArr = new int[2];
        if (view instanceof AbstractSearchFilterView) {
            if (!this.j.f(this.ai)) {
                return false;
            }
            this.ai.getLocationOnScreen(iArr);
            iArr[1] = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1) + this.n.getSortBarHeight();
            if (com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1) + Z + ((AbstractSearchFilterView) view).getEvaluatedHeight() <= this.aj) {
                return false;
            }
            return true;
        } else if (!(view instanceof SearchExposedFilterItemView)) {
            return false;
        } else {
            IExposedFilterTabBarController iExposedFilterTabBarController = this.m;
            if (iExposedFilterTabBarController != null) {
                iExposedFilterTabBarController.getContentView().getLocationOnScreen(iArr);
                iArr[1] = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1) + this.m.getMeasuredHeight();
            }
            int b = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1) + Z;
            if (i <= 0) {
                i = ((SearchExposedFilterItemView) view).getEvaluatedHeight();
            }
            if (b + i <= this.aj) {
                return false;
            }
            return true;
        }
    }

    int w(AnchorView anchorView, int i, int i2, int i3, int i4) {
        boolean z;
        int i5;
        int i6 = i2 - i;
        boolean g2 = this.j.g();
        int i7 = 0;
        if (!g2 && !anchorView.a()) {
            int i8 = (-this.itemView.getHeight()) - i3;
            if (i8 >= (-this.aj)) {
                i7 = i8;
            }
            if (this.ag) {
                if (!com.xunmeng.pinduoduo.search.s.u.y() && i6 == 0) {
                    i6 -= i4;
                }
                return Math.max(i6, i7 - i4);
            }
            return i7;
        }
        int[] iArr = this.an;
        iArr[1] = 0;
        iArr[0] = 0;
        int[] iArr2 = {0, 0};
        int[] iArr3 = {0, 0};
        if (com.xunmeng.pinduoduo.search.s.o.d()) {
            ViewParent parent = this.itemView.getParent();
            if (parent instanceof View) {
                ((View) parent).getLocationInWindow(iArr3);
            }
        }
        anchorView.getLocationOnScreen(iArr2);
        anchorView.getLocationInWindow(this.an);
        if (com.xunmeng.pinduoduo.search.s.o.d()) {
            if (this.ah.aD()) {
                if (this.at == -1) {
                    this.at = ScreenUtil.getStatusBarHeight(anchorView.getContext());
                }
                int[] iArr4 = this.an;
                iArr4[1] = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr4, 1) - (i3 - this.at);
            } else {
                int[] iArr5 = this.an;
                iArr5[1] = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr5, 1) - i3;
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.b(this.an, 1) != com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 1) && com.xunmeng.pinduoduo.search.s.u.Q()) {
            int[] iArr6 = this.an;
            iArr6[1] = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr6, 1) - (i3 - ScreenUtil.getStatusBarHeight(anchorView.getContext()));
        } else {
            int[] iArr7 = this.an;
            iArr7[1] = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr7, 1) - i3;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.b(this.an, 1) <= 0 && anchorView.getWindowVisibility() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            i5 = com.xunmeng.pinduoduo.aop_defensor.l.b(this.an, 1) - com.xunmeng.pinduoduo.aop_defensor.l.b(iArr3, 1);
        } else {
            int b = com.xunmeng.pinduoduo.aop_defensor.l.b(this.an, 1) - com.xunmeng.pinduoduo.aop_defensor.l.b(iArr3, 1);
            if (this.ag) {
                i7 = i4;
            }
            i5 = b - i7;
        }
        if (!com.xunmeng.pinduoduo.search.s.u.y() && this.ag && i6 == 0) {
            i6 -= i4;
        }
        if (g2) {
            i5 = Math.max(i6, i5);
        }
        return i5;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ValueAnimator y(AnchorView anchorView, int i, int i2, int i3, final View view, com.xunmeng.pinduoduo.search.left_brand_bar.c cVar) {
        boolean z;
        int b;
        int i4;
        final int i5;
        if (anchorView == null) {
            return null;
        }
        this.n.setVisible(!this.ah.ai());
        int sortBarHeight = this.n.getSortBarHeight();
        if (this.ao && this.ap) {
            this.j.c();
            return null;
        }
        int i6 = i2 - i;
        boolean g2 = this.j.g();
        if (!g2 && !anchorView.a()) {
            i5 = (-this.itemView.getHeight()) - i3;
            if (i5 < (-this.aj)) {
                i5 = 0;
            }
            if (this.ag) {
                if (!com.xunmeng.pinduoduo.search.s.u.y() && i6 == 0) {
                    i6 -= sortBarHeight;
                }
                i5 = Math.max(i6, i5 - sortBarHeight);
            }
        } else {
            int[] iArr = this.an;
            iArr[1] = 0;
            iArr[0] = 0;
            anchorView.getLocationOnScreen(iArr);
            int[] iArr2 = this.an;
            iArr2[1] = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 1) - i3;
            int[] iArr3 = {0, 0};
            if (com.xunmeng.pinduoduo.search.s.o.d()) {
                ViewParent parent = this.itemView.getParent();
                if (parent instanceof View) {
                    ((View) parent).getLocationInWindow(iArr3);
                }
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.b(this.an, 1) <= 0 && anchorView.getWindowVisibility() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                b = com.xunmeng.pinduoduo.aop_defensor.l.b(this.an, 1);
                i4 = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr3, 1);
            } else {
                b = com.xunmeng.pinduoduo.aop_defensor.l.b(this.an, 1) - com.xunmeng.pinduoduo.aop_defensor.l.b(iArr3, 1);
                if (this.ag) {
                    i4 = sortBarHeight;
                } else {
                    i4 = 0;
                }
            }
            i5 = b - i4;
            if (!com.xunmeng.pinduoduo.search.s.u.y() && this.ag && i6 == 0) {
                i6 -= sortBarHeight;
            }
            if (g2) {
                i5 = Math.max(i6, i5);
            }
        }
        int translationY = (int) this.itemView.getTranslationY();
        ValueAnimator ofInt = ValueAnimator.ofInt((int) this.itemView.getTranslationY(), i5);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this, view, i5) { // from class: com.xunmeng.pinduoduo.search.sort.g

            /* renamed from: a  reason: collision with root package name */
            private final a f20451a;
            private final View b;
            private final int c;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f20451a.S(this.b, this.c, valueAnimator);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20451a = this;
                this.b = view;
                this.c = i5;
            }
        });
        r rVar = this.ad;
        if (rVar != null && translationY != i5) {
            rVar.a(translationY, i5);
        }
        int i7 = aa + this.ab;
        if (cVar != null) {
            cVar.d(i5, i7);
        }
        if (i5 <= 0) {
            this.p.B(true);
        } else if (i5 > i7) {
            this.p.B(false);
        }
        View view2 = this.af;
        if (view2 != null) {
            view2.setTranslationY(sortBarHeight);
        }
        return ofInt;
    }

    private void aA(boolean z) {
        if (this.r != z) {
            this.r = z;
            if (z) {
                com.xunmeng.pinduoduo.search.s.x.e(this.itemView.getContext(), IEventTrack.Op.IMPR, P());
            }
        }
    }

    private void ay() {
        LayoutInflater from = LayoutInflater.from(this.ac);
        View findById = findById(R.id.pdd_res_0x7f091d37);
        this.as = findById;
        com.xunmeng.pinduoduo.aop_defensor.l.T(findById, 8);
        this.as.setOnClickListener(c.f20428a);
        SearchSortBarController searchSortBarController = new SearchSortBarController(this.ar);
        this.n = searchSortBarController;
        this.ai = searchSortBarController.build().d(from, (ViewGroup) findById(R.id.pdd_res_0x7f091572)).b(this.p).c(this.ah).a(this.k).e();
        this.af = findById(R.id.pdd_res_0x7f091576);
        az();
        SearchInnerFilterViewController searchInnerFilterViewController = new SearchInnerFilterViewController();
        this.ae = searchInnerFilterViewController;
        searchInnerFilterViewController.setFragment(this.q);
        SearchExposedFilterTabBarController searchExposedFilterTabBarController = new SearchExposedFilterTabBarController();
        this.m = searchExposedFilterTabBarController;
        searchExposedFilterTabBarController.setSourceType(this.ar);
        this.m.initView(from, (ViewGroup) findById(R.id.pdd_res_0x7f091572));
        IExposedFilterTabBarController iExposedFilterTabBarController = this.m;
        if (iExposedFilterTabBarController instanceof SearchExposedFilterTabBarController) {
            ((SearchExposedFilterTabBarController) iExposedFilterTabBarController).setOnCollapseExposedFilterListener(this.au);
            if (this.ar == 2) {
                ((SearchExposedFilterTabBarController) this.m).setMallFilterClickListener(this.av);
            }
        }
        SearchExposedFilterViewController searchExposedFilterViewController = new SearchExposedFilterViewController();
        this.l = searchExposedFilterViewController;
        searchExposedFilterViewController.initView(from, (ViewGroup) this.itemView);
        IExposedFilterViewController iExposedFilterViewController = this.l;
        if (iExposedFilterViewController instanceof SearchExposedFilterViewController) {
            ((SearchExposedFilterViewController) iExposedFilterViewController).setOnCollapseExposedFilterListener(this.au);
        }
        this.af.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.search.sort.d

            /* renamed from: a  reason: collision with root package name */
            private final a f20429a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f20429a.W(view, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20429a = this;
            }
        });
        this.n.setSortFilterController(this);
        this.l.addOnWindowVisibilityChangedListener(this);
        this.l.setConfirmListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.search.sort.e

            /* renamed from: a  reason: collision with root package name */
            private final a f20450a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f20450a.U(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20450a = this;
            }
        });
        this.l.setOnDeleteFilterListener(new com.xunmeng.pinduoduo.app_search_common.filter.h(this) { // from class: com.xunmeng.pinduoduo.search.sort.f
            private final a b;

            @Override // com.xunmeng.pinduoduo.app_search_common.filter.h
            public void a(com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar) {
                this.b.T(dVar);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    private void az() {
        if (this.au == null) {
            this.au = new com.xunmeng.pinduoduo.app_search_common.filter.g() { // from class: com.xunmeng.pinduoduo.search.sort.a.4
                @Override // com.xunmeng.pinduoduo.app_search_common.filter.g
                public void a(int i) {
                    a.this.G(i);
                }

                @Override // com.xunmeng.pinduoduo.app_search_common.filter.g
                public void b() {
                    if (a.this.u()) {
                        a.this.E();
                    }
                }

                @Override // com.xunmeng.pinduoduo.app_search_common.filter.g
                public void c(int i, int i2) {
                    a.this.G(i);
                    a aVar = a.this;
                    if (aVar.I(aVar.l.getContentView(), i2)) {
                        a.this.j.c();
                        a.this.p.B(true);
                    }
                }

                @Override // com.xunmeng.pinduoduo.app_search_common.filter.g
                public void d(int i) {
                    a.this.l.setData(a.this.p, i, true);
                }
            };
        }
    }

    public void A(boolean z) {
        IExposedFilterTabBarController iExposedFilterTabBarController = this.m;
        if (iExposedFilterTabBarController == null) {
            return;
        }
        iExposedFilterTabBarController.initTabBar(this.p, this.ax, z);
        if (z()) {
            this.m.setVisibility(8);
            this.ag = false;
            return;
        }
        this.m.setVisibility(0);
        if (this.m.getMeasuredHeight() == 0) {
            HandlerBuilder.getMainHandler(ThreadBiz.Search).post("SearchSortFilterViewHolder#invalidateExposedFilterTabBar", new Runnable(this) { // from class: com.xunmeng.pinduoduo.search.sort.h

                /* renamed from: a  reason: collision with root package name */
                private final a f20452a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f20452a.R();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20452a = this;
                }
            });
        }
        this.ag = true;
    }

    public void B() {
        this.n.invalidateSortFilterView();
    }

    public void C() {
        IExposedFilterTabBarController iExposedFilterTabBarController = this.m;
        if (iExposedFilterTabBarController instanceof SearchExposedFilterTabBarController) {
            ((SearchExposedFilterTabBarController) iExposedFilterTabBarController).resetScrollState();
        }
    }

    public boolean D() {
        if (this.l.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public void E() {
        this.l.dismiss();
    }

    public void F() {
        this.itemView.measure(-1, -2);
    }

    public void G(int i) {
        this.l.setData(this.p, i, true);
        IExposedFilterTabBarController iExposedFilterTabBarController = this.m;
        if (iExposedFilterTabBarController != null) {
            this.l.showAsDropDown(iExposedFilterTabBarController.getContentView());
        }
        this.o = i;
    }

    public void J(boolean z, boolean z2) {
        if (this.p.ai() || z) {
            this.p.B(false);
            if (z2) {
                this.j.b(true);
            } else {
                this.j.d();
            }
        }
    }

    public void L(boolean z) {
        IExposedFilterTabBarController iExposedFilterTabBarController = this.m;
        if (iExposedFilterTabBarController != null) {
            iExposedFilterTabBarController.setLoadingData(z);
        }
    }

    public void N() {
        this.n.invalidateSortFilterBrandView();
    }

    public boolean O() {
        View contentView;
        IExposedFilterTabBarController iExposedFilterTabBarController = this.m;
        if (iExposedFilterTabBarController == null || (contentView = iExposedFilterTabBarController.getContentView()) == null || contentView.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public String P() {
        List<com.xunmeng.pinduoduo.app_search_common.filter.outside.a> k = this.p.k();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(k); i++) {
            com.xunmeng.pinduoduo.app_search_common.filter.outside.a aVar = (com.xunmeng.pinduoduo.app_search_common.filter.outside.a) com.xunmeng.pinduoduo.aop_defensor.l.y(k, i);
            if (aVar != null && !TextUtils.isEmpty(aVar.getDisplayText())) {
                sb.append(aVar.e);
                sb.append(",");
            }
        }
        int length = sb.length();
        if (length > 1) {
            sb.deleteCharAt(length - 1);
        }
        return sb.toString();
    }

    public void Q(AnchorView anchorView) {
        IExposedFilterViewController iExposedFilterViewController = this.l;
        if (iExposedFilterViewController instanceof SearchExposedFilterViewController) {
            ((SearchExposedFilterViewController) iExposedFilterViewController).setAnchorSortView(anchorView);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void R() {
        ViewParent parent;
        IExposedFilterTabBarController iExposedFilterTabBarController = this.m;
        if (iExposedFilterTabBarController != null && (parent = iExposedFilterTabBarController.getParent()) != null) {
            parent.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void S(View view, int i, ValueAnimator valueAnimator) {
        this.itemView.setTranslationY(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) valueAnimator.getAnimatedValue()));
        view.setScrollY(i - com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) valueAnimator.getAnimatedValue()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void T(com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar) {
        IExposedFilterTabBarController iExposedFilterTabBarController;
        this.l.dismiss();
        IExposedFilterTabBarController iExposedFilterTabBarController2 = this.m;
        if (iExposedFilterTabBarController2 != null) {
            iExposedFilterTabBarController2.setLoadingData(true);
        }
        this.ae.setData(this.p, true);
        if (this.ar == 0 && (iExposedFilterTabBarController = this.m) != null) {
            iExposedFilterTabBarController.initTabBar(this.p, this.ax, false);
        }
        this.n.invalidateSortFilterView();
        this.am.a(dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void V(boolean z) {
        if (z) {
            this.p.aN(true);
            if (this.m != null) {
                if (!TextUtils.isEmpty(this.p.aO())) {
                    com.xunmeng.pinduoduo.app_toast.utils.f.showActivityToast((Activity) this.ac, this.p.aO());
                    this.p.aP(null);
                }
                this.m.initTabBar(this.p, this.ax, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Y(com.xunmeng.pinduoduo.app_search_common.filter.c cVar, boolean z) {
        IExposedFilterTabBarController iExposedFilterTabBarController = this.m;
        if (iExposedFilterTabBarController != null) {
            iExposedFilterTabBarController.initTabBar(cVar, this.ax, z);
        }
        this.n.invalidateSortFilterView();
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.sort.h
    public boolean a() {
        if (this.ae.getViewVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.k
    public void b(View view, int i, int i2) {
        boolean z;
        if (view == null) {
            return;
        }
        if (i2 == 0) {
            z = true;
        } else {
            z = false;
        }
        Object tag = view.getTag();
        View view2 = this.af;
        if (view2 != null) {
            if (z && i != 3) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view2, 0);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view2, 8);
            }
        }
        if (view instanceof SearchExposedFilterItemView) {
            IExposedFilterTabBarController iExposedFilterTabBarController = this.m;
            if (iExposedFilterTabBarController != null) {
                iExposedFilterTabBarController.setExposedViewVisible(z);
            }
            if (!z) {
                IExposedFilterTabBarController iExposedFilterTabBarController2 = this.m;
                if (iExposedFilterTabBarController2 != null) {
                    iExposedFilterTabBarController2.invalidateCurSelectedTabBarUI(true);
                }
                this.o = -1;
                if (this.ak && this.p.ai()) {
                    aB(tag, false);
                }
            }
        } else if ((view instanceof AbstractSearchFilterView) && !z) {
            this.ao = false;
            if (this.ap || this.p.ai()) {
                this.j.d();
                this.p.B(false);
            }
            this.ap = false;
            this.p.aj();
        }
        this.ak = true;
        this.al.U(i2);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.sort.h
    public void c() {
        this.ae.dismissView();
    }

    @Override // com.xunmeng.pinduoduo.search.sort.n
    public boolean h() {
        return this.ae.isLocalLoadingShow();
    }

    @Override // com.xunmeng.pinduoduo.search.sort.n
    public void i() {
        this.ae.hideLocalLoading();
    }

    public void s(boolean z) {
        if (z) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.as, 0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.as, 8);
        }
    }

    public boolean t() {
        int l = BarUtils.l(this.ac);
        int dip2px = ScreenUtil.dip2px(50.0f);
        int measuredHeight = this.ai.getMeasuredHeight();
        IExposedFilterTabBarController iExposedFilterTabBarController = this.m;
        if (iExposedFilterTabBarController != null) {
            iExposedFilterTabBarController.getContentView().getLocationOnScreen(this.aq);
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.b(this.aq, 0) > l + dip2px + measuredHeight) {
            return false;
        }
        return true;
    }

    public boolean u() {
        IExposedFilterViewController iExposedFilterViewController = this.l;
        if (iExposedFilterViewController instanceof SearchExposedFilterViewController) {
            return ((SearchExposedFilterViewController) iExposedFilterViewController).isCollapseExposedFilterViewShown();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v(AnchorView anchorView, int i, int i2, int i3, com.xunmeng.pinduoduo.search.left_brand_bar.c cVar, int i4) {
        if (anchorView == null) {
            return;
        }
        boolean z = true;
        this.n.setVisible(!this.ah.ai());
        int sortBarHeight = this.n.getSortBarHeight();
        if (this.ao && this.ap) {
            this.j.c();
            return;
        }
        int w = w(anchorView, i, i2, i3, sortBarHeight);
        int translationY = (int) this.itemView.getTranslationY();
        this.itemView.setTranslationY(w);
        r rVar = this.ad;
        if (rVar != null && translationY != w) {
            rVar.a(translationY, w);
        }
        int i5 = aa + this.ab;
        if (cVar != null) {
            cVar.d(w, i5);
        }
        if (w <= 0) {
            this.p.B(true);
        } else if (w > i5) {
            this.p.B(false);
        }
        if (w > (-sortBarHeight)) {
            z = false;
        }
        aA(z);
        View view = this.af;
        if (view != null) {
            view.setTranslationY(sortBarHeight);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int x() {
        if (this.ag) {
            return this.n.getSortBarHeight();
        }
        return 0;
    }

    public boolean z() {
        if (this.ar == 2) {
            return this.p.l().isEmpty();
        }
        return this.p.k().isEmpty();
    }

    static {
        double displayHeight = ScreenUtil.getDisplayHeight();
        Double.isNaN(displayHeight);
        Z = (int) (displayHeight * 0.17d);
        aa = NewBaseApplication.getContext().getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f080127);
    }

    public a(View view, com.xunmeng.pinduoduo.search.viewmodel.a aVar, com.xunmeng.pinduoduo.search.k.j jVar, o oVar, com.xunmeng.pinduoduo.app_search_common.filter.h hVar, InterfaceC0834a interfaceC0834a, PDDFragment pDDFragment, int i) {
        super(view);
        this.ab = 0;
        this.o = -1;
        this.ak = true;
        this.an = new int[]{0, 0};
        this.ao = false;
        this.ap = false;
        this.aq = new int[]{0, 0};
        this.at = -1;
        this.av = new x() { // from class: com.xunmeng.pinduoduo.search.sort.a.1
            @Override // com.xunmeng.pinduoduo.search.sort.x
            public void b(int i2) {
                a.this.p.S(false);
                a.this.E();
                a.this.p.B(true);
                a.this.k.e(4, null);
            }
        };
        this.aw = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.search.sort.a.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                a.this.n.invalidateSortFilterView();
                if (a.this.m != null) {
                    a.this.m.syncViewState();
                }
                a.this.p.B(true);
                a.this.k.e(2, null);
            }
        };
        this.ax = new com.xunmeng.pinduoduo.app_search_common.filter.j() { // from class: com.xunmeng.pinduoduo.search.sort.a.3
            @Override // com.xunmeng.pinduoduo.app_search_common.filter.j
            public void a(int i2, View view2) {
                a.this.c();
                if (a.this.r) {
                    com.xunmeng.pinduoduo.search.s.x.e(view2.getContext(), IEventTrack.Op.CLICK, a.this.P());
                }
                if (a.this.m != null && a.this.m.isDirectClickFilter(i2)) {
                    a.this.E();
                    if (a.this.t()) {
                        a.this.p.B(true);
                    }
                    a.this.m.setLoadingData(true);
                    a.this.k.e(4, null);
                } else if (i2 == a.this.o) {
                    a.this.E();
                    a.this.J(false, true);
                } else {
                    if (a.this.l.getVisibility() != 0) {
                        a.this.p.B(false);
                    }
                    a.this.G(i2);
                    a aVar2 = a.this;
                    if (aVar2.I(aVar2.l.getContentView(), 0)) {
                        a.this.j.c();
                        a.this.p.B(true);
                    }
                }
            }
        };
        this.ah = aVar;
        this.p = aVar.J();
        this.k = (com.xunmeng.pinduoduo.search.k.j) com.xunmeng.pinduoduo.basekit.util.q.e(jVar);
        this.ac = view.getContext();
        this.j = oVar;
        this.am = hVar;
        this.al = interfaceC0834a;
        this.q = pDDFragment;
        this.ar = i;
        this.aj = com.xunmeng.pinduoduo.app_search_common.b.a.aa;
        this.at = ScreenUtil.getStatusBarHeight(this.ac);
        this.p.p(new com.xunmeng.pinduoduo.app_search_common.filter.i(this) { // from class: com.xunmeng.pinduoduo.search.sort.b
            private final a b;

            @Override // com.xunmeng.pinduoduo.app_search_common.filter.i
            public void a(com.xunmeng.pinduoduo.app_search_common.filter.c cVar, boolean z) {
                this.b.Y(cVar, z);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        ay();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void U(View view) {
        Object tag = view.getTag();
        if (tag instanceof a.C0422a) {
            a.C0422a c0422a = (a.C0422a) tag;
            this.p.B(true);
            IExposedFilterTabBarController iExposedFilterTabBarController = this.m;
            if (iExposedFilterTabBarController != null) {
                iExposedFilterTabBarController.setLoadingData(true);
            }
            if (c0422a.k) {
                com.xunmeng.pinduoduo.search.s.x.f(this.ac, IEventTrack.Op.CLICK, c0422a.getDisplayText(), c0422a.l);
                this.k.e(4, new com.xunmeng.pinduoduo.app_search_common.d.i(this) { // from class: com.xunmeng.pinduoduo.search.sort.i
                    private final a b;

                    @Override // com.xunmeng.pinduoduo.app_search_common.d.i
                    public void a(boolean z) {
                        this.b.V(z);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
                return;
            }
            this.k.e(4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean W(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (u()) {
                ((SearchExposedFilterViewController) this.l).updateViewAndNotifyData(false);
            } else {
                e();
            }
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.sort.h
    public void d(View view) {
        if (a()) {
            return;
        }
        if (!this.p.av() && this.ae.getContentView() != null) {
            this.ae.setData(this.p, false);
        } else {
            ((SearchInnerFilterViewController) this.ae).initView(LayoutInflater.from(this.ac), (ViewGroup) this.itemView);
            this.ae.setConfirmListener(this.aw);
            this.ae.bindData(this.p);
            this.ae.addOnWindowVisibilityChangedListener(this);
            this.ae.setData(this.p, true);
            this.p.aw(false);
        }
        this.al.C();
        this.ak = false;
        boolean D = D();
        e();
        IInnerFilterViewController iInnerFilterViewController = this.ae;
        if (view == null) {
            view = this.ai;
        }
        iInnerFilterViewController.showAsDropDown(view);
        this.ao = true;
        this.ap = false;
        if (!D) {
            this.p.B(false);
        }
        if (I(this.ae.getContentView(), 0)) {
            this.j.c();
            this.p.B(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.sort.h
    public void e() {
        E();
        c();
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.sort.h
    public boolean f() {
        if (!a() && !D()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void X(View view) {
    }

    public void K(boolean z) {
        this.ap = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void M(r rVar) {
        this.ad = rVar;
    }
}
