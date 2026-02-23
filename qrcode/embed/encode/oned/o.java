package com.xunmeng.pinduoduo.qrcode.embed.encode.oned;

import com.xunmeng.pinduoduo.qrcode.embed.encode.EmbedBarcodeFormat;
import com.xunmeng.pinduoduo.qrcode.embed.encode.EmbedEncodeHintType;
import com.xunmeng.pinduoduo.qrcode.embed.encode.WriterException;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class o implements com.xunmeng.pinduoduo.qrcode.embed.encode.e {
    private final i b = new i();

    @Override // com.xunmeng.pinduoduo.qrcode.embed.encode.e
    public com.xunmeng.pinduoduo.qrcode.embed.encode.common.b a(String str, EmbedBarcodeFormat embedBarcodeFormat, int i, int i2, Map<EmbedEncodeHintType, ?> map) throws WriterException {
        if (embedBarcodeFormat == EmbedBarcodeFormat.UPC_A) {
            return this.b.a(c(str), EmbedBarcodeFormat.EAN_13, i, i2, map);
        }
        throw new IllegalArgumentException("Can only encode UPC-A, but got " + embedBarcodeFormat);
    }

    private static String c(String str) {
        int i;
        int m = com.xunmeng.pinduoduo.aop_defensor.l.m(str);
        if (m == 11) {
            int i2 = 0;
            for (int i3 = 0; i3 < 11; i3++) {
                int charAt = str.charAt(i3) - '0';
                if (i3 % 2 == 0) {
                    i = 3;
                } else {
                    i = 1;
                }
                i2 += charAt * i;
            }
            str = str + ((1000 - i2) % 10);
        } else if (m != 12) {
            throw new IllegalArgumentException("Requested contents should be 11 or 12 digits long, but got " + com.xunmeng.pinduoduo.aop_defensor.l.m(str));
        }
        return '0' + str;
    }
}
