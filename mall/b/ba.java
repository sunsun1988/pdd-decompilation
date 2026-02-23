package com.xunmeng.pinduoduo.mall.b;

import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class ba {
    public void b(String str, String str2) {
        i(str, str2, 0);
    }

    protected abstract int[] d();

    protected abstract void e(int[] iArr);

    protected abstract void f();

    protected abstract void g(int i);

    protected abstract void h(String str);

    public void i(String str, String str2, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!TextUtils.isEmpty(str2)) {
            c(str2);
        }
        h(str);
        int[] d = d();
        char c = 65535;
        int i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        int i3 = 0;
        if (i2 != 573532139) {
            if (i2 != 1065544188) {
                if (i2 == 1203024221 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "TYPE_PRODUCT_SINGLE")) {
                    c = 2;
                }
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "TYPE_PRODUCT_NORMAL")) {
                c = 1;
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "TYPE_PRODUCT_BIG")) {
            c = 0;
        }
        if (c != 0) {
            if (c == 1 || c == 2) {
                if (d.length > 0) {
                    i3 = com.xunmeng.pinduoduo.aop_defensor.l.b(d, 0) + i;
                }
                f();
            }
        } else {
            if (d.length > 0) {
                i3 = com.xunmeng.pinduoduo.aop_defensor.l.b(d, 0) + 1 + i;
            }
            e(d);
        }
        g(i3);
    }

    public void c(String str) {
    }
}
