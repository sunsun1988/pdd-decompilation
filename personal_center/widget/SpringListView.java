package com.xunmeng.pinduoduo.personal_center.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.support.v4.view.u;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.Scroller;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SpringListView extends ParentProductListView {
    private static int P = ScreenUtil.dip2px(30.0f);
    private int A;
    private float B;
    private boolean C;
    private boolean D;
    private boolean E;
    private ViewGroup.MarginLayoutParams F;
    private View G;
    private View H;
    private View I;
    private float J;
    private boolean K;
    private int L;
    private int M;
    private int N;
    private a O;
    private b Q;
    private com.xunmeng.pinduoduo.personal_center.widget.b R;
    private boolean S;
    private ObjectAnimator T;
    private boolean U;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        protected int f;
        protected int g = Integer.MAX_VALUE;
        protected int h = 500;
        protected Scroller i;
        protected double j;
        protected boolean k;
        protected boolean l;

        public void b(Context context) {
            this.i = new Scroller(context);
        }

        public void c() {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface b {
        void G(boolean z);
    }

    public SpringListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void aa(boolean z) {
        this.A = 2;
        View view = this.I;
        if (view != null) {
            l.T(view, 0);
            if (this.T == null) {
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.I, "rotation", 0.0f, 360.0f);
                this.T = ofFloat;
                ofFloat.setDuration(700L);
                this.T.setRepeatCount(-1);
                this.T.setInterpolator(new LinearInterpolator());
                this.T.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.personal_center.widget.SpringListView.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074mB", "0");
                        if (SpringListView.this.U) {
                            ValueAnimator ofFloat2 = ObjectAnimator.ofFloat(SpringListView.P, 0.0f);
                            ofFloat2.setInterpolator(new DecelerateInterpolator());
                            ofFloat2.setDuration(300L);
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.xunmeng.pinduoduo.personal_center.widget.SpringListView.1.1
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    SpringListView.this.F.height = SpringListView.this.O.f + ((int) p.d((Float) valueAnimator.getAnimatedValue()));
                                    SpringListView.this.H.setLayoutParams(SpringListView.this.F);
                                    if (SpringListView.this.O.l) {
                                        SpringListView.this.G.setTranslationY(SpringListView.this.F.height - SpringListView.this.O.f);
                                    }
                                }
                            });
                            ofFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.personal_center.widget.SpringListView.1.2
                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public void onAnimationEnd(Animator animator2) {
                                    SpringListView.this.U = false;
                                    SpringListView.this.S = true;
                                    SpringListView.this.F.height = SpringListView.this.O.f;
                                    SpringListView.this.H.setLayoutParams(SpringListView.this.F);
                                    if (SpringListView.this.O.l) {
                                        SpringListView.this.G.setTranslationY(0.0f);
                                    }
                                }
                            });
                            ofFloat2.start();
                        } else if (SpringListView.this.O.k) {
                            ValueAnimator ofFloat3 = ObjectAnimator.ofFloat(SpringListView.this.H.getHeight(), SpringListView.this.O.f);
                            ofFloat3.setInterpolator(new DecelerateInterpolator());
                            ofFloat3.setDuration(300L);
                            ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.xunmeng.pinduoduo.personal_center.widget.SpringListView.1.3
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    SpringListView.this.F.height = (int) p.d((Float) valueAnimator.getAnimatedValue());
                                    SpringListView.this.H.setLayoutParams(SpringListView.this.F);
                                    if (SpringListView.this.O.l) {
                                        SpringListView.this.G.setTranslationY(SpringListView.this.F.height - SpringListView.this.O.f);
                                    }
                                }
                            });
                            ofFloat3.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.personal_center.widget.SpringListView.1.4
                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public void onAnimationEnd(Animator animator2) {
                                    SpringListView.this.S = true;
                                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074n8", "0");
                                    SpringListView.this.F.height = SpringListView.this.O.f;
                                    SpringListView.this.H.setLayoutParams(SpringListView.this.F);
                                    if (SpringListView.this.O.l) {
                                        SpringListView.this.G.setTranslationY(0.0f);
                                    }
                                }
                            });
                            ofFloat3.start();
                        }
                    }
                });
            }
            if (!this.T.isRunning()) {
                this.T.cancel();
                this.T.start();
            }
        }
        b bVar = this.Q;
        if (bVar != null) {
            bVar.G(z);
        }
    }

    private void V() {
        if (this.O.l) {
            View view = this.G;
            double d = this.F.height - this.O.f;
            Double.isNaN(d);
            view.setTranslationY((float) (d * (1.0d - this.O.j)));
        }
    }

    private boolean W() {
        com.xunmeng.pinduoduo.personal_center.widget.a t;
        if (this.adapter == null || !(this.adapter instanceof com.xunmeng.pinduoduo.personal_center.c) || (t = ((com.xunmeng.pinduoduo.personal_center.c) this.adapter).t()) == null || !t.f()) {
            return false;
        }
        return true;
    }

    private void ab(final long j) {
        if (this.A != 2) {
            return;
        }
        Logger.logI("SpringListView", "hideLoading " + j + " ,height: " + this.F.height + " ,minHeaderHeight: " + this.O.f, "0");
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Personal, "SpringListView#hideLoading", new Runnable() { // from class: com.xunmeng.pinduoduo.personal_center.widget.SpringListView.2
            @Override // java.lang.Runnable
            public void run() {
                l.T(SpringListView.this.I, 8);
                SpringListView.this.A = 0;
                if (SpringListView.this.R != null) {
                    SpringListView.this.R.f();
                }
                if (SpringListView.this.T != null) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074n7", "0");
                    SpringListView.this.T.cancel();
                }
                if (j == 0) {
                    SpringListView.this.O.i.abortAnimation();
                    SpringListView.this.S = true;
                    u.k(SpringListView.this);
                }
            }
        }, j);
    }

    public void a(a aVar) {
        int i;
        com.xunmeng.pinduoduo.personal_center.widget.a t = ((com.xunmeng.pinduoduo.personal_center.c) this.adapter).t();
        if (t == null) {
            return;
        }
        this.I = t.e().findViewById(this.N);
        this.H = t.e().findViewById(this.L);
        View findViewById = t.e().findViewById(this.M);
        this.G = findViewById;
        findViewById.setTranslationY(0.0f);
        this.F = (ViewGroup.MarginLayoutParams) this.H.getLayoutParams();
        View view = this.H;
        view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
        this.O = aVar;
        if (aVar == null) {
            this.O = new a();
        }
        a aVar2 = this.O;
        ViewGroup.MarginLayoutParams marginLayoutParams = this.F;
        int measuredHeight = this.H.getMeasuredHeight();
        marginLayoutParams.height = measuredHeight;
        aVar2.f = measuredHeight;
        this.O.b(getContext());
        this.T = null;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.G.getLayoutParams();
        if (this.O.l) {
            i = 0;
        } else {
            i = 80;
        }
        layoutParams.gravity = i;
        this.G.setLayoutParams(layoutParams);
    }

    public boolean b() {
        if (this.A == 2) {
            return true;
        }
        return false;
    }

    public void c() {
        ab(1800L);
    }

    public void d() {
        ab(0L);
    }

    public void e() {
        a aVar;
        if (this.C && !this.E && this.Q != null && this.A == 0 && (aVar = this.O) != null && aVar.i != null) {
            this.O.i.abortAnimation();
            RecyclerView.Adapter adapter = getAdapter();
            if (adapter instanceof com.xunmeng.pinduoduo.personal_center.c) {
                ((com.xunmeng.pinduoduo.personal_center.c) adapter).V().setReqType(com.xunmeng.android_ui.smart_list.business.bottom_recommend.b.c.d);
            }
            aa(false);
            ValueAnimator ofFloat = ObjectAnimator.ofFloat(0.0f, P);
            ofFloat.setInterpolator(new DecelerateInterpolator());
            ofFloat.setDuration(300L);
            this.U = true;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.xunmeng.pinduoduo.personal_center.widget.SpringListView.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    SpringListView.this.F.height = SpringListView.this.O.f + ((int) p.d((Float) valueAnimator.getAnimatedValue()));
                    SpringListView.this.H.setLayoutParams(SpringListView.this.F);
                    if (SpringListView.this.O.l) {
                        SpringListView.this.G.setTranslationY(SpringListView.this.F.height - SpringListView.this.O.f);
                    }
                }
            });
            ofFloat.start();
        }
    }

    public void f() {
        a aVar = this.O;
        if (aVar != null) {
            aVar.c();
            this.O.i.abortAnimation();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0031, code lost:
        if (r1 != 3) goto L19;
     */
    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView, com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView, android.support.v7.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 461
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.personal_center.widget.SpringListView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public SpringListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A = 0;
        this.B = 1.5f;
        this.C = true;
        this.D = false;
        this.E = false;
        this.K = false;
        this.U = false;
        this.B = 1.5f;
        this.C = true;
        this.L = R.id.pdd_res_0x7f090f0d;
        this.N = R.id.pdd_res_0x7f090b85;
        this.M = R.id.pdd_res_0x7f091d73;
        this.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // android.view.View
    public void computeScroll() {
        com.xunmeng.pinduoduo.personal_center.widget.b bVar;
        super.computeScroll();
        a aVar = this.O;
        if (aVar == null) {
            return;
        }
        if (aVar.i.computeScrollOffset()) {
            this.K = true;
            this.F.height = this.O.i.getCurrY();
            this.H.setLayoutParams(this.F);
            if (!this.O.k || this.A != 2) {
                V();
            }
            com.xunmeng.pinduoduo.personal_center.widget.b bVar2 = this.R;
            if (bVar2 != null) {
                bVar2.e(this.O.f, this.F.height);
            }
            u.k(this);
            return;
        }
        com.xunmeng.pinduoduo.personal_center.widget.b bVar3 = this.R;
        if (bVar3 != null && this.K) {
            this.K = false;
            bVar3.f();
        }
        if (this.S && (bVar = this.R) != null) {
            bVar.h();
            this.S = false;
        }
    }

    @Override // android.support.v7.widget.RecyclerView, android.view.View
    public void draw(Canvas canvas) {
        try {
            super.draw(canvas);
        } catch (RuntimeException e) {
            Logger.e("SpringListView", e);
            throw e;
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView, android.support.v7.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            a aVar = this.O;
            if (aVar != null) {
                aVar.i.abortAnimation();
            }
            this.D = true;
            this.J = motionEvent.getY();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setOnPullZoomListener(com.xunmeng.pinduoduo.personal_center.widget.b bVar) {
        this.R = bVar;
    }

    public void setOnRefreshListener(b bVar) {
        this.Q = bVar;
    }
}
