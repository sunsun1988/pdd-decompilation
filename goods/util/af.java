package com.xunmeng.pinduoduo.goods.util;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.TextAppearanceSpan;
import android.util.SparseArray;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotDateUtil;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class af {
    public static CharSequence b(long j, long j2) {
        long j3 = j - j2;
        if (j3 > 86400000) {
            long j4 = j3 / 86400000;
            long j5 = (j3 % 86400000) / 3600000;
            if (j5 > 0) {
                return ImString.format(R.string.goods_detail_earnest_left_days_and_hour, String.valueOf(j4), String.valueOf(j5));
            }
            return ImString.format(R.string.goods_detail_earnest_left_days, String.valueOf(j4));
        }
        return com.pushsdk.a.d;
    }

    public static String a(long j, long j2, boolean z, boolean z2) {
        boolean z3;
        long j3 = j - j2;
        if (j3 <= 0) {
            return com.pushsdk.a.d;
        }
        if (j3 <= 86400000) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z2 && !z3) {
            int i = (int) (j3 / 86400000);
            return ImString.format(R.string.goods_detail_text_day_time, Integer.valueOf(i), Integer.valueOf((int) (((j3 - ((BotDateUtil.DAY * i) * 1000)) / 3600) / 1000)));
        }
        int[] differenceInt = DateUtil.getDifferenceInt(j2, j);
        long j4 = (j3 % 1000) / 100;
        if (z) {
            return ImString.format(R.string.goods_detail_text_clock_time_with_msd, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.b(differenceInt, 0)), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.b(differenceInt, 1)), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.b(differenceInt, 2)), Long.valueOf(j4));
        }
        return ImString.format(R.string.goods_detail_text_clock_time, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.b(differenceInt, 0)), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.b(differenceInt, 1)), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.b(differenceInt, 2)));
    }

    public static SpannableString c(String str, int i, Context context) {
        SparseArray sparseArray = new SparseArray();
        SpannableString spannableString = new SpannableString(str);
        if (i == -1) {
            i = 0;
        }
        int i2 = i + 10;
        if (spannableString.length() >= i2) {
            int i3 = i + 2;
            spannableString.setSpan(d(i, sparseArray, context), i, i3, 33);
            int i4 = i + 3;
            spannableString.setSpan(e(i, sparseArray, context), i3, i4, 33);
            int i5 = i + 5;
            spannableString.setSpan(d(i, sparseArray, context), i4, i5, 33);
            int i6 = i + 6;
            spannableString.setSpan(e(i, sparseArray, context), i5, i6, 33);
            int i7 = i + 8;
            spannableString.setSpan(d(i, sparseArray, context), i6, i7, 33);
            int i8 = i + 9;
            spannableString.setSpan(e(i, sparseArray, context), i7, i8, 33);
            spannableString.setSpan(d(i, sparseArray, context), i8, i2, 33);
        }
        return spannableString;
    }

    private static TextAppearanceSpan d(int i, SparseArray<TextAppearanceSpan> sparseArray, Context context) {
        TextAppearanceSpan textAppearanceSpan = sparseArray.get(i);
        if (textAppearanceSpan == null) {
            return new TextAppearanceSpan(context, R.style.pdd_res_0x7f11026d);
        }
        return textAppearanceSpan;
    }

    private static TextAppearanceSpan e(int i, SparseArray<TextAppearanceSpan> sparseArray, Context context) {
        TextAppearanceSpan textAppearanceSpan = sparseArray.get(i);
        if (textAppearanceSpan == null) {
            return new TextAppearanceSpan(context, R.style.pdd_res_0x7f11026c);
        }
        return textAppearanceSpan;
    }
}
