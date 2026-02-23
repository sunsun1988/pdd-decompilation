package com.xunmeng.pinduoduo.goods.util;

import android.support.constraint.ConstraintLayout;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.goods.entity.BasePriceSection;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ay {

    /* renamed from: a  reason: collision with root package name */
    public static final int f16207a = View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE);

    public static void B(int i, TextView textView, int i2, int i3) {
        textView.setTextSize(1, i2);
        if (x(textView) <= i) {
            return;
        }
        String charSequence = textView.getText().toString();
        while (((int) com.xunmeng.pinduoduo.util.ak.b(textView, charSequence)) > i && i2 >= i3) {
            i2--;
            textView.setTextSize(1, i2);
        }
    }

    public static void C(int i, List<BasePriceSection.AfterCouponTagRich> list, TextView textView, int i2, int i3) {
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, BasePriceSection.AfterCouponTagRich.getTagContentRichAlignBottom(list, 0, i3));
        int c = c(textView);
        int i4 = i2;
        while (c > i && i4 > i3) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, BasePriceSection.AfterCouponTagRich.getTagContentRichAlignBottom(list, i2 - i4, i3));
            i4--;
            c = c(textView);
        }
    }

    public static int D(int i, TextView textView, int i2, int i3) {
        textView.setTextSize(1, i2);
        if (x(textView) <= i) {
            return i2;
        }
        String charSequence = textView.getText().toString();
        while (((int) com.xunmeng.pinduoduo.util.ak.b(textView, charSequence)) > i && i2 > i3) {
            i2--;
            textView.setTextSize(1, i2);
        }
        return i2;
    }

    public static int c(TextView textView) {
        float measureText;
        if (textView == null || textView.getVisibility() == 8) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        int i = layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin : 0;
        if (textView.getText() instanceof Spanned) {
            measureText = ae.c(textView);
        } else {
            measureText = textView.getPaint().measureText((String) textView.getText());
        }
        return ((int) measureText) + i;
    }

    public static int d(TextView textView) {
        if (textView == null || textView.getVisibility() == 8) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        return (int) ((layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin : 0) + com.xunmeng.pinduoduo.util.ak.a(textView));
    }

    public static int e(TextView textView) {
        if (textView == null || textView.getVisibility() == 8) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        return (int) ((layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin : 0) + ae.c(textView));
    }

    public static int i(View view) {
        if (view == null || view.getVisibility() == 8 || !(view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return 0 + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
    }

    public static int s(View view) {
        if (view == null) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
        }
        return 0;
    }

    public static int x(TextView textView) {
        return y(textView, false);
    }

    public static int y(TextView textView, boolean z) {
        float b;
        if (textView == null) {
            return 0;
        }
        CharSequence text = textView.getText();
        if (TextUtils.isEmpty(text)) {
            return 0;
        }
        if (z) {
            b = textView.getPaint().measureText(text.toString());
        } else {
            b = com.xunmeng.pinduoduo.util.ak.b(textView, text.toString());
        }
        return (int) b;
    }

    public static int z(TextView textView, String str) {
        return A(textView, str, false);
    }

    public static int A(TextView textView, String str, boolean z) {
        float b;
        if (textView != null && !TextUtils.isEmpty(str)) {
            if (z) {
                b = textView.getPaint().measureText(str);
            } else {
                b = com.xunmeng.pinduoduo.util.ak.b(textView, str);
            }
            return (int) b;
        }
        return 0;
    }

    public static int f(View view) {
        if (view != null && view.getVisibility() != 8) {
            return g(view) + i(view);
        }
        return 0;
    }

    public static int g(View view) {
        if (view != null && view.getVisibility() != 8) {
            int i = f16207a;
            view.measure(i, i);
            return view.getMeasuredWidth();
        }
        return 0;
    }

    public static int h(View view) {
        if (view != null && view.getVisibility() != 8) {
            int i = f16207a;
            view.measure(i, i);
            return view.getMeasuredHeight();
        }
        return 0;
    }

    public static void j(View view, CharSequence charSequence) {
        if (view == null) {
            return;
        }
        view.setContentDescription(charSequence);
    }

    public static void k(View view, int i, int i2) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(i, i2);
        } else {
            layoutParams.width = i;
            layoutParams.height = i2;
        }
        view.setLayoutParams(layoutParams);
    }

    public static void l(View view, int i) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        layoutParams.height = i;
        view.setLayoutParams(layoutParams);
    }

    public static void m(View view, int i) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        layoutParams.width = i;
        view.setLayoutParams(layoutParams);
    }

    public static void n(View view, int i) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            ((ConstraintLayout.LayoutParams) layoutParams).goneLeftMargin = i;
            view.setLayoutParams(layoutParams);
        }
    }

    public static void o(View view, int i) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = i;
        }
        view.setLayoutParams(layoutParams);
    }

    public static void p(View view, int i) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = i;
        }
        view.setLayoutParams(layoutParams);
    }

    public static void q(View view, int i) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = i;
        }
        view.setLayoutParams(layoutParams);
    }

    public static void r(View view, int i) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i;
        }
        view.setLayoutParams(layoutParams);
    }

    public static void t(TextView textView, CharSequence charSequence) {
        if (textView == null) {
            return;
        }
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, charSequence);
    }

    public static void u(TextView textView, String str, int i) {
        if (textView == null) {
            return;
        }
        textView.setTextColor(com.xunmeng.pinduoduo.util.r.b(v(str), i));
    }

    public static String v(String str) {
        if (str != null && !str.startsWith("#")) {
            return "#" + str;
        }
        return str;
    }

    public static void w(View view, String str, int i) {
        if (view == null) {
            return;
        }
        if (str != null && !str.startsWith("#")) {
            str = "#" + str;
        }
        view.setBackgroundColor(com.xunmeng.pinduoduo.util.r.b(str, i));
    }

    public static int b(FrameLayout frameLayout) {
        if (!com.xunmeng.pinduoduo.goods.utils.b.l(frameLayout)) {
            return 0;
        }
        return ((s(frameLayout) + com.xunmeng.android_ui.a.a.o) + com.xunmeng.android_ui.a.a.b) - frameLayout.getPaddingRight();
    }
}
