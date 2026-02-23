package com.xunmeng.pinduoduo.qrcode.embed.encode.oned;

import com.xunmeng.pinduoduo.qrcode.embed.encode.EmbedBarcodeFormat;
import com.xunmeng.pinduoduo.qrcode.embed.encode.EmbedEncodeHintType;
import com.xunmeng.pinduoduo.qrcode.embed.encode.WriterException;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g extends n {
    protected static int c(boolean[] zArr, int i, int[] iArr, boolean z) {
        boolean z2;
        int length = iArr.length;
        int i2 = 0;
        while (i2 < length) {
            int i3 = i + 1;
            if (com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            zArr[i] = z2;
            i2++;
            i = i3;
        }
        return 9;
    }

    private static void f(int i, int[] iArr) {
        for (int i2 = 0; i2 < 9; i2++) {
            int i3 = 1;
            if (((1 << (8 - i2)) & i) == 0) {
                i3 = 0;
            }
            iArr[i2] = i3;
        }
    }

    @Override // com.xunmeng.pinduoduo.qrcode.embed.encode.oned.n, com.xunmeng.pinduoduo.qrcode.embed.encode.e
    public com.xunmeng.pinduoduo.qrcode.embed.encode.common.b a(String str, EmbedBarcodeFormat embedBarcodeFormat, int i, int i2, Map<EmbedEncodeHintType, ?> map) throws WriterException {
        if (embedBarcodeFormat == EmbedBarcodeFormat.CODE_93) {
            return super.a(str, embedBarcodeFormat, i, i2, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_93, but got " + embedBarcodeFormat);
    }

    private static int g(String str, int i) {
        int i2 = 0;
        int i3 = 1;
        for (int m = com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 1; m >= 0; m--) {
            i2 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(m)) * i3;
            i3++;
            if (i3 > i) {
                i3 = 1;
            }
        }
        return i2 % 47;
    }

    @Override // com.xunmeng.pinduoduo.qrcode.embed.encode.oned.n
    public boolean[] b(String str) {
        int m = com.xunmeng.pinduoduo.aop_defensor.l.m(str);
        if (m <= 80) {
            int[] iArr = new int[9];
            boolean[] zArr = new boolean[((com.xunmeng.pinduoduo.aop_defensor.l.m(str) + 2 + 2) * 9) + 1];
            f(com.xunmeng.pinduoduo.aop_defensor.l.b(f.f19681a, 47), iArr);
            int c = c(zArr, 0, iArr, true);
            for (int i = 0; i < m; i++) {
                f(com.xunmeng.pinduoduo.aop_defensor.l.b(f.f19681a, "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(i))), iArr);
                c += c(zArr, c, iArr, true);
            }
            int g = g(str, 20);
            f(com.xunmeng.pinduoduo.aop_defensor.l.b(f.f19681a, g), iArr);
            int c2 = c + c(zArr, c, iArr, true);
            f(com.xunmeng.pinduoduo.aop_defensor.l.b(f.f19681a, g(str + "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".charAt(g), 15)), iArr);
            int c3 = c2 + c(zArr, c2, iArr, true);
            f(com.xunmeng.pinduoduo.aop_defensor.l.b(f.f19681a, 47), iArr);
            zArr[c3 + c(zArr, c3, iArr, true)] = true;
            return zArr;
        }
        throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got " + m);
    }
}
