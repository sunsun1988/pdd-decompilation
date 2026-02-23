package com.xunmeng.pinduoduo.qrcode.embed.encode.oned;

import com.xunmeng.pinduoduo.qrcode.embed.encode.EmbedBarcodeFormat;
import com.xunmeng.pinduoduo.qrcode.embed.encode.EmbedEncodeHintType;
import com.xunmeng.pinduoduo.qrcode.embed.encode.WriterException;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class s extends q {
    @Override // com.xunmeng.pinduoduo.qrcode.embed.encode.oned.n, com.xunmeng.pinduoduo.qrcode.embed.encode.e
    public com.xunmeng.pinduoduo.qrcode.embed.encode.common.b a(String str, EmbedBarcodeFormat embedBarcodeFormat, int i, int i2, Map<EmbedEncodeHintType, ?> map) throws WriterException {
        if (embedBarcodeFormat == EmbedBarcodeFormat.UPC_E) {
            return super.a(str, embedBarcodeFormat, i, i2, map);
        }
        throw new IllegalArgumentException("Can only encode UPC_E, but got " + embedBarcodeFormat);
    }

    @Override // com.xunmeng.pinduoduo.qrcode.embed.encode.oned.n
    public boolean[] b(String str) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.m(str) == 8) {
            int b = com.xunmeng.pinduoduo.aop_defensor.l.b(r.f19684a, com.xunmeng.pinduoduo.aop_defensor.h.c(com.xunmeng.pinduoduo.aop_defensor.i.b(str, 7, 8)));
            boolean[] zArr = new boolean[51];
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
            d(zArr, d, p.d, false);
            return zArr;
        }
        throw new IllegalArgumentException("Requested contents should be 8 digits long, but got " + com.xunmeng.pinduoduo.aop_defensor.l.m(str));
    }
}
