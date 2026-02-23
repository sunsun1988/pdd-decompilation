package com.xunmeng.pinduoduo.qrcode.embed.encode.oned;

import com.xunmeng.pinduoduo.qrcode.embed.encode.EmbedBarcodeFormat;
import com.xunmeng.pinduoduo.qrcode.embed.encode.EmbedEncodeHintType;
import com.xunmeng.pinduoduo.qrcode.embed.encode.WriterException;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class e extends n {
    private static void c(int i, int[] iArr) {
        for (int i2 = 0; i2 < 9; i2++) {
            int i3 = 1;
            if (((1 << (8 - i2)) & i) != 0) {
                i3 = 2;
            }
            iArr[i2] = i3;
        }
    }

    @Override // com.xunmeng.pinduoduo.qrcode.embed.encode.oned.n, com.xunmeng.pinduoduo.qrcode.embed.encode.e
    public com.xunmeng.pinduoduo.qrcode.embed.encode.common.b a(String str, EmbedBarcodeFormat embedBarcodeFormat, int i, int i2, Map<EmbedEncodeHintType, ?> map) throws WriterException {
        if (embedBarcodeFormat == EmbedBarcodeFormat.CODE_39) {
            return super.a(str, embedBarcodeFormat, i, i2, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_39, but got " + embedBarcodeFormat);
    }

    @Override // com.xunmeng.pinduoduo.qrcode.embed.encode.oned.n
    public boolean[] b(String str) {
        int m = com.xunmeng.pinduoduo.aop_defensor.l.m(str);
        if (m <= 80) {
            int[] iArr = new int[9];
            int i = m + 25;
            for (int i2 = 0; i2 < m; i2++) {
                int indexOf = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. *$/+%".indexOf(str.charAt(i2));
                if (indexOf >= 0) {
                    c(com.xunmeng.pinduoduo.aop_defensor.l.b(d.f19680a, indexOf), iArr);
                    for (int i3 = 0; i3 < 9; i3++) {
                        i += com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i3);
                    }
                } else {
                    throw new IllegalArgumentException("Bad contents: " + str);
                }
            }
            boolean[] zArr = new boolean[i];
            c(d.b, iArr);
            int d = d(zArr, 0, iArr, true);
            int[] iArr2 = {1};
            int d2 = d + d(zArr, d, iArr2, false);
            for (int i4 = 0; i4 < m; i4++) {
                c(com.xunmeng.pinduoduo.aop_defensor.l.b(d.f19680a, "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. *$/+%".indexOf(str.charAt(i4))), iArr);
                int d3 = d2 + d(zArr, d2, iArr, true);
                d2 = d3 + d(zArr, d3, iArr2, false);
            }
            c(d.b, iArr);
            d(zArr, d2, iArr, true);
            return zArr;
        }
        throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got " + m);
    }
}
