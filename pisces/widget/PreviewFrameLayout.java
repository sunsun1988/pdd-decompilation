package com.xunmeng.pinduoduo.pisces.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentTransaction;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PreviewFrameLayout extends FrameLayout {
    private ValueAnimator h;
    private ValueAnimator i;
    private Fragment j;
    private boolean k;

    private void l() {
        this.h = ObjectAnimator.ofFloat(this, "translationX", ScreenUtil.getDisplayWidth(), 0.0f).setDuration(300L);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this, "translationX", 0.0f, ScreenUtil.getDisplayWidth()).setDuration(300L);
        this.i = duration;
        duration.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.pisces.widget.PreviewFrameLayout.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                PreviewFrameLayout.this.m();
            }
        });
    }

    public void a(Fragment fragment) {
        if (this.j != null || fragment == null || !(getContext() instanceof BaseActivity)) {
            return;
        }
        removeAllViews();
        this.j = fragment;
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this) { // from class: com.xunmeng.pinduoduo.pisces.widget.a
            private final PreviewFrameLayout b;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.f();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).c("Pdd.PreviewFrameLayout");
    }

    public void b() {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.i).f(b.b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(FragmentTransaction fragmentTransaction) {
        Fragment fragment = this.j;
        if (fragment != null) {
            fragmentTransaction.remove(fragment);
            fragmentTransaction.commitAllowingStateLoss();
            this.j = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(FragmentTransaction fragmentTransaction) {
        Fragment fragment = this.j;
        fragmentTransaction.add(R.id.pdd_res_0x7f09074b, fragment, fragment.getTag());
        setVisibility(0);
        if (this.k) {
            fragmentTransaction.commitNowAllowingStateLoss();
        } else {
            fragmentTransaction.commitAllowingStateLoss();
        }
        this.h.start();
    }

    public PreviewFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.k = AbTest.instance().isFlowControl("ab_pisces_enable_commit_now_5320", true);
        l();
    }

    public PreviewFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.k = AbTest.instance().isFlowControl("ab_pisces_enable_commit_now_5320", true);
        l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        if (getContext() instanceof BaseActivity) {
            b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this) { // from class: com.xunmeng.pinduoduo.pisces.widget.c
                private final PreviewFrameLayout b;

                @Override // com.xunmeng.pinduoduo.amui.a.c
                public void a() {
                    this.b.g();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            }).c("Pdd.PreviewFrameLayout");
        }
        removeAllViews();
        setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void f() {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c((BaseActivity) getContext()).h(d.f19320a).h(e.f19321a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.pisces.widget.f
            private final PreviewFrameLayout b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.d((FragmentTransaction) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void g() {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c((BaseActivity) getContext()).h(g.f19322a).h(h.f19323a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.pisces.widget.i
            private final PreviewFrameLayout b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.c((FragmentTransaction) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    public Fragment getPreviewFragment() {
        return this.j;
    }
}
