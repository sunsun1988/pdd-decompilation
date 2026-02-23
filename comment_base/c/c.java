package com.xunmeng.pinduoduo.comment_base.c;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.rich.g;
import com.xunmeng.pinduoduo.ui.span.GlideCenterImageSpan;
import com.xunmeng.pinduoduo.util.r;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    public static GlideCenterImageSpan.a d(String str, int i, int i2, int i3, int i4, int i5) {
        return new GlideCenterImageSpan.a().m(false).n(str).k(ScreenUtil.dip2px(i)).l(ScreenUtil.dip2px(i2)).q(i3).r(i4).p(ScreenUtil.dip2px(i5));
    }

    public static SpannableStringBuilder a(SpannableStringBuilder spannableStringBuilder, String str, String str2, int i, int i2) {
        if (TextUtils.isEmpty(str)) {
            return spannableStringBuilder;
        }
        try {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) str);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(r.b(str2, -16777216)), length, str.length() + length, 17);
            if (i2 != -1) {
                spannableStringBuilder.setSpan(new StyleSpan(i2), length, str.length() + length, 33);
            }
            if (i > 0) {
                spannableStringBuilder.setSpan(new AbsoluteSizeSpan(i, true), length, str.length() + length, 17);
            }
        } catch (Exception unused) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073bL\u0005\u0007%s", "0", str);
            spannableStringBuilder.append((CharSequence) str);
        }
        return spannableStringBuilder;
    }

    public static void b(SpannableStringBuilder spannableStringBuilder, String str, int i, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (i <= 0) {
            i = 14;
        }
        int m = l.m(str);
        spannableStringBuilder.append((CharSequence) g.a(str).h(0, m, i).f(0, m, r.b(str2, -10987173)).r());
    }

    public static void c(SpannableStringBuilder spannableStringBuilder, TextView textView, String str, int i, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (i <= 0) {
            i6 = 16;
        } else {
            i6 = i;
        }
        if (i2 <= 0) {
            i7 = 14;
        } else {
            i7 = i2;
        }
        textView.setPadding(0, 0, 0, ScreenUtil.dip2px(i5));
        GlideCenterImageSpan glideCenterImageSpan = new GlideCenterImageSpan(textView, d(str, i7, i6, i3, i4, i5), null);
        spannableStringBuilder.append(" ");
        spannableStringBuilder.setSpan(glideCenterImageSpan, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
    }
}
