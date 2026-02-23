package com.xunmeng.pinduoduo.app_search_common.g;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import com.aimi.android.common.e.c;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class s {
    public static SpannableString b(String str, List<String> list) {
        int i;
        SpannableString spannableString = new SpannableString(str);
        int m = com.xunmeng.pinduoduo.aop_defensor.l.m(str);
        int[] iArr = new int[m];
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            String str2 = (String) V.next();
            int m2 = com.xunmeng.pinduoduo.aop_defensor.l.m(str2);
            for (int i2 = 0; i2 <= m - m2; i2++) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, com.xunmeng.pinduoduo.aop_defensor.i.b(str, i2, i2 + m2))) {
                    for (int i3 = 0; i3 < m2; i3++) {
                        iArr[i3 + i2] = 1;
                    }
                }
            }
        }
        int i4 = 0;
        boolean z = true;
        int i5 = -1;
        int i6 = -1;
        while (i4 < m) {
            if (z && com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i4) == 1) {
                i5 = i4;
                z = false;
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i4) == 1 && (i = i4 + 1) < m && com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i) == 0) {
                i6 = i4;
            }
            int i7 = i4 + 1;
            if (i7 != m || com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i4) != 1) {
                i4 = i6;
            }
            if (i5 > -1 && i4 != -1) {
                spannableString.setSpan(new ForegroundColorSpan(-2085340), i5, i4 + 1, 33);
                z = true;
                i5 = -1;
                i6 = -1;
            } else {
                i6 = i4;
            }
            i4 = i7;
        }
        return spannableString;
    }

    public static boolean a() {
        return c.a.S();
    }
}
