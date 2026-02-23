package com.xunmeng.pinduoduo.search.filter.exposed_filter;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.xunmeng.pinduoduo.app_search_common.filter.outside.OutSideFilterModel;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.search.filter.exposed_filter.SearchExposedFilterTabBarNew;
import com.xunmeng.pinduoduo.search.s.u;
import com.xunmeng.pinduoduo.search.sort.s;
import com.xunmeng.pinduoduo.search.widgets.StopScrollNormalRecyclerView;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchExposedFilterTabBarNew extends FrameLayout implements i {
    private View i;
    private StopScrollNormalRecyclerView j;
    private final Context k;
    private s l;
    private final List<com.xunmeng.pinduoduo.app_search_common.filter.outside.a> m;
    private com.xunmeng.pinduoduo.app_search_common.filter.c n;
    private Path o;
    private RectF p;
    private Paint q;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.search.filter.exposed_filter.SearchExposedFilterTabBarNew$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass2 extends RecyclerView.OnScrollListener {
        AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b() {
            SearchExposedFilterTabBarNew.this.invalidate();
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            if (i == 0) {
                SearchExposedFilterTabBarNew.this.j.removeOnScrollListener(this);
                ThreadPool.getInstance().uiTaskWithView(SearchExposedFilterTabBarNew.this.j, ThreadBiz.Search, "SearchExposedFilterTabBarNew#dispatchDraw", new Runnable(this) { // from class: com.xunmeng.pinduoduo.search.filter.exposed_filter.b

                    /* renamed from: a  reason: collision with root package name */
                    private final SearchExposedFilterTabBarNew.AnonymousClass2 f20150a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f20150a.b();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f20150a = this;
                    }
                });
            }
        }
    }

    public SearchExposedFilterTabBarNew(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private boolean r(int i) {
        if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.m)) {
            return true;
        }
        return false;
    }

    void a() {
        StopScrollNormalRecyclerView stopScrollNormalRecyclerView = (StopScrollNormalRecyclerView) this.i.findViewById(R.id.pdd_res_0x7f0915a9);
        this.j = stopScrollNormalRecyclerView;
        if (stopScrollNormalRecyclerView == null) {
            return;
        }
        stopScrollNormalRecyclerView.setLayoutManager(new LinearLayoutManager(this.k, 0, false));
        s sVar = new s(this.k, this.j);
        this.l = sVar;
        this.j.setAdapter(sVar);
        if (u.A()) {
            this.j.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.search.filter.exposed_filter.SearchExposedFilterTabBarNew.1
                @Override // android.support.v7.widget.RecyclerView.OnScrollListener
                public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                    super.onScrollStateChanged(recyclerView, i);
                    if (i == 0) {
                        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                        if (layoutManager instanceof LinearLayoutManager) {
                            int findFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
                            if (SearchExposedFilterTabBarNew.this.n instanceof com.xunmeng.pinduoduo.search.filter.g) {
                                ((com.xunmeng.pinduoduo.search.filter.g) SearchExposedFilterTabBarNew.this.n).aG(findFirstVisibleItemPosition);
                            }
                        }
                    }
                }
            });
        }
        this.q.setStyle(Paint.Style.STROKE);
        this.q.setColor(-1184275);
        this.q.setStrokeWidth(ScreenUtil.dip2px(0.5f));
        this.o = new Path();
    }

    @Override // com.xunmeng.pinduoduo.search.filter.exposed_filter.i
    public void b(com.xunmeng.pinduoduo.app_search_common.filter.c cVar, com.xunmeng.pinduoduo.app_search_common.filter.j jVar) {
        if (cVar == null) {
            return;
        }
        this.n = cVar;
        this.l.i(false);
        this.m.clear();
        this.m.addAll(cVar.k());
        this.l.e(cVar, this.m, jVar);
    }

    @Override // com.xunmeng.pinduoduo.search.filter.exposed_filter.i
    public void c() {
        this.l.notifyDataSetChanged();
    }

    @Override // com.xunmeng.pinduoduo.search.filter.exposed_filter.i
    public boolean d(int i) {
        if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.m)) {
            return OutSideFilterModel.t((com.xunmeng.pinduoduo.app_search_common.filter.outside.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.m, i));
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        ViewGroup viewGroup;
        int i;
        int i2;
        int i3;
        int i4;
        StopScrollNormalRecyclerView stopScrollNormalRecyclerView;
        RecyclerView.ViewHolder findViewHolderForAdapterPosition;
        super.dispatchDraw(canvas);
        StopScrollNormalRecyclerView stopScrollNormalRecyclerView2 = this.j;
        if (stopScrollNormalRecyclerView2 != null && stopScrollNormalRecyclerView2.getScrollState() != 0) {
            this.j.addOnScrollListener(new AnonymousClass2());
            return;
        }
        int dip2px = ScreenUtil.dip2px(0.5f);
        int dip2px2 = ScreenUtil.dip2px(2.0f);
        int dip2px3 = ScreenUtil.dip2px(14.0f);
        if (dip2px > 0) {
            int measuredHeight = getMeasuredHeight() - (dip2px / 2);
            int measuredWidth = getMeasuredWidth();
            ViewGroup viewGroup2 = null;
            if (r(this.l.h()) && (stopScrollNormalRecyclerView = this.j) != null && (findViewHolderForAdapterPosition = stopScrollNormalRecyclerView.findViewHolderForAdapterPosition(this.l.h())) != null) {
                ViewGroup viewGroup3 = (ViewGroup) findViewHolderForAdapterPosition.itemView;
                viewGroup2 = (ViewGroup) findViewHolderForAdapterPosition.itemView.findViewById(R.id.pdd_res_0x7f0906b9);
                viewGroup = viewGroup3;
            } else {
                viewGroup = null;
            }
            if (viewGroup2 != null && viewGroup != null && !d(this.l.h())) {
                int left = viewGroup2.getLeft();
                int right = viewGroup2.getRight();
                int top = viewGroup2.getTop();
                int left2 = viewGroup.getLeft();
                this.o.rewind();
                float f = measuredHeight;
                this.o.moveTo(0.0f, f);
                this.o.lineTo(i - dip2px2, f);
                float f2 = measuredHeight - (dip2px2 * 2);
                float f3 = left + left2;
                this.p.set(i - i3, f2, f3, f);
                this.o.arcTo(this.p, 90.0f, -90.0f);
                this.o.lineTo(f3, top + dip2px3);
                float f4 = top;
                float f5 = top + (dip2px3 * 2);
                this.p.set(f3, f4, i + i4, f5);
                this.o.arcTo(this.p, 180.0f, 90.0f);
                this.o.lineTo(i2 - dip2px3, f4);
                float f6 = right + left2;
                this.p.set(i2 - i4, f4, f6, f5);
                this.o.arcTo(this.p, 270.0f, 90.0f);
                this.o.lineTo(f6, measuredHeight - dip2px2);
                this.p.set(f6, f2, i2 + i3, f);
                this.o.arcTo(this.p, 180.0f, -90.0f);
                this.o.lineTo(measuredWidth, f);
                canvas.drawPath(this.o, this.q);
                return;
            }
            float f7 = measuredHeight;
            canvas.drawLine(0.0f, f7, measuredWidth, f7, this.q);
        }
    }

    @Override // com.xunmeng.pinduoduo.search.filter.exposed_filter.i
    public void e(boolean z) {
        this.l.g();
        s sVar = this.l;
        sVar.notifyItemChanged(sVar.h());
    }

    public void f() {
        StopScrollNormalRecyclerView stopScrollNormalRecyclerView = this.j;
        if (stopScrollNormalRecyclerView == null) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = stopScrollNormalRecyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(0, 0);
        }
    }

    @Override // com.xunmeng.pinduoduo.search.filter.exposed_filter.i
    public void setExposedViewVisible(boolean z) {
        StopScrollNormalRecyclerView stopScrollNormalRecyclerView = this.j;
        if (stopScrollNormalRecyclerView != null) {
            stopScrollNormalRecyclerView.setScroll(!z);
        }
    }

    @Override // com.xunmeng.pinduoduo.search.filter.exposed_filter.i
    public void setLoadingData(boolean z) {
        this.l.i(z);
    }

    public void setOnCollapseExposedFilterListener(com.xunmeng.pinduoduo.app_search_common.filter.g gVar) {
        s sVar = this.l;
        if (sVar != null) {
            sVar.j(gVar);
        }
    }

    public SearchExposedFilterTabBarNew(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = new ArrayList();
        this.p = new RectF();
        this.q = new Paint(1);
        this.i = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c047d, (ViewGroup) this, true);
        this.k = context;
        a();
    }
}
