package com.xunmeng.pinduoduo.mall.holder.new_star_head;

import android.view.View;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.mall.c.s;
import com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo;
import com.xunmeng.pinduoduo.mall.entity.MallDecorationResponse;
import com.xunmeng.pinduoduo.mall.holder.dh;
import com.xunmeng.pinduoduo.mall.view.MallNewStarHeadView;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends dh {

    /* renamed from: a  reason: collision with root package name */
    public MallNewStarHeadView f17741a;
    public com.xunmeng.pinduoduo.mall.a.f b;
    public boolean c;
    public int e;
    private final com.xunmeng.pinduoduo.mall.a.f m;
    private com.xunmeng.pinduoduo.mall.k.b n;
    private com.xunmeng.pinduoduo.mall.k.a o;
    private MallCombinationInfo p;

    @Override // com.xunmeng.pinduoduo.mall.holder.bb
    public void d(boolean z) {
        MallNewStarHeadView mallNewStarHeadView = this.f17741a;
        if (mallNewStarHeadView != null) {
            mallNewStarHeadView.g(z);
        }
    }

    public void f(boolean z) {
        MallNewStarHeadView mallNewStarHeadView = this.f17741a;
        if (mallNewStarHeadView != null) {
            mallNewStarHeadView.c(z);
        }
    }

    public void g(int i) {
        if (this.c) {
            return;
        }
        MallNewStarHeadView mallNewStarHeadView = this.f17741a;
        if (mallNewStarHeadView != null && mallNewStarHeadView.b()) {
            if (i > ScreenUtil.dip2px(20.0f)) {
                if (i - this.e > ScreenUtil.dip2px(40.0f)) {
                    this.f17741a.c(false);
                    this.c = true;
                } else {
                    this.f17741a.d(true, true);
                    this.c = true;
                }
            } else if (!this.c && i < ScreenUtil.dip2px(20.0f)) {
                this.f17741a.h(i);
            }
        }
        this.e = i;
    }

    public void h(com.xunmeng.pinduoduo.mall.k.b bVar, com.xunmeng.pinduoduo.mall.k.a aVar, MallCombinationInfo mallCombinationInfo) {
        this.n = bVar;
        this.o = aVar;
        this.p = mallCombinationInfo;
        MallNewStarHeadView mallNewStarHeadView = this.f17741a;
        if (mallNewStarHeadView != null) {
            mallNewStarHeadView.e(bVar, aVar, mallCombinationInfo);
        }
    }

    public void i(boolean z) {
        this.n.d(z);
        MallNewStarHeadView mallNewStarHeadView = this.f17741a;
        if (mallNewStarHeadView != null) {
            mallNewStarHeadView.e(this.n, this.o, this.p);
        }
    }

    public void j(String str, MallDecorationResponse.FavoriteInfo favoriteInfo) {
        MallNewStarHeadView mallNewStarHeadView = this.f17741a;
        if (mallNewStarHeadView != null) {
            mallNewStarHeadView.f(str, favoriteInfo);
        }
    }

    public void k(boolean z) {
        MallNewStarHeadView mallNewStarHeadView = this.f17741a;
        if (mallNewStarHeadView != null) {
            mallNewStarHeadView.setCustomContainerStyle(z);
        }
    }

    public void l() {
        MallNewStarHeadView mallNewStarHeadView = this.f17741a;
        if (mallNewStarHeadView != null) {
            mallNewStarHeadView.i();
        }
    }

    public b(final View view, com.xunmeng.pinduoduo.mall.a.f fVar, com.xunmeng.pinduoduo.mall.a.f fVar2, final CustomNestedScrollContainer customNestedScrollContainer) {
        super(view);
        this.c = false;
        this.e = -10;
        MallNewStarHeadView mallNewStarHeadView = (MallNewStarHeadView) view;
        this.f17741a = mallNewStarHeadView;
        this.m = fVar2;
        mallNewStarHeadView.setMallCombinationListener(fVar2);
        this.b = fVar;
        view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.xunmeng.pinduoduo.mall.holder.new_star_head.b.1
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                view2.getLocationOnScreen(new int[2]);
                if (view2.getMeasuredHeight() > 0) {
                    b.this.b.o(view2.getMeasuredHeight());
                }
                if (!s.aC()) {
                    view.removeOnLayoutChangeListener(this);
                }
            }
        });
        if (customNestedScrollContainer != null) {
            customNestedScrollContainer.setEndDragCallback(new Runnable() { // from class: com.xunmeng.pinduoduo.mall.holder.new_star_head.b.2
                @Override // java.lang.Runnable
                public void run() {
                    if (!b.this.c && b.this.f17741a != null && b.this.f17741a.b() && b.this.e < ScreenUtil.dip2px(20.0f) && b.this.e > 0) {
                        customNestedScrollContainer.a(-1000);
                    }
                }
            });
        }
    }
}
