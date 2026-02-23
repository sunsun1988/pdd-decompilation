package com.xunmeng.pinduoduo.mall.c;

import android.text.TextPaint;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.util.ImString;
import java.text.DecimalFormat;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class n {
    public static String d(long j, long j2) {
        long j3 = j - j2;
        if (j3 < 0) {
            return "00:00:00";
        }
        long j4 = j3 / 1000;
        long j5 = j4 % 60;
        long j6 = j4 / 60;
        return f(j6 / 60) + ":" + f(j6 % 60) + ":" + f(j5);
    }

    public static String a(long j) {
        return new DecimalFormat("0.##").format(((float) j) / 100.0f);
    }

    public static String b(long j) {
        return new DecimalFormat("0.#").format(((float) j) / 10.0f);
    }

    public static String e(TextPaint textPaint, String str, float f) {
        int measureText;
        if (f > 0.0f && (measureText = (int) (f / (textPaint.measureText(str) / com.xunmeng.pinduoduo.aop_defensor.l.m(str)))) >= 1 && measureText < com.xunmeng.pinduoduo.aop_defensor.l.m(str) && textPaint.measureText(com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, 1)) <= f) {
            int i = measureText + 1;
            boolean z = true;
            while (i < com.xunmeng.pinduoduo.aop_defensor.l.m(str) && textPaint.measureText(com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, i)) <= f) {
                measureText++;
                i++;
                z = false;
            }
            if (z) {
                int i2 = measureText;
                while (true) {
                    if (measureText > 0) {
                        i2--;
                        if (textPaint.measureText(com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, measureText)) <= f) {
                            measureText = i2 + 1;
                            break;
                        }
                        measureText--;
                    } else {
                        measureText = i2;
                        break;
                    }
                }
            }
            return com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, measureText);
        }
        return com.pushsdk.a.d;
    }

    private static String f(long j) {
        if (j < 10) {
            return "0" + j;
        } else if (j > 99) {
            return "99";
        } else {
            return j + com.pushsdk.a.d;
        }
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return "0";
        }
        int a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(str);
        if (a2 >= 1000000) {
            return ImString.format(R.string.app_mall_ten_thousand, String.valueOf(a2 / 10000));
        }
        return str;
    }
}
