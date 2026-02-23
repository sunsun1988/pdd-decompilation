package com.xunmeng.pinduoduo.chat.chatBiz.view.utils;

import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.view.View;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.base.widget.a;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class v {
    public static void b(TextView textView, int i, int i2) {
        textView.setTextColor(new ColorStateList(new int[][]{new int[]{16842919}, new int[0]}, new int[]{i2, i}));
    }

    public static void c(View view, int i, int i2, float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setBackground(new a.C0515a().h(i, i2).j(f).l().f9055a);
            return;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        if (i2 != 0) {
            stateListDrawable.addState(new int[]{16842919}, new a.b().f(i2).h(f).i().f9055a);
        }
        stateListDrawable.addState(new int[0], new a.b().f(i).h(f).i().f9055a);
        view.setBackgroundDrawable(stateListDrawable);
    }

    public static void d(View view, int i, int i2, float f, int i3, int i4, int i5) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setBackground(new a.C0515a().h(i, i2).j(f).i(i3, i4, i5).l().f9055a);
            return;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        if (i2 != 0) {
            stateListDrawable.addState(new int[]{16842919}, new a.b().f(i2).h(f).g(i3, i5).i().f9055a);
        }
        stateListDrawable.addState(new int[0], new a.b().f(i).h(f).g(i3, i4).i().f9055a);
        view.setBackgroundDrawable(stateListDrawable);
    }

    public static void e(View view, int i, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(i2);
        if (Build.VERSION.SDK_INT >= 16) {
            view.setBackground(gradientDrawable);
        } else {
            view.setBackgroundDrawable(gradientDrawable);
        }
    }

    public static void a(TextView textView, int i) {
        int colorForState = textView.getTextColors().getColorForState(new int[0], 0);
        if (colorForState == 0) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072W4", "0");
        } else {
            textView.setTextColor(new ColorStateList(new int[][]{new int[]{16842919}, new int[0]}, new int[]{i, colorForState}));
        }
    }
}
