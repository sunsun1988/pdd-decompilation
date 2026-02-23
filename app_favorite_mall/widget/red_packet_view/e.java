package com.xunmeng.pinduoduo.app_favorite_mall.widget.red_packet_view;

import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e {
    public static String a(String str, TextView textView, int i, int i2) {
        if (((int) textView.getPaint().measureText(str)) < i) {
            return str;
        }
        String str2 = "..." + i.a(str, l.m(str) - i2);
        String b = i.b(str, 0, l.m(str) - i2);
        int m = l.m(b);
        while (true) {
            if (((int) textView.getPaint().measureText(b + str2)) < i || m < 1) {
                break;
            }
            if (m <= l.m(b)) {
                b = i.b(b, 0, m);
            }
            m--;
        }
        return b + str2;
    }
}
