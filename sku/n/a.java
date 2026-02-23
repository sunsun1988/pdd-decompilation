package com.xunmeng.pinduoduo.sku.n;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.TextView;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20962a;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.sku.n.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0859a {
        void a();
    }

    public static void b(View view, int i, int i2, int i3, final InterfaceC0859a interfaceC0859a) {
        if (com.android.efix.d.c(new Object[]{view, new Integer(i), new Integer(i2), new Integer(i3), interfaceC0859a}, null, f20962a, true, 12183).f1422a || view == null) {
            return;
        }
        view.clearAnimation();
        AlphaAnimation alphaAnimation = new AlphaAnimation(i, i2);
        alphaAnimation.setFillBefore(false);
        alphaAnimation.setDuration(i3);
        alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.xunmeng.pinduoduo.sku.n.a.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20963a;

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                InterfaceC0859a interfaceC0859a2;
                if (!com.android.efix.d.c(new Object[]{animation}, this, f20963a, false, 12182).f1422a && (interfaceC0859a2 = InterfaceC0859a.this) != null) {
                    interfaceC0859a2.a();
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        });
        view.startAnimation(alphaAnimation);
    }

    public static void c(TextView textView, int i, int i2, int i3, final InterfaceC0859a interfaceC0859a) {
        if (com.android.efix.d.c(new Object[]{textView, new Integer(i), new Integer(i2), new Integer(i3), interfaceC0859a}, null, f20962a, true, 12185).f1422a || textView == null) {
            return;
        }
        textView.clearAnimation();
        ObjectAnimator ofInt = ObjectAnimator.ofInt(textView, "textColor", i, i2);
        ofInt.setDuration(i3);
        ofInt.setEvaluator(new ArgbEvaluator());
        ofInt.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.sku.n.a.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20964a;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                InterfaceC0859a interfaceC0859a2;
                if (!com.android.efix.d.c(new Object[]{animator}, this, f20964a, false, 12181).f1422a && (interfaceC0859a2 = InterfaceC0859a.this) != null) {
                    interfaceC0859a2.a();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                InterfaceC0859a interfaceC0859a2;
                if (!com.android.efix.d.c(new Object[]{animator}, this, f20964a, false, 12184).f1422a && (interfaceC0859a2 = InterfaceC0859a.this) != null) {
                    interfaceC0859a2.a();
                }
            }
        });
        ofInt.start();
    }
}
