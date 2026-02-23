package com.xunmeng.pinduoduo.util;

import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import java.lang.reflect.Array;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ak {
    private static float[] c = new float[60];
    private static float[] d = new float[60];
    private static float[] e = new float[60];
    private static float[] f = new float[60];
    private static float[][] g = (float[][]) Array.newInstance(float.class, 26, 60);
    private static float[][] h = (float[][]) Array.newInstance(float.class, 26, 60);
    private static float[] i = new float[60];
    private static float[] j = new float[60];

    public static float b(TextView textView, String str) {
        float d2;
        if (str == null) {
            return 0.0f;
        }
        int floor = (int) Math.floor(textView.getTextSize());
        if (floor > 59) {
            return textView.getPaint().measureText(str);
        }
        int codePointCount = str.codePointCount(0, com.xunmeng.pinduoduo.aop_defensor.l.m(str));
        char[] p = com.xunmeng.pinduoduo.aop_defensor.l.p(str);
        float f2 = 0.0f;
        for (int i2 = 0; i2 < codePointCount; i2++) {
            int codePointAt = Character.codePointAt(p, i2);
            if (19968 <= codePointAt && codePointAt <= 40869) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.d(d, floor) == 0.0f) {
                    d[floor] = textView.getPaint().measureText(StringUtil.getString(R.string.utils_me));
                }
                d2 = com.xunmeng.pinduoduo.aop_defensor.l.d(d, floor);
            } else if (48 <= codePointAt && codePointAt <= 57) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.d(c, floor) == 0.0f) {
                    c[floor] = textView.getPaint().measureText("4");
                }
                d2 = com.xunmeng.pinduoduo.aop_defensor.l.d(c, floor);
            } else if (97 <= codePointAt && codePointAt <= 122) {
                int i3 = codePointAt - 97;
                if (com.xunmeng.pinduoduo.aop_defensor.l.d(h[i3], floor) == 0.0f) {
                    h[i3][floor] = textView.getPaint().measureText(String.valueOf((char) codePointAt));
                }
                d2 = com.xunmeng.pinduoduo.aop_defensor.l.d(h[i3], floor);
            } else if (65 <= codePointAt && codePointAt <= 90) {
                int i4 = codePointAt - 65;
                if (com.xunmeng.pinduoduo.aop_defensor.l.d(g[i4], floor) == 0.0f) {
                    g[i4][floor] = textView.getPaint().measureText(String.valueOf((char) codePointAt));
                }
                d2 = com.xunmeng.pinduoduo.aop_defensor.l.d(g[i4], floor);
            } else if (codePointAt == 46) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.d(e, floor) == 0.0f) {
                    e[floor] = textView.getPaint().measureText(String.valueOf((char) codePointAt));
                }
                d2 = com.xunmeng.pinduoduo.aop_defensor.l.d(e, floor);
            } else if (codePointAt == 8230) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.d(f, floor) == 0.0f) {
                    f[floor] = textView.getPaint().measureText(String.valueOf((char) codePointAt));
                }
                d2 = com.xunmeng.pinduoduo.aop_defensor.l.d(f, floor);
            } else if (codePointAt == 165) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.d(i, floor) == 0.0f) {
                    i[floor] = textView.getPaint().measureText(String.valueOf((char) codePointAt));
                }
                d2 = com.xunmeng.pinduoduo.aop_defensor.l.d(i, floor);
            } else if (codePointAt == 43) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.d(j, floor) == 0.0f) {
                    j[floor] = textView.getPaint().measureText(String.valueOf((char) codePointAt));
                }
                d2 = com.xunmeng.pinduoduo.aop_defensor.l.d(j, floor);
            } else {
                return textView.getPaint().measureText(str);
            }
            f2 += d2;
        }
        return f2;
    }

    public static float a(TextView textView) {
        return b(textView, textView.getText().toString());
    }
}
