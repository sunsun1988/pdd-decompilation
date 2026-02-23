package com.xunmeng.pinduoduo.util;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ar {
    public static void a(final TextView textView, final String str) {
        if (textView == null) {
            return;
        }
        if (textView.getMeasuredWidth() == 0) {
            textView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.xunmeng.pinduoduo.util.ar.1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    textView.removeOnLayoutChangeListener(this);
                    ar.b(textView.getMeasuredWidth(), textView, str, com.pushsdk.a.d);
                }
            });
        } else {
            b(textView.getMeasuredWidth(), textView, str, com.pushsdk.a.d);
        }
    }

    public static void b(int i, TextView textView, String str, String str2) {
        if (textView == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(str2)) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, com.pushsdk.a.d);
                return;
            }
            str = str2;
        }
        if (i <= 0) {
            return;
        }
        if (((int) textView.getPaint().measureText(str)) > (i - textView.getPaddingLeft()) - textView.getPaddingRight()) {
            int m = com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 1;
            if (m <= 0) {
                return;
            }
            b(i, textView, com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, m), str2);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
    }
}
