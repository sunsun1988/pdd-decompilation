package com.xunmeng.pinduoduo.goods.helper;

import android.widget.TextView;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static final char[] g = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
    private final char[] h = new char[7];
    private TextView i;
    private TextView j;
    private TextView k;
    private TextView l;

    private void m(int i, int i2, TextView textView) {
        if (textView == null) {
            return;
        }
        if (i2 < 0) {
            i2 = 0;
        } else if (i2 > 99) {
            i2 %= 24;
        }
        int i3 = i2 / 10;
        int i4 = i2 % 10;
        char[] cArr = this.h;
        if (i != 0 && i != 2 && i != 4) {
            if (i == 6) {
                char c = cArr[i];
                char[] cArr2 = g;
                if (c != cArr2[i4]) {
                    cArr[i] = cArr2[i4];
                    textView.setText(cArr, i, 1);
                    return;
                }
                return;
            }
            return;
        }
        char c2 = cArr[i];
        char[] cArr3 = g;
        if (c2 != cArr3[i3] || cArr[i + 1] != cArr3[i4]) {
            cArr[i] = cArr3[i3];
            cArr[i + 1] = cArr3[i4];
            textView.setText(cArr, i, 2);
        }
    }

    public void e(long j) {
        if (j < 0) {
            return;
        }
        int i = (int) (j / 3600000);
        long j2 = j % 3600000;
        int i2 = (int) (j2 / 60000);
        long j3 = j2 % 60000;
        m(0, i, this.i);
        m(2, i2, this.j);
        m(4, (int) (j3 / 1000), this.k);
        m(6, (int) ((j3 % 1000) / 100), this.l);
    }

    public void f() {
        m(0, 0, this.i);
        m(2, 0, this.j);
        m(4, 0, this.k);
        m(6, 0, this.l);
    }

    public a a(TextView textView) {
        this.i = textView;
        return this;
    }

    public a b(TextView textView) {
        this.j = textView;
        return this;
    }

    public a c(TextView textView) {
        this.k = textView;
        return this;
    }

    public a d(TextView textView) {
        this.l = textView;
        return this;
    }
}
