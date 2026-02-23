package com.xunmeng.pinduoduo.qrcode.embed.encode.oned;

import com.xunmeng.pinduoduo.qrcode.embed.encode.FormatException;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class p extends m {
    static final int[] b = {1, 1, 1};
    static final int[] c = {1, 1, 1, 1, 1};
    static final int[] d = {1, 1, 1, 1, 1, 1};
    static final int[][] e;
    static final int[][] f;

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        e = iArr;
        int[][] iArr2 = new int[20];
        f = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i = 10; i < 20; i++) {
            int[] iArr3 = e[i - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i2 = 0; i2 < iArr3.length; i2++) {
                iArr4[i2] = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr3, (iArr3.length - i2) - 1);
            }
            f[i] = iArr4;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean g(CharSequence charSequence) throws FormatException {
        int t = com.xunmeng.pinduoduo.aop_defensor.l.t(charSequence);
        if (t == 0) {
            return false;
        }
        int i = 0;
        for (int i2 = t - 2; i2 >= 0; i2 -= 2) {
            int charAt = charSequence.charAt(i2) - '0';
            if (charAt >= 0 && charAt <= 9) {
                i += charAt;
            } else {
                throw FormatException.getFormatInstance();
            }
        }
        int i3 = i * 3;
        for (int i4 = t - 1; i4 >= 0; i4 -= 2) {
            int charAt2 = charSequence.charAt(i4) - '0';
            if (charAt2 >= 0 && charAt2 <= 9) {
                i3 += charAt2;
            } else {
                throw FormatException.getFormatInstance();
            }
        }
        if (i3 % 10 != 0) {
            return false;
        }
        return true;
    }
}
