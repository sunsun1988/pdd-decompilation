package com.xunmeng.pinduoduo.review.utils;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.util.ak;
import com.xunmeng.pinduoduo.util.x;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public static final int f19890a = ScreenUtil.dip2px(31.0f);
    public static final int b = ScreenUtil.dip2px(17.0f);

    public static void c(TextView textView, int i, int i2) {
        textView.setTextColor(new ColorStateList(new int[][]{new int[]{16842919}, new int[0]}, new int[]{i2, i}));
    }

    public static Drawable d(Context context, int i, int i2) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        if (context == null) {
            return stateListDrawable;
        }
        stateListDrawable.addState(new int[]{-16842919}, android.support.v7.a.a.a.b(context, i));
        stateListDrawable.addState(new int[]{16842919}, android.support.v7.a.a.a.b(context, i2));
        return stateListDrawable;
    }

    public static int e(TextView textView, CharSequence charSequence, int i) {
        StaticLayout staticLayout;
        if (Build.VERSION.SDK_INT >= 16) {
            staticLayout = new StaticLayout(charSequence, textView.getPaint(), (i - textView.getPaddingLeft()) - textView.getPaddingRight(), Layout.Alignment.ALIGN_NORMAL, textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), false);
        } else {
            staticLayout = new StaticLayout(charSequence, textView.getPaint(), (i - textView.getPaddingLeft()) - textView.getPaddingRight(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        return staticLayout.getLineCount();
    }

    public static void g(TextView textView, int i, String str) {
        if (textView != null && i > 0) {
            if (ak.b(textView, str) >= i) {
                while (((int) ak.b(textView, str)) >= i && com.xunmeng.pinduoduo.aop_defensor.l.m(str) > 0) {
                    str = com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 1);
                }
                StringBuilder sb = new StringBuilder(str);
                textView.getLayoutParams().width = -2;
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, sb);
                return;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
        }
    }

    public static SpannableStringBuilder h(List<com.xunmeng.pinduoduo.api_review.entity.b> list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (list.isEmpty()) {
            return spannableStringBuilder;
        }
        int i = 0;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.api_review.entity.b bVar = (com.xunmeng.pinduoduo.api_review.entity.b) V.next();
            if (bVar != null) {
                String str = bVar.f6464a;
                if (!TextUtils.isEmpty(str)) {
                    String l = com.xunmeng.pinduoduo.aop_defensor.l.l(str);
                    if (!TextUtils.isEmpty(l)) {
                        spannableStringBuilder.append((CharSequence) l);
                        int m = com.xunmeng.pinduoduo.aop_defensor.l.m(l) + i;
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.util.r.b(bVar.b, -10987173)), i, m, 33);
                        i = m;
                    }
                }
            }
        }
        return spannableStringBuilder;
    }

    public static void f(ImageView imageView, Context context, String str, int i, int i2) {
        if (!x.a(context)) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 8);
        } else if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 0);
            imageView.getLayoutParams().width = i;
            imageView.getLayoutParams().height = i2;
            GlideUtils.with(context).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).load(str).override(i, i2).build().into(imageView);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 8);
        }
    }
}
