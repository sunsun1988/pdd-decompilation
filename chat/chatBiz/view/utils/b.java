package com.xunmeng.pinduoduo.chat.chatBiz.view.utils;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    public static void b(View view) {
        if (view != null && view.getVisibility() == 0) {
            Animation animation = view.getAnimation();
            if (animation != null) {
                animation.cancel();
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        }
    }

    public static void a(View view, int i) {
        Context context;
        Animation animation = view.getAnimation();
        if (animation == null && (context = view.getContext()) != null) {
            animation = AnimationUtils.loadAnimation(context, i);
        }
        if (animation != null) {
            if (!animation.hasStarted() || animation.hasEnded()) {
                view.startAnimation(animation);
            }
        }
    }
}
