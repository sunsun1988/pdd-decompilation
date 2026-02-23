package com.xunmeng.pinduoduo.personal_center.util;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class r {
    public static int d(View view) {
        int i = 0;
        if (view == null) {
            return 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int paddingLeft = view.getPaddingLeft() + view.getPaddingRight();
        if (marginLayoutParams != null) {
            i = marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
        }
        return paddingLeft + i;
    }

    public static void a(View view, boolean z) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        if (z) {
            layoutParams.height = -2;
            layoutParams.width = -1;
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
            layoutParams.height = 0;
            layoutParams.width = 0;
        }
        view.setLayoutParams(layoutParams);
    }

    public static void b(View view, TextView textView, com.xunmeng.pinduoduo.personal_center.entity.l lVar) {
        CharSequence charSequence;
        String str;
        TextView i = lVar.i();
        int visibility = i.getVisibility();
        String str2 = com.pushsdk.a.d;
        if (visibility == 0) {
            charSequence = i.getText();
        } else {
            charSequence = com.pushsdk.a.d;
        }
        CharSequence text = textView.getText();
        StringBuilder sb = new StringBuilder();
        if (text != null) {
            str = text.toString();
        } else {
            str = com.pushsdk.a.d;
        }
        sb.append(str);
        if (charSequence != null) {
            str2 = charSequence.toString();
        }
        sb.append(str2);
        view.setContentDescription(sb.toString());
    }

    public static int c(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            return layoutParams.width;
        }
        return 0;
    }
}
