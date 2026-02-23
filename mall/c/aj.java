package com.xunmeng.pinduoduo.mall.c;

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class aj {
    public static void a(final View view, final Runnable runnable) {
        if (view != null && runnable != null) {
            if (view.getMeasuredWidth() > 0) {
                runnable.run();
            } else {
                view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.xunmeng.pinduoduo.mall.c.aj.1
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public void onGlobalLayout() {
                        if (view.getMeasuredWidth() > 0) {
                            view.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                            runnable.run();
                        }
                    }
                });
            }
        }
    }
}
