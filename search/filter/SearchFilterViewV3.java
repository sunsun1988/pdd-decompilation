package com.xunmeng.pinduoduo.search.filter;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.SearchFilterProperty;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.v;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.search.filter.i;
import com.xunmeng.pinduoduo.search.s.ab;
import com.xunmeng.pinduoduo.search.s.z;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchFilterViewV3 extends AbstractSearchFilterView implements View.OnClickListener {
    private TextView A;
    private RecyclerView B;
    private RecyclerView C;
    private Object D;
    private com.xunmeng.pinduoduo.search.filter.b.a E;
    private int F;
    private int G;
    private LoadingViewHolder H;
    private View.OnClickListener I;
    private View.OnClickListener J;
    private List<com.xunmeng.pinduoduo.app_search_common.filter.k> K;
    private boolean L;
    private i M;
    private o N;
    private boolean O;
    private boolean P;
    private ImpressionTracker Q;
    private List<com.xunmeng.pinduoduo.search.filter.b.a> R;
    private int S;
    private boolean T;
    private boolean U;
    private Context w;
    private ViewGroup x;
    private FrameLayout y;
    private TextView z;
    private static final int t = com.xunmeng.pinduoduo.app_search_common.b.a.W;
    private static final int u = getSearchFilterContainerMaxHeight();
    private static final int v = com.xunmeng.pinduoduo.app_search_common.b.a.N;
    private static final com.xunmeng.pinduoduo.app_search_common.filter.entity.d V = new com.xunmeng.pinduoduo.app_search_common.filter.entity.d() { // from class: com.xunmeng.pinduoduo.search.filter.SearchFilterViewV3.1
        @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.d
        public String getDisplayText() {
            return null;
        }

        @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.d
        public String getSearchFilterParam() {
            return null;
        }
    };

    private void ag(boolean z) {
        int i;
        if (z) {
            i = this.x.getMeasuredHeight();
        } else {
            i = 0;
        }
        int b = ab.b(this.C);
        ValueAnimator valueAnimator = null;
        int i2 = u;
        if (b < i2) {
            valueAnimator = b >= i ? ValueAnimator.ofInt(i, Math.min(i2, b)) : ValueAnimator.ofInt(i, Math.max(t, b));
        } else if (b > i2 && i < i2) {
            valueAnimator = ValueAnimator.ofInt(i, i2);
        }
        if (valueAnimator != null) {
            valueAnimator.setDuration(230L).addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.xunmeng.pinduoduo.search.filter.c

                /* renamed from: a  reason: collision with root package name */
                private final SearchFilterViewV3 f20138a;

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    this.f20138a.k(valueAnimator2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20138a = this;
                }
            });
            valueAnimator.start();
        }
    }

    private void ao(int i) {
        if (i == -1) {
            return;
        }
        int i2 = 0;
        this.G = 0;
        int c = s.c(this.B);
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.B.findViewHolderForAdapterPosition(c);
        if (findViewHolderForAdapterPosition != null) {
            View view = findViewHolderForAdapterPosition.itemView;
            view.getLocationOnScreen(new int[2]);
            Rect rect = new Rect();
            view.getLocalVisibleRect(rect);
            i2 = rect.bottom - rect.top;
        }
        this.G += i2;
        if (c == i) {
            return;
        }
        while (true) {
            c++;
            if (c < i) {
                this.G += ScreenUtil.dip2px(48.0f);
            } else {
                return;
            }
        }
    }

    private void aa() {
        Context context = this.w;
        if ((context instanceof Activity) && this.S >= 0) {
            ((Activity) context).getWindow().setSoftInputMode(this.S);
        }
        v.a(this.w, this.x);
    }

    private void ab(View view, int i) {
        List<com.xunmeng.pinduoduo.app_search_common.filter.k> list = this.K;
        if (list != null) {
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V2.hasNext()) {
                com.xunmeng.pinduoduo.app_search_common.filter.k kVar = (com.xunmeng.pinduoduo.app_search_common.filter.k) V2.next();
                if (kVar != null) {
                    kVar.b(view, 1, i);
                }
            }
        }
    }

    private void ad() {
        i iVar = new i(this.w);
        this.M = iVar;
        iVar.h(new i.a(this) { // from class: com.xunmeng.pinduoduo.search.filter.b
            private final SearchFilterViewV3 b;

            @Override // com.xunmeng.pinduoduo.search.filter.i.a
            public void a(int i) {
                this.b.l(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.B.setLayoutManager(new LinearLayoutManager(this.w));
        this.B.setAdapter(this.M);
        this.B.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.search.filter.SearchFilterViewV3.2
            private boolean b = false;

            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                if (i == 0) {
                    this.b = false;
                } else if (!this.b) {
                    v.a(SearchFilterViewV3.this.w, recyclerView);
                    SearchFilterViewV3.this.C.clearFocus();
                    this.b = true;
                }
            }

            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
            }
        });
        this.N = new o(this.w, this.C);
        this.C.setLayoutManager(new LinearLayoutManager(this.w));
        this.C.setAdapter(this.N);
        this.C.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.search.filter.SearchFilterViewV3.3
            private boolean b = false;

            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                if (i == 0) {
                    this.b = false;
                } else if (!this.b) {
                    v.a(SearchFilterViewV3.this.w, recyclerView);
                    recyclerView.clearFocus();
                    this.b = true;
                }
                if (i != 1 && i != 2) {
                    SearchFilterViewV3.this.O = false;
                    return;
                }
                SearchFilterViewV3 searchFilterViewV3 = SearchFilterViewV3.this;
                searchFilterViewV3.O = !searchFilterViewV3.P;
                SearchFilterViewV3.this.P = false;
            }

            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                SearchFilterViewV3.this.af(recyclerView);
            }
        });
    }

    private void ae(int i, boolean z) {
        int c = s.c(this.C);
        int d = s.d(this.C);
        this.P = true;
        if (i <= d && i >= c) {
            int i2 = i - c;
            if (i2 >= 0 && i2 < this.C.getChildCount()) {
                int top = this.C.getChildAt(i2).getTop();
                if (z) {
                    this.C.smoothScrollBy(0, top);
                    return;
                } else {
                    this.C.scrollBy(0, top);
                    return;
                }
            }
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.C.getLayoutManager();
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPositionWithOffset(i, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void af(RecyclerView recyclerView) {
        int i;
        if (!this.O) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        int i2 = 0;
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            i = linearLayoutManager.findLastVisibleItemPosition();
            if (s.b(linearLayoutManager.getChildAt(0)) <= ScreenUtil.dip2px(38.0f)) {
                i2 = Math.min(findFirstVisibleItemPosition + 1, i);
            } else {
                i2 = findFirstVisibleItemPosition;
            }
        } else {
            i = 0;
        }
        this.M.g(i2);
        if (recyclerView.canScrollVertically(1) && i != this.N.getItemCount()) {
            this.B.smoothScrollToPosition(i2);
        } else {
            this.B.smoothScrollToPosition(this.M.getItemCount() - 1);
        }
        this.M.notifyDataSetChanged();
    }

    private void ah(com.xunmeng.pinduoduo.app_search_common.filter.c cVar, boolean z) {
        boolean z2;
        this.f20132a = cVar;
        this.R.clear();
        if ((cVar instanceof g) && ((g) cVar).ar()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            com.xunmeng.pinduoduo.search.filter.b.a aVar = new com.xunmeng.pinduoduo.search.filter.b.a(ImString.get(R.string.search_filter_category_price), cVar.u());
            aVar.e(0);
            this.R.add(aVar);
        }
        List<SearchFilterProperty> E = cVar.E();
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(E) > 0) {
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(E); i++) {
                SearchFilterProperty searchFilterProperty = (SearchFilterProperty) com.xunmeng.pinduoduo.aop_defensor.l.y(E, i);
                if (searchFilterProperty != null && !searchFilterProperty.getItems().isEmpty() && searchFilterProperty.isVisible()) {
                    com.xunmeng.pinduoduo.search.filter.b.a aVar2 = new com.xunmeng.pinduoduo.search.filter.b.a(searchFilterProperty.getName());
                    aVar2.g(searchFilterProperty);
                    aVar2.e(3);
                    this.R.add(aVar2);
                }
            }
        }
        this.M.c(this.R, z);
        this.N.c(this.R, this.I, cVar);
    }

    private int ai(int i) {
        RecyclerView.LayoutManager layoutManager = this.C.getLayoutManager();
        int i2 = 0;
        if (layoutManager instanceof LinearLayoutManager) {
            for (int findFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition(); findFirstVisibleItemPosition < i; findFirstVisibleItemPosition++) {
                RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.C.findViewHolderForAdapterPosition(findFirstVisibleItemPosition);
                if (findViewHolderForAdapterPosition != null) {
                    i2 += s.b(findViewHolderForAdapterPosition.itemView);
                }
            }
        }
        return i2;
    }

    private int aj(com.xunmeng.pinduoduo.app_search_common.filter.c cVar) {
        List<SearchFilterProperty> E;
        int u2;
        if ((this.D instanceof SearchFilterProperty.PropertyItem) && (u2 = com.xunmeng.pinduoduo.aop_defensor.l.u((E = cVar.E()))) > 0) {
            int i = 0;
            for (int i2 = 0; i2 < u2; i2++) {
                SearchFilterProperty searchFilterProperty = (SearchFilterProperty) com.xunmeng.pinduoduo.aop_defensor.l.y(E, i2);
                if (searchFilterProperty != null) {
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(searchFilterProperty.getItems());
                    while (V2.hasNext()) {
                        i++;
                        if (((SearchFilterProperty.PropertyItem) V2.next()).equals(this.D)) {
                            return i;
                        }
                    }
                    continue;
                }
            }
        }
        return -1;
    }

    private int ak(com.xunmeng.pinduoduo.app_search_common.filter.c cVar) {
        int i;
        int i2;
        Object obj = this.D;
        if (obj != null && (obj instanceof SearchFilterProperty.PropertyItem)) {
            List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> u2 = cVar.u();
            List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> v2 = cVar.v();
            List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> w = cVar.w();
            List<SearchFilterProperty> E = cVar.E();
            int i3 = 1;
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(u2) > 0) {
                i = 1;
            } else {
                i = 0;
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(v2) > 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            int i4 = i + i2;
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(w) <= 0) {
                i3 = 0;
            }
            int i5 = i4 + i3;
            int u3 = com.xunmeng.pinduoduo.aop_defensor.l.u(E);
            if (u3 > 0) {
                for (int i6 = 0; i6 < u3; i6++) {
                    SearchFilterProperty searchFilterProperty = (SearchFilterProperty) com.xunmeng.pinduoduo.aop_defensor.l.y(E, i6);
                    if (searchFilterProperty != null) {
                        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(searchFilterProperty.getItems());
                        while (V2.hasNext()) {
                            if (((SearchFilterProperty.PropertyItem) V2.next()).equals(this.D) && this.E != null && com.xunmeng.pinduoduo.aop_defensor.l.R(searchFilterProperty.getName(), this.E.getDisplayText())) {
                                return i6 + i5;
                            }
                        }
                        continue;
                    }
                }
            }
        }
        return -1;
    }

    private SearchFilterProperty al(com.xunmeng.pinduoduo.app_search_common.filter.c cVar) {
        List<SearchFilterProperty> E;
        int u2;
        if ((this.D instanceof SearchFilterProperty.PropertyItem) && cVar != null && (u2 = com.xunmeng.pinduoduo.aop_defensor.l.u((E = cVar.E()))) > 0) {
            for (int i = 0; i < u2; i++) {
                SearchFilterProperty searchFilterProperty = (SearchFilterProperty) com.xunmeng.pinduoduo.aop_defensor.l.y(E, i);
                if (searchFilterProperty != null) {
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(searchFilterProperty.getItems());
                    while (V2.hasNext()) {
                        if (((SearchFilterProperty.PropertyItem) V2.next()).equals(this.D)) {
                            return searchFilterProperty;
                        }
                    }
                    continue;
                }
            }
        }
        return null;
    }

    private void am(View view) {
        if (this.f20132a != null) {
            if (this.f20132a instanceof g) {
                ((g) this.f20132a).K();
            }
            this.T = true;
            an();
            this.f20132a.D();
            ap();
            View.OnClickListener onClickListener = this.J;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    private void ap() {
        this.H.showLoading((View) this.y, com.pushsdk.a.d, true, LoadingType.BLACK.name);
        this.L = true;
    }

    private void aq() {
        this.H.hideLoading();
        this.L = false;
    }

    @Override // com.xunmeng.pinduoduo.search.filter.AbstractSearchFilterView
    public void c(com.xunmeng.pinduoduo.app_search_common.filter.c cVar, boolean z) {
        if (cVar != null && this.I != null) {
            if (!z) {
                ag(z);
                return;
            }
            if (this.z != null) {
                if (cVar instanceof g) {
                    g gVar = (g) cVar;
                    if (!TextUtils.isEmpty(gVar.af())) {
                        com.xunmeng.pinduoduo.aop_defensor.l.O(this.z, gVar.af());
                    }
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.z, ImString.get(R.string.app_search_filter_finish));
            }
            this.N.e(getFragment());
            ah(cVar, z);
            ag(z);
            int ak = ak(cVar);
            if (ak != -1) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.C.getLayoutManager();
                LinearLayoutManager linearLayoutManager2 = (LinearLayoutManager) this.B.getLayoutManager();
                if (linearLayoutManager != null && linearLayoutManager2 != null) {
                    linearLayoutManager.scrollToPositionWithOffset(ak, this.F);
                    linearLayoutManager2.scrollToPositionWithOffset(ak, this.G);
                }
            }
            if (this.T) {
                ViewGroup.LayoutParams layoutParams = this.x.getLayoutParams();
                layoutParams.height = u;
                this.x.setLayoutParams(layoutParams);
                this.T = false;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.search.filter.AbstractSearchFilterView
    public void d(com.xunmeng.pinduoduo.app_search_common.filter.k kVar) {
        if (this.K == null) {
            this.K = new LinkedList();
        }
        if (kVar != null && !this.K.contains(kVar)) {
            this.K.add(kVar);
        }
    }

    View g() {
        int i;
        RecyclerView.ViewHolder viewHolder;
        int c = s.c(this.C);
        int d = s.d(this.C);
        int u2 = com.xunmeng.pinduoduo.aop_defensor.l.u(this.R);
        if (c < 0 || c >= u2) {
            return null;
        }
        int a2 = s.a((com.xunmeng.pinduoduo.search.filter.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.R, c));
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.C.findViewHolderForAdapterPosition(c);
        if (findViewHolderForAdapterPosition != null) {
            i = s.b(findViewHolderForAdapterPosition.itemView);
        } else {
            i = 0;
        }
        if (i < a2) {
            c = Math.min(c + 1, d);
        }
        if (c == 0) {
            return null;
        }
        RecyclerView.ViewHolder findViewHolderForAdapterPosition2 = this.C.findViewHolderForAdapterPosition(c);
        if (!(findViewHolderForAdapterPosition2 instanceof p)) {
            return null;
        }
        View childAt = ((p) findViewHolderForAdapterPosition2).g().getChildAt(0);
        if (childAt instanceof RecyclerView) {
            viewHolder = ((RecyclerView) childAt).findViewHolderForAdapterPosition(0);
        } else {
            viewHolder = null;
        }
        this.F = ai(c);
        if (viewHolder == null) {
            return null;
        }
        return viewHolder.itemView;
    }

    @Override // com.xunmeng.pinduoduo.search.filter.AbstractSearchFilterView
    public int getEvaluatedHeight() {
        return u + v;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(View view) {
        int i;
        List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> u2;
        int i2;
        Object obj;
        int i3;
        int i4;
        if (this.f20132a != null) {
            this.f20132a.y(true);
        }
        this.D = view.getTag();
        Object tag = view.getTag(R.id.pdd_res_0x7f090288);
        v.a(this.w, view);
        if (tag instanceof Integer) {
            i = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) tag);
        } else {
            i = -1;
        }
        if (i != -1 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.R)) {
            this.E = (com.xunmeng.pinduoduo.search.filter.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.R, i);
        }
        Object obj2 = this.D;
        if (obj2 instanceof SearchFilterProperty.PropertyItem) {
            SearchFilterProperty.PropertyItem propertyItem = (SearchFilterProperty.PropertyItem) obj2;
            if (propertyItem.getType() != 1) {
                EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(this.w);
                if (al(this.f20132a) != null) {
                    i4 = al(this.f20132a).getId();
                } else {
                    i4 = -1;
                }
                with.append("prop_type_id", i4).append("prop_type_idx", ak(this.f20132a)).append("prop_idx", aj(this.f20132a)).append("prop_id", propertyItem.getId()).append("is_selected", propertyItem.isSelected()).pageElSn(3423665).click().track();
                if (this.f20132a != null) {
                    if (propertyItem.isTemporarySelected()) {
                        this.f20132a.t().add(propertyItem);
                    } else {
                        this.f20132a.t().remove(propertyItem);
                    }
                }
            }
        } else if ((obj2 instanceof com.xunmeng.pinduoduo.app_search_common.filter.entity.d) && (u2 = this.f20132a.u()) != null && u2.contains(this.D)) {
            EventTrackSafetyUtils.Builder with2 = EventTrackSafetyUtils.with(this.w);
            if (al(this.f20132a) != null) {
                i2 = al(this.f20132a).getId();
            } else {
                i2 = -1;
            }
            with2.append("prop_type_id", i2).append("prop_type_idx", ak(this.f20132a)).append("price_range", ((com.xunmeng.pinduoduo.app_search_common.filter.entity.d) this.D).getDisplayText()).pageElSn(3163584).click().track();
        }
        Object[] objArr = new Object[1];
        Object obj3 = this.D;
        if (obj3 != null) {
            obj = obj3.getClass();
        } else {
            obj = "empty";
        }
        objArr[0] = obj;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074JW\u0005\u0007%s", "0", objArr);
        int ak = ak(this.f20132a);
        if (ak == s.c(this.C)) {
            int a2 = s.a((com.xunmeng.pinduoduo.search.filter.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.R, ak));
            RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.C.findViewHolderForAdapterPosition(ak);
            if (findViewHolderForAdapterPosition != null) {
                i3 = s.b(findViewHolderForAdapterPosition.itemView);
            } else {
                i3 = 0;
            }
            this.F = (i3 - a2) - ScreenUtil.dip2px(12.6f);
        } else {
            this.F = ai(ak);
        }
        ao(ak(this.f20132a));
        if (this.J != null) {
            if (this.U) {
                this.U = false;
            } else if (view.getId() != R.id.pdd_res_0x7f09187d) {
                ap();
            } else if (this.w instanceof Activity) {
                this.D = new Object();
                setVisibility(4);
            }
            this.J.onClick(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(ValueAnimator valueAnimator) {
        ViewGroup.LayoutParams layoutParams = this.x.getLayoutParams();
        layoutParams.height = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) valueAnimator.getAnimatedValue());
        this.x.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(int i) {
        v.a(this.w, this);
        ae(i, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ViewGroup.LayoutParams layoutParams = this.y.getLayoutParams();
        layoutParams.height = this.x.getMeasuredHeight() + com.xunmeng.pinduoduo.app_search_common.b.a.N;
        this.y.setLayoutParams(layoutParams);
    }

    @Override // com.xunmeng.pinduoduo.search.filter.AbstractSearchFilterView
    public void setConfirmListener(View.OnClickListener onClickListener) {
        this.J = onClickListener;
        if (this.I != null) {
            return;
        }
        View.OnClickListener onClickListener2 = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.search.filter.d

            /* renamed from: a  reason: collision with root package name */
            private final SearchFilterViewV3 f20139a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f20139a.j(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20139a = this;
            }
        };
        this.I = onClickListener2;
        this.N.d(onClickListener2);
    }

    public SearchFilterViewV3(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.E = null;
        this.G = 0;
        this.L = false;
        this.O = false;
        this.P = false;
        this.Q = null;
        this.R = new ArrayList();
        this.S = -1;
        this.T = false;
        this.U = false;
        W(context);
    }

    public SearchFilterViewV3(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.E = null;
        this.G = 0;
        this.L = false;
        this.O = false;
        this.P = false;
        this.Q = null;
        this.R = new ArrayList();
        this.S = -1;
        this.T = false;
        this.U = false;
        W(context);
    }

    private void ac() {
        this.y = (FrameLayout) findViewById(R.id.pdd_res_0x7f090730);
        this.z = (TextView) findViewById(R.id.pdd_res_0x7f09187d);
        this.A = (TextView) findViewById(R.id.pdd_res_0x7f091aea);
        this.C = (RecyclerView) findViewById(R.id.pdd_res_0x7f091380);
        this.B = (RecyclerView) findViewById(R.id.pdd_res_0x7f090ce9);
        this.x = (ViewGroup) findViewById(R.id.pdd_res_0x7f090071);
        if (z.c(this.w).a()) {
            TextView textView = this.A;
            if (textView != null) {
                textView.setTextSize(1, 18.0f);
            }
            TextView textView2 = this.z;
            if (textView2 != null) {
                textView2.setTextSize(1, 18.0f);
            }
        } else {
            TextView textView3 = this.A;
            if (textView3 != null) {
                textView3.setTextSize(1, 17.0f);
            }
            TextView textView4 = this.z;
            if (textView4 != null) {
                textView4.setTextSize(1, 17.0f);
            }
        }
        this.H = new LoadingViewHolder();
        setOnClickListener(this);
        TextView textView5 = this.z;
        if (textView5 != null) {
            textView5.setOnClickListener(this);
        }
        this.A.setOnClickListener(this);
        ad();
        ViewGroup.LayoutParams layoutParams = this.x.getLayoutParams();
        layoutParams.height = u;
        this.x.setLayoutParams(layoutParams);
        RecyclerView recyclerView = this.B;
        i iVar = this.M;
        this.Q = new ImpressionTracker(new RecyclerViewTrackableManager(recyclerView, iVar, iVar));
        this.x.addOnLayoutChangeListener(new View.OnLayoutChangeListener(this) { // from class: com.xunmeng.pinduoduo.search.filter.a

            /* renamed from: a  reason: collision with root package name */
            private final SearchFilterViewV3 f20135a;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20135a = this;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                this.f20135a.m(view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
    }

    private void an() {
        int i;
        View g = g();
        if (g != null && (g.getTag() instanceof com.xunmeng.pinduoduo.app_search_common.filter.entity.d)) {
            this.D = g.getTag();
            Object tag = g.getTag(R.id.pdd_res_0x7f090288);
            if (tag instanceof Integer) {
                i = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) tag);
            } else {
                i = -1;
            }
            if (i != -1) {
                this.E = (com.xunmeng.pinduoduo.search.filter.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.R, i);
            }
            ao(i);
            return;
        }
        this.D = null;
    }

    public static int getSearchFilterContainerMaxHeight() {
        double displayHeight = ScreenUtil.getDisplayHeight();
        Double.isNaN(displayHeight);
        return (int) (displayHeight * 0.55d);
    }

    @Override // com.xunmeng.pinduoduo.search.filter.AbstractSearchFilterView
    public void e() {
        super.e();
        ImpressionTracker impressionTracker = this.Q;
        if (impressionTracker != null) {
            impressionTracker.startTracking();
        }
    }

    @Override // com.xunmeng.pinduoduo.search.filter.AbstractSearchFilterView
    public void f() {
        super.f();
        ImpressionTracker impressionTracker = this.Q;
        if (impressionTracker != null) {
            impressionTracker.stopTracking();
        }
    }

    @Override // com.xunmeng.pinduoduo.search.sort.n
    public void i() {
        aq();
        v.a(this.w, this.x);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener;
        if (view.getId() == R.id.pdd_res_0x7f091aea) {
            am(view);
            EventTrackSafetyUtils.with(this.w).click().pageElSn(3163624).track();
            return;
        }
        if (view.getId() == R.id.pdd_res_0x7f09187d) {
            EventTrackSafetyUtils.with(this.w).click().pageElSn(3163625).track();
        }
        if (this.f20132a != null && this.f20132a.C() && (onClickListener = this.I) != null) {
            this.U = true;
            onClickListener.onClick(view);
        }
        f();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        ac();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (view instanceof AbstractSearchFilterView) {
            com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar = null;
            if (i != 8 && i != 4) {
                this.D = null;
                this.T = false;
            } else {
                aq();
                aa();
                if (this.f20132a != null) {
                    this.f20132a.y(false);
                }
                if (this.T || (this.D instanceof com.xunmeng.pinduoduo.app_search_common.filter.entity.d)) {
                    dVar = V;
                }
            }
            view.setTag(dVar);
            ab(view, i);
        }
    }

    private void W(Context context) {
        this.w = context;
    }

    @Override // com.xunmeng.pinduoduo.search.sort.n
    public boolean h() {
        return this.L;
    }
}
