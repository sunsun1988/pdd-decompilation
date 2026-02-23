package com.xunmeng.pinduoduo.timeline.view;

import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ProfilePullRecyclerView extends ProductListView {

    /* renamed from: a  reason: collision with root package name */
    protected int f24964a;
    float b;
    float c;
    float d;
    public int e;
    boolean f;
    private com.xunmeng.pinduoduo.timeline.new_moments.profile.i g;
    private boolean h;
    private a i;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView
    protected void animateToStatus(final int i) {
        double d;
        com.xunmeng.pinduoduo.timeline.new_moments.profile.i iVar = this.g;
        if (iVar != null && iVar.aG() != null) {
            final View aG = this.g.aG();
            int i2 = aG.getLayoutParams().height;
            com.xunmeng.pinduoduo.app_base_ui.a.a aVar = new com.xunmeng.pinduoduo.app_base_ui.a.a(aG);
            aVar.a(i2, this.e);
            Double.isNaN(Math.abs(i2 - this.e));
            aVar.setDuration(Math.max((int) (d / 3.0d), 300));
            aVar.setInterpolator(new DecelerateInterpolator());
            startAnimation(aVar);
            aVar.setAnimationListener(new Animation.AnimationListener() { // from class: com.xunmeng.pinduoduo.timeline.view.ProfilePullRecyclerView.1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    ProfilePullRecyclerView.this.setStatus(i);
                    aG.getLayoutParams().height = -2;
                    View view = aG;
                    view.setLayoutParams(view.getLayoutParams());
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView, android.support.v7.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f) {
            return super.onTouchEvent(motionEvent);
        }
        boolean z = false;
        if (!k()) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 1 || actionMasked == 3) {
                this.b = -1.0f;
                this.c = -1.0f;
                this.d = -1.0f;
                this.h = false;
            }
            return super.onTouchEvent(motionEvent);
        }
        int actionMasked2 = motionEvent.getActionMasked();
        if (actionMasked2 != 1) {
            if (actionMasked2 != 2) {
                if (actionMasked2 != 3) {
                    if (actionMasked2 == 5 || actionMasked2 == 6) {
                        this.d = -1.0f;
                    }
                }
            } else {
                int actionIndex = motionEvent.getActionIndex();
                if (this.d == -1.0f) {
                    this.d = motionEvent.getY(actionIndex);
                }
                if (this.b == -1.0f) {
                    this.b = motionEvent.getX(actionIndex);
                    this.c = motionEvent.getY(actionIndex);
                }
                float x = motionEvent.getX(actionIndex);
                float y = motionEvent.getY(actionIndex);
                if (!this.h && this.f24964a == 4 && y - this.c > this.touchSlop) {
                    double d = y - this.c;
                    double d2 = x - this.b;
                    Double.isNaN(d2);
                    if (d > d2 * 2.5d) {
                        this.h = true;
                        setStatus(2);
                    }
                }
                if (this.h && this.f24964a == 2) {
                    refreshLoadingViewHeight(y - this.d);
                    z = true;
                }
                this.d = motionEvent.getY(actionIndex);
                if (z) {
                    return true;
                }
            }
            return super.onTouchEvent(motionEvent);
        }
        if (this.f24964a != 4) {
            animateToStatus(4);
        }
        this.b = -1.0f;
        this.c = -1.0f;
        this.d = -1.0f;
        this.h = false;
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView
    protected void refreshLoadingViewHeight(float f) {
        double d;
        com.xunmeng.pinduoduo.timeline.new_moments.profile.i iVar = this.g;
        if (iVar != null && iVar.aG() != null) {
            View aG = this.g.aG();
            ViewGroup.LayoutParams layoutParams = aG.getLayoutParams();
            int i = layoutParams.height;
            if (i < 0) {
                i = aG.getMeasuredHeight();
                this.e = i;
            }
            Double.isNaN(f);
            layoutParams.height = Math.max(i + ((int) ((d / 1.5d) + 0.5d)), this.e);
            a aVar = this.i;
            if (aVar != null) {
                aVar.a();
            }
            aG.setLayoutParams(layoutParams);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView, android.support.v7.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        if (adapter instanceof com.xunmeng.pinduoduo.timeline.new_moments.profile.i) {
            this.g = (com.xunmeng.pinduoduo.timeline.new_moments.profile.i) adapter;
        }
        super.setAdapter(adapter);
    }

    public ProfilePullRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24964a = 4;
        this.b = -1.0f;
        this.c = -1.0f;
        this.d = -1.0f;
        this.f = true;
        j();
    }

    public ProfilePullRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f24964a = 4;
        this.b = -1.0f;
        this.c = -1.0f;
        this.d = -1.0f;
        this.f = true;
        j();
    }

    private void j() {
        this.touchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    private boolean k() {
        int[] t;
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager == null || this.adapter == null) {
            return false;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            View findViewByPosition = layoutManager.findViewByPosition(0);
            if (findViewByPosition == null || findViewByPosition.getTop() != 0) {
                return false;
            }
            return true;
        }
        int i = -1;
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            int i2 = Integer.MAX_VALUE;
            for (int i3 : ((StaggeredGridLayoutManager) layoutManager).t(null)) {
                if (i3 != -1 && i3 < i2) {
                    i2 = i3;
                }
            }
            i = i2;
        }
        if (i != 0) {
            return false;
        }
        return true;
    }

    public void setDragListener(a aVar) {
        this.i = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView
    public void setStatus(int i) {
        this.f24964a = i;
    }

    public a getDragListener() {
        return this.i;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView
    public int getStatus() {
        return this.f24964a;
    }
}
