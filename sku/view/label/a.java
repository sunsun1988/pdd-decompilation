package com.xunmeng.pinduoduo.sku.view.label;

import android.text.SpannableStringBuilder;
import android.widget.TextView;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotDateUtil;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.rich.span.e;
import com.xunmeng.pinduoduo.sku_service.entity.h;
import java.util.Locale;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static h c(long j, String str, String str2) {
        return d(j, str, str2, null, 0, 0, -1);
    }

    public static String a(String str, long j, long j2) {
        String h;
        long j3 = j - j2;
        if (j3 > 0 && str != null) {
            if (j3 <= 86400000) {
                int[] differenceInt = DateUtil.getDifferenceInt(j2, j);
                h = com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "%02d:%02d:%02d", Integer.valueOf(l.b(differenceInt, 0)), Integer.valueOf(l.b(differenceInt, 1)), Integer.valueOf(l.b(differenceInt, 2)));
            } else {
                int i = (int) (j3 / 86400000);
                h = com.xunmeng.pinduoduo.aop_defensor.h.h("%1$s天%2$s小时", String.valueOf(i), String.valueOf((int) (((j3 - ((BotDateUtil.DAY * i) * 1000)) / 3600) / 1000)));
            }
            return str.replaceAll("#time#", h);
        }
        return com.pushsdk.a.d;
    }

    public static CharSequence b(TextView textView, String str, String str2, int i, int i2) {
        if (textView != null && str != null) {
            if (str2 != null && i > 0 && i2 > 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("#" + str);
                e eVar = new e(textView, str2, ScreenUtil.dip2px((float) i), ScreenUtil.dip2px((float) i2), null);
                eVar.d = ScreenUtil.dip2px(0.5f);
                eVar.k(0, ScreenUtil.dip2px(3.0f));
                spannableStringBuilder.setSpan(eVar, 0, 1, 33);
                return spannableStringBuilder;
            }
            return str;
        }
        return null;
    }

    public static h d(long j, String str, String str2, String str3, int i, int i2, int i3) {
        h hVar = new h();
        hVar.c = j;
        hVar.f21750a = str;
        hVar.b = str2;
        if (str3 != null && i > 0 && i2 > 0) {
            hVar.e = str3;
            hVar.f = i;
            hVar.g = i2;
        }
        hVar.d = i3;
        return hVar;
    }
}
