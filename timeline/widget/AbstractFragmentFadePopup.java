package com.xunmeng.pinduoduo.timeline.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.foundation.b.f;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.meepo.core.model.AnimationItem;
import java.util.ArrayList;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class AbstractFragmentFadePopup extends PDDFragment {
    private boolean e;
    private boolean f;

    protected abstract View a();

    protected abstract View b();

    protected abstract View d();

    protected final void m() {
        l.T(this.rootView, 0);
        ArrayList arrayList = new ArrayList();
        AnimatorSet animatorSet = new AnimatorSet();
        if (d() != null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(d(), AnimationItem.TYPE_ALPHA, 0.0f, 1.0f);
            ofFloat.setDuration(300L);
            arrayList.add(ofFloat);
        }
        if (b() != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(b(), "translationY", ScreenUtil.getDisplayHeight(), 0.0f);
            ofFloat2.setDuration(300L);
            ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
            arrayList.add(ofFloat2);
        }
        if (!arrayList.isEmpty()) {
            animatorSet.playTogether(arrayList);
            Animator.AnimatorListener c = c();
            if (c != null) {
                animatorSet.addListener(c);
            }
            animatorSet.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean n() {
        if (this.e) {
            return false;
        }
        m();
        this.e = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void p() {
        if (this.f) {
            o();
            return;
        }
        this.f = true;
        if (d() != null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(d(), AnimationItem.TYPE_ALPHA, 1.0f, 0.0f);
            ofFloat.setDuration(220L);
            ofFloat.start();
        }
        if (a() != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(a(), "translationY", 0.0f, ScreenUtil.getDisplayHeight());
            ofFloat2.setDuration(220L);
            ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
            ofFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.timeline.widget.AbstractFragmentFadePopup.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    AbstractFragmentFadePopup.this.o();
                }
            });
            ofFloat2.start();
            return;
        }
        o();
    }

    public final void o() {
        f.c(getActivity()).f(a.b);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        l.T(view, 4);
    }

    protected Animator.AnimatorListener c() {
        return null;
    }
}
