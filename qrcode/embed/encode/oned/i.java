package com.xunmeng.pinduoduo.qrcode.embed.encode.oned;

import com.xunmeng.pinduoduo.qrcode.embed.encode.EmbedBarcodeFormat;
import com.xunmeng.pinduoduo.qrcode.embed.encode.EmbedEncodeHintType;
import com.xunmeng.pinduoduo.qrcode.embed.encode.FormatException;
import com.xunmeng.pinduoduo.qrcode.embed.encode.WriterException;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class i extends q {
    @Override // com.xunmeng.pinduoduo.qrcode.embed.encode.oned.n, com.xunmeng.pinduoduo.qrcode.embed.encode.e
    public com.xunmeng.pinduoduo.qrcode.embed.encode.common.b a(String str, EmbedBarcodeFormat embedBarcodeFormat, int i, int i2, Map<EmbedEncodeHintType, ?> map) throws WriterException {
        if (embedBarcodeFormat == EmbedBarcodeFormat.EAN_13) {
            return super.a(str, embedBarcodeFormat, i, i2, map);
        }
        throw new IllegalArgumentException("Can only encode EAN_13, but got " + embedBarcodeFormat);
    }

    @Override // com.xunmeng.pinduoduo.qrcode.embed.encode.oned.n
    public boolean[] b(String str) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.m(str) == 13) {
            try {
                if (p.g(str)) {
                    int b = com.xunmeng.pinduoduo.aop_defensor.l.b(h.f19682a, com.xunmeng.pinduoduo.aop_defensor.h.c(com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, 1)));
                    boolean[] zArr = new boolean[95];
                    int d = d(zArr, 0, p.b, true) + 0;
                    int i = 1;
                    while (i <= 6) {
                        int i2 = i + 1;
                        int c = com.xunmeng.pinduoduo.aop_defensor.h.c(com.xunmeng.pinduoduo.aop_defensor.i.b(str, i, i2));
                        if (((b >> (6 - i)) & 1) == 1) {
                            c += 10;
                        }
                        d += d(zArr, d, p.f[c], false);
                        i = i2;
                    }
                    int d2 = d + d(zArr, d, p.c, false);
                    int i3 = 7;
                    while (i3 <= 12) {
                        int i4 = i3 + 1;
                        d2 += d(zArr, d2, p.e[com.xunmeng.pinduoduo.aop_defensor.h.c(com.xunmeng.pinduoduo.aop_defensor.i.b(str, i3, i4))], true);
                        i3 = i4;
                    }
                    d(zArr, d2, p.b, true);
                    return zArr;
                }
                throw new IllegalArgumentException("Contents do not pass checksum");
            } catch (FormatException unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        }
        throw new IllegalArgumentException("Requested contents should be 13 digits long, but got " + com.xunmeng.pinduoduo.aop_defensor.l.m(str));
    }
}
