package com.xunmeng.pinduoduo.timeline.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.xunmeng.pinduoduo.arch.foundation.b.f;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.meepo.core.model.AnimationItem;
import com.xunmeng.pinduoduo.popup.highlayer.PDDHighLayerFragment;
import com.xunmeng.pinduoduo.popup.highlayer.model.CompleteModel;
import java.util.ArrayList;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class AbstractHighLayerFadePopup extends PDDHighLayerFragment {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.widget.AbstractHighLayerFadePopup$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f25050a;

        AnonymousClass1(int i) {
            this.f25050a = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            final CompleteModel completeModel = new CompleteModel();
            completeModel.type = this.f25050a;
            f.c(AbstractHighLayerFadePopup.this.d).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(completeModel) { // from class: com.xunmeng.pinduoduo.timeline.widget.d
                private final CompleteModel b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    ((com.xunmeng.pinduoduo.popup.highlayer.b) obj).g(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = completeModel;
                }
            });
        }
    }

    protected abstract View f();

    protected abstract View g();

    public final void r() {
        t(0);
    }

    protected final void o() {
        ArrayList arrayList = new ArrayList();
        AnimatorSet animatorSet = new AnimatorSet();
        if (g() != null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(g(), AnimationItem.TYPE_ALPHA, 0.0f, 1.0f);
            ofFloat.setDuration(300L);
            arrayList.add(ofFloat);
        }
        if (f() != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(f(), "translationY", ScreenUtil.getDisplayHeight(), 0.0f);
            ofFloat2.setDuration(300L);
            ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
            arrayList.add(ofFloat2);
        }
        if (!arrayList.isEmpty()) {
            animatorSet.playTogether(arrayList);
            Animator.AnimatorListener p = p();
            if (p != null) {
                animatorSet.addListener(p);
            }
            animatorSet.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean q() {
        if (this.d.a()) {
            o();
            return true;
        }
        return false;
    }

    public final void s() {
        final CompleteModel completeModel = new CompleteModel();
        f.c(this.d).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(completeModel) { // from class: com.xunmeng.pinduoduo.timeline.widget.b
            private final CompleteModel b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                ((com.xunmeng.pinduoduo.popup.highlayer.b) obj).g(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = completeModel;
            }
        });
    }

    protected final void t(int i) {
        if (g() != null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(g(), AnimationItem.TYPE_ALPHA, 1.0f, 0.0f);
            ofFloat.setDuration(220L);
            ofFloat.start();
        }
        if (f() != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(f(), "translationY", 0.0f, ScreenUtil.getDisplayHeight());
            ofFloat2.setDuration(220L);
            ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
            ofFloat2.addListener(new AnonymousClass1(i));
            ofFloat2.start();
            return;
        }
        final CompleteModel completeModel = new CompleteModel();
        completeModel.type = i;
        f.c(this.d).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(completeModel) { // from class: com.xunmeng.pinduoduo.timeline.widget.c
            private final CompleteModel b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                ((com.xunmeng.pinduoduo.popup.highlayer.b) obj).g(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = completeModel;
            }
        });
    }

    protected Animator.AnimatorListener p() {
        return null;
    }
}
