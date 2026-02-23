package com.xunmeng.pinduoduo.chat.camera.b;

import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e {
    public static void a(int i, View... viewArr) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(i);
        for (View view : viewArr) {
            l.T(view, 0);
            view.startAnimation(alphaAnimation);
        }
    }

    public static void b(int i, final View... viewArr) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(i);
        alphaAnimation.setAnimationListener(new b() { // from class: com.xunmeng.pinduoduo.chat.camera.b.e.1
            @Override // com.xunmeng.pinduoduo.chat.camera.b.b, android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                for (View view : viewArr) {
                    l.T(view, 4);
                }
            }
        });
        for (View view : viewArr) {
            view.startAnimation(alphaAnimation);
        }
    }
}
