package com.xunmeng.pinduoduo.classification.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import com.xunmeng.pinduoduo.app_base_ui.widget.LoadingHeader;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ProductListViewFix extends ProductListView {
    private ProductListView.OnRefreshListener f;

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView
    protected void animateToStatus(final int i) {
        LoadingHeader loadingHeader;
        if (this.adapter == null || (loadingHeader = this.adapter.getLoadingHeader()) == null) {
            return;
        }
        int i2 = 0;
        if (i != 1) {
            if (i == 4) {
                i2 = 1;
            }
        } else {
            i2 = this.loadingHeight;
        }
        int i3 = loadingHeader.getLayoutParams().height;
        com.xunmeng.pinduoduo.app_base_ui.a.a aVar = new com.xunmeng.pinduoduo.app_base_ui.a.a(loadingHeader);
        aVar.a(i3, i2);
        double abs = Math.abs(i3 - i2);
        Double.isNaN(abs);
        int i4 = (int) ((abs * 1.0d) / 3.0d);
        if (i4 < 300) {
            i4 = 300;
        }
        long j = i4;
        aVar.setDuration(j);
        aVar.setInterpolator(new DecelerateInterpolator());
        startAnimation(aVar);
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).postDelayed("ProductListViewFix#animateToStatus", new Runnable() { // from class: com.xunmeng.pinduoduo.classification.widgets.ProductListViewFix.1
            @Override // java.lang.Runnable
            public void run() {
                if (i == 4 && ProductListViewFix.this.f != null) {
                    ProductListViewFix.this.f.onPullRefreshComplete();
                }
                ProductListViewFix.this.setStatus(i);
            }
        }, j);
        aVar.setAnimationListener(new Animation.AnimationListener() { // from class: com.xunmeng.pinduoduo.classification.widgets.ProductListViewFix.2
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                if (i == 4 && ProductListViewFix.this.adapter.getLoadingHeader() != null) {
                    ProductListViewFix.this.adapter.getLoadingHeader().c();
                    ProductListViewFix.this.adapter.getLoadingHeader().setVisibility(8);
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView
    public void setOnRefreshListener(ProductListView.OnRefreshListener onRefreshListener) {
        super.setOnRefreshListener(onRefreshListener);
        this.f = onRefreshListener;
    }

    public ProductListViewFix(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ProductListViewFix(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
