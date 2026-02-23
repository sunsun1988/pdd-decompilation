package com.xunmeng.pinduoduo.app_search_common.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.ui.widget.tags.SeeMoreAdapter;
import com.xunmeng.pinduoduo.ui.widget.tags.SeeMoreTagLayout;
import com.xunmeng.pinduoduo.ui.widget.tags.TagRect;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class SearchSeeMoreTagLayout extends SeeMoreTagLayout {
    private static final int j = com.xunmeng.pinduoduo.app_search_common.b.a.g;
    private static final int k = com.xunmeng.pinduoduo.app_search_common.b.a.m;
    private static final int s = ScreenUtil.dip2px(123.0f);
    private View l;
    private com.xunmeng.pinduoduo.app_search_common.history.internal.a m;
    private boolean n;
    private boolean o;
    private int p;
    private a q;
    private View.OnLongClickListener r;
    private BaseFragment t;
    private final Runnable u;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public class a implements View.OnLongClickListener {
        private a() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (SearchSeeMoreTagLayout.this.l != null && SearchSeeMoreTagLayout.this.n) {
                SearchSeeMoreTagLayout.this.l.setTranslationX(view.getRight() - SearchSeeMoreTagLayout.k);
                SearchSeeMoreTagLayout.this.l.setTranslationY(view.getTop() - SearchSeeMoreTagLayout.j);
                l.T(SearchSeeMoreTagLayout.this.l, 0);
                SearchSeeMoreTagLayout.this.l.setTag(view);
                if (SearchSeeMoreTagLayout.this.r != null) {
                    SearchSeeMoreTagLayout.this.r.onLongClick(view);
                    return true;
                }
                return true;
            }
            return true;
        }
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.tags.SeeMoreTagLayout, com.xunmeng.pinduoduo.ui.widget.tags.ITagLayout
    public void drawLayout() {
        int count;
        View view;
        this.seeMore = false;
        this.childRectList.clear();
        this.seeMoreIndex = -1;
        com.xunmeng.pinduoduo.app_search_common.history.internal.a aVar = this.m;
        if (aVar != null && (count = aVar.getCount()) != 0) {
            int childCountExceptSeeMore = getChildCountExceptSeeMore();
            int min = Math.min(childCountExceptSeeMore, count);
            removeViews(min, getChildCount() - min);
            for (int i = 0; i < count; i++) {
                com.xunmeng.pinduoduo.app_search_common.history.internal.a aVar2 = this.m;
                if (i < childCountExceptSeeMore) {
                    view = getChildAt(i);
                } else {
                    view = null;
                }
                View view2 = aVar2.getView(i, view, null);
                view2.setTag(Integer.valueOf(i));
                view2.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.app_search_common.widgets.c

                    /* renamed from: a  reason: collision with root package name */
                    private final SearchSeeMoreTagLayout f7858a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view3) {
                        this.f7858a.c(view3);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7858a = this;
                    }
                });
                view2.setOnLongClickListener(this.q);
                if (i >= childCountExceptSeeMore) {
                    addView(view2);
                }
                this.childRectList.add(new TagRect());
            }
            if (this.n) {
                if (this.l == null) {
                    View o = this.m.o();
                    this.l = o;
                    l.T(o, 8);
                }
                addView(this.l);
            }
            if (getChildCount() > 0 && this.o) {
                if (this.viewSeeMore == null) {
                    this.viewSeeMore = this.m.getSeeMoreView();
                }
                addView(this.viewSeeMore);
                this.seeMore = true;
                return;
            }
            return;
        }
        removeAllViews();
    }

    public void a(boolean z) {
        int i;
        com.xunmeng.pinduoduo.app_search_common.history.internal.a aVar = this.m;
        if (aVar != null) {
            aVar.p(z);
        }
        if (z) {
            i = this.p;
        } else {
            i = this.mExpandMaxLines;
        }
        super.setMaxLines(i);
        requestLayout();
    }

    public void b() {
        HandlerBuilder.getMainHandler(ThreadBiz.Search).removeCallbacks(this.u);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.ui.widget.tags.SeeMoreTagLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = this.seeMoreIndex; i5 < getChildCountExceptSeeMore(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt != null) {
                childAt.layout(0, 0, 0, 0);
            }
        }
        if (this.viewSeeMore != null) {
            this.viewSeeMore.layout(0, 0, 0, 0);
        }
        super.onLayout(z, i, i2, i3, i4);
        View view = this.l;
        if (view != null) {
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = this.l.getMeasuredHeight();
            Object tag = this.l.getTag();
            if (tag instanceof View) {
                View view2 = (View) tag;
                if (view2.getVisibility() == 0 && view2.getHeight() != 0 && view2.getWidth() != 0) {
                    this.l.layout(0, 0, measuredWidth, measuredHeight);
                } else {
                    this.l.layout(0, 0, 0, 0);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0249  */
    @Override // com.xunmeng.pinduoduo.ui.widget.tags.SeeMoreTagLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r32, int r33) {
        /*
            Method dump skipped, instructions count: 713
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_search_common.widgets.SearchSeeMoreTagLayout.onMeasure(int, int):void");
    }

    public void setAdapter(com.xunmeng.pinduoduo.app_search_common.history.internal.a aVar) {
        this.m = aVar;
        super.setAdapter((SeeMoreAdapter) aVar);
    }

    public void setEnableItemDeletion(boolean z) {
        this.n = z;
        requestLayout();
    }

    public void setEnableShowSeeMore(boolean z) {
        this.o = z;
        if (z) {
            setMaxLines(getResources().getInteger(R.integer.pdd_res_0x7f0a0002));
            this.mExpandMaxLines = getResources().getInteger(R.integer.pdd_res_0x7f0a0001);
            com.xunmeng.pinduoduo.app_search_common.history.internal.a aVar = this.m;
            if (aVar != null) {
                aVar.p(true);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.tags.SeeMoreTagLayout
    public void setMaxLines(int i) {
        this.p = i;
        super.setMaxLines(i);
    }

    public SearchSeeMoreTagLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.n = true;
        this.o = false;
        this.u = new Runnable() { // from class: com.xunmeng.pinduoduo.app_search_common.widgets.SearchSeeMoreTagLayout.1
            @Override // java.lang.Runnable
            public void run() {
                if (SearchSeeMoreTagLayout.this.t == null) {
                    return;
                }
                EventTrackSafetyUtils.with(SearchSeeMoreTagLayout.this.t, EventTrackSafetyUtils.FragmentType.CURRENT).append(com.xunmeng.pinduoduo.app_search_common.f.c.a(SearchSeeMoreTagLayout.this.t)).pageElSn(8541973).impr().track();
            }
        };
        init(context, attributeSet, 0);
    }

    public SearchSeeMoreTagLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.n = true;
        this.o = false;
        this.u = new Runnable() { // from class: com.xunmeng.pinduoduo.app_search_common.widgets.SearchSeeMoreTagLayout.1
            @Override // java.lang.Runnable
            public void run() {
                if (SearchSeeMoreTagLayout.this.t == null) {
                    return;
                }
                EventTrackSafetyUtils.with(SearchSeeMoreTagLayout.this.t, EventTrackSafetyUtils.FragmentType.CURRENT).append(com.xunmeng.pinduoduo.app_search_common.f.c.a(SearchSeeMoreTagLayout.this.t)).pageElSn(8541973).impr().track();
            }
        };
        init(context, attributeSet, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(View view) {
        Object tag = view.getTag();
        if (tag instanceof Integer) {
            View view2 = this.l;
            if (view2 != null) {
                l.T(view2, 8);
            }
            if (this.mListener != null) {
                this.mListener.onItemClick(p.b((Integer) tag));
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.tags.SeeMoreTagLayout
    protected int getChildCountExceptSeeMore() {
        int childCount = getChildCount();
        if (this.o) {
            childCount--;
        }
        if (this.n) {
            childCount--;
        }
        if (childCount < 0) {
            return 0;
        }
        return childCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.ui.widget.tags.SeeMoreTagLayout
    public void init(Context context, AttributeSet attributeSet, int i) {
        super.init(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.cI);
        try {
            this.n = obtainStyledAttributes.getBoolean(1, true);
            boolean z = obtainStyledAttributes.getBoolean(2, false);
            this.o = z;
            if (z) {
                this.mExpandMaxLines = obtainStyledAttributes.getInt(0, Integer.MAX_VALUE);
                this.p = getMaxLine();
            } else {
                int integer = getResources().getInteger(R.integer.pdd_res_0x7f0a0001);
                this.mExpandMaxLines = integer;
                setMaxLines(integer);
            }
            obtainStyledAttributes.recycle();
            this.q = new a();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public void setFragment(BaseFragment baseFragment) {
        this.t = baseFragment;
    }

    public void setOnTagItemLongClickCallback(View.OnLongClickListener onLongClickListener) {
        this.r = onLongClickListener;
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
