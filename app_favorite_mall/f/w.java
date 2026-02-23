package com.xunmeng.pinduoduo.app_favorite_mall.f;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.widget.ImageView;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class w {
    public static SpannableString a(Context context, long j) {
        return g(j, new TextAppearanceSpan(context, R.style.pdd_res_0x7f11023d), new TextAppearanceSpan(context, R.style.pdd_res_0x7f11023e));
    }

    public static CharSequence f(Context context, String str) {
        TextAppearanceSpan textAppearanceSpan = new TextAppearanceSpan(context, R.style.pdd_res_0x7f110243);
        TextAppearanceSpan textAppearanceSpan2 = new TextAppearanceSpan(context, R.style.pdd_res_0x7f110241);
        TextAppearanceSpan textAppearanceSpan3 = new TextAppearanceSpan(context, R.style.pdd_res_0x7f110240);
        if (p.h()) {
            return h(str, textAppearanceSpan, textAppearanceSpan2, textAppearanceSpan3, new TextAppearanceSpan(context, R.style.pdd_res_0x7f110244));
        }
        return i(str, textAppearanceSpan, textAppearanceSpan2, textAppearanceSpan3);
    }

    private static SpannableString h(String str, TextAppearanceSpan textAppearanceSpan, TextAppearanceSpan textAppearanceSpan2, TextAppearanceSpan textAppearanceSpan3, TextAppearanceSpan textAppearanceSpan4) {
        SpannableString spannableString = new SpannableString("¥ " + str);
        spannableString.setSpan(textAppearanceSpan, 0, com.xunmeng.pinduoduo.aop_defensor.l.m("¥"), 33);
        spannableString.setSpan(textAppearanceSpan4, com.xunmeng.pinduoduo.aop_defensor.l.m("¥"), com.xunmeng.pinduoduo.aop_defensor.l.m("¥") + com.xunmeng.pinduoduo.aop_defensor.l.m(" "), 33);
        int m = com.xunmeng.pinduoduo.aop_defensor.l.m("¥") + com.xunmeng.pinduoduo.aop_defensor.l.m(" ");
        int m2 = com.xunmeng.pinduoduo.aop_defensor.l.m(str) + com.xunmeng.pinduoduo.aop_defensor.l.m("¥") + com.xunmeng.pinduoduo.aop_defensor.l.m(" ");
        if (str.contains(".")) {
            int m3 = com.xunmeng.pinduoduo.aop_defensor.l.m("¥") + com.xunmeng.pinduoduo.aop_defensor.l.m(" ") + str.indexOf(".");
            spannableString.setSpan(textAppearanceSpan2, m, m3, 33);
            spannableString.setSpan(textAppearanceSpan3, m3, m2, 33);
        } else {
            spannableString.setSpan(textAppearanceSpan2, m, m2, 33);
        }
        return spannableString;
    }

    private static SpannableString i(String str, TextAppearanceSpan textAppearanceSpan, TextAppearanceSpan textAppearanceSpan2, TextAppearanceSpan textAppearanceSpan3) {
        SpannableString spannableString = new SpannableString("¥" + str);
        spannableString.setSpan(textAppearanceSpan, 0, com.xunmeng.pinduoduo.aop_defensor.l.m("¥"), 33);
        int m = com.xunmeng.pinduoduo.aop_defensor.l.m("¥");
        int m2 = com.xunmeng.pinduoduo.aop_defensor.l.m(str) + com.xunmeng.pinduoduo.aop_defensor.l.m("¥");
        if (str.contains(".")) {
            int m3 = com.xunmeng.pinduoduo.aop_defensor.l.m("¥") + str.indexOf(".");
            spannableString.setSpan(textAppearanceSpan3, m, m3, 33);
            spannableString.setSpan(textAppearanceSpan2, m3, m2, 33);
        } else {
            spannableString.setSpan(textAppearanceSpan3, m, m2, 33);
        }
        return spannableString;
    }

    public static SpannableString b(long j, TextAppearanceSpan textAppearanceSpan) {
        String regularReFormatPrice = SourceReFormat.regularReFormatPrice(j);
        SpannableString spannableString = new SpannableString(regularReFormatPrice);
        spannableString.setSpan(textAppearanceSpan, 0, com.xunmeng.pinduoduo.aop_defensor.l.m(regularReFormatPrice), 33);
        return spannableString;
    }

    public static SpannableString c(Context context, FavoriteMallInfo.Goods goods, boolean z, int i, int i2) {
        String str;
        SpannableString spannableString;
        int i3;
        String j = j(goods);
        com.xunmeng.pinduoduo.app_favorite_mall.entity.s priceSection = goods.getPriceSection();
        if (z && priceSection != null && !TextUtils.isEmpty(priceSection.a())) {
            str = " ¥";
            spannableString = new SpannableString(priceSection.a() + " ¥" + j);
            String a2 = priceSection.a();
            if (a2 != null) {
                i3 = com.xunmeng.pinduoduo.aop_defensor.l.m(a2);
                spannableString.setSpan(new TextAppearanceSpan(context, i2), 0, spannableString.length(), 33);
                spannableString.setSpan(new TextAppearanceSpan(context, i), i3, com.xunmeng.pinduoduo.aop_defensor.l.m(str) + i3, 33);
                return spannableString;
            }
        } else {
            str = "¥";
            spannableString = new SpannableString("¥" + j);
        }
        i3 = 0;
        spannableString.setSpan(new TextAppearanceSpan(context, i2), 0, spannableString.length(), 33);
        spannableString.setSpan(new TextAppearanceSpan(context, i), i3, com.xunmeng.pinduoduo.aop_defensor.l.m(str) + i3, 33);
        return spannableString;
    }

    public static void d(ImageView imageView, boolean z) {
        int i;
        int displayWidth = (ScreenUtil.getDisplayWidth(imageView.getContext()) - ScreenUtil.dip2px(108.0f)) / 2;
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) imageView.getLayoutParams();
        if (z) {
            i = displayWidth;
        } else {
            i = 0;
        }
        layoutParams.width = i;
        if (!z) {
            displayWidth = 0;
        }
        layoutParams.height = displayWidth;
        imageView.setLayoutParams(layoutParams);
    }

    public static CharSequence e(Context context, long j) {
        return f(context, SourceReFormat.regularReFormatPrice(j));
    }

    private static SpannableString g(long j, TextAppearanceSpan textAppearanceSpan, TextAppearanceSpan textAppearanceSpan2) {
        String valueOf = String.valueOf(SourceReFormat.regularReFormatPrice(j));
        SpannableString spannableString = new SpannableString("¥" + valueOf);
        spannableString.setSpan(textAppearanceSpan, 0, com.xunmeng.pinduoduo.aop_defensor.l.m("¥"), 33);
        spannableString.setSpan(textAppearanceSpan2, com.xunmeng.pinduoduo.aop_defensor.l.m("¥"), com.xunmeng.pinduoduo.aop_defensor.l.m(valueOf) + com.xunmeng.pinduoduo.aop_defensor.l.m("¥"), 33);
        return spannableString;
    }

    private static String j(FavoriteMallInfo.Goods goods) {
        com.xunmeng.pinduoduo.app_favorite_mall.entity.s priceSection = goods.getPriceSection();
        if (priceSection != null && !TextUtils.isEmpty(priceSection.c())) {
            return priceSection.c();
        }
        if (priceSection != null) {
            return String.valueOf(SourceReFormat.regularReFormatPrice(priceSection.b()));
        }
        return String.valueOf(SourceReFormat.regularReFormatPrice(goods.getPrice()));
    }
}
