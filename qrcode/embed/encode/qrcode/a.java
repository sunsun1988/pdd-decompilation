package com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode;

import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.qrcode.embed.encode.EmbedBarcodeFormat;
import com.xunmeng.pinduoduo.qrcode.embed.encode.EmbedEncodeHintType;
import com.xunmeng.pinduoduo.qrcode.embed.encode.WriterException;
import com.xunmeng.pinduoduo.qrcode.embed.encode.common.b;
import com.xunmeng.pinduoduo.qrcode.embed.encode.e;
import com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.a.c;
import com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.a.f;
import com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.decoder.ErrorCorrectionLevel;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class a implements e {
    private static b b(f fVar, int i, int i2, int i3) {
        com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.a.b a2 = fVar.a();
        if (a2 != null) {
            int b = a2.b();
            int a3 = a2.a();
            int i4 = i3 * 2;
            int i5 = b + i4;
            int i6 = i4 + a3;
            int max = Math.max(i, i5);
            int max2 = Math.max(i2, i6);
            int min = Math.min(max / i5, max2 / i6);
            int i7 = (max - (b * min)) / 2;
            int i8 = (max2 - (a3 * min)) / 2;
            b bVar = new b(max, max2);
            int i9 = 0;
            while (i9 < a3) {
                int i10 = i7;
                int i11 = 0;
                while (i11 < b) {
                    if (a2.c(i11, i9) == 1) {
                        bVar.d(i10, i8, min, min);
                    }
                    i11++;
                    i10 += min;
                }
                i9++;
                i8 += min;
            }
            return bVar;
        }
        throw new IllegalStateException();
    }

    @Override // com.xunmeng.pinduoduo.qrcode.embed.encode.e
    public b a(String str, EmbedBarcodeFormat embedBarcodeFormat, int i, int i2, Map<EmbedEncodeHintType, ?> map) throws WriterException {
        if (!str.isEmpty()) {
            if (embedBarcodeFormat == EmbedBarcodeFormat.QR_CODE) {
                if (i >= 0 && i2 >= 0) {
                    ErrorCorrectionLevel errorCorrectionLevel = ErrorCorrectionLevel.L;
                    int i3 = 4;
                    if (map != null) {
                        Object h = l.h(map, EmbedEncodeHintType.ERROR_CORRECTION);
                        if (h != null) {
                            errorCorrectionLevel = ErrorCorrectionLevel.valueOf(h.toString());
                        }
                        Object h2 = l.h(map, EmbedEncodeHintType.MARGIN);
                        if (h2 != null) {
                            i3 = h.c(h2.toString());
                        }
                    }
                    return b(c.a(str, errorCorrectionLevel, map), i, i2, i3);
                }
                throw new IllegalArgumentException("Requested dimensions are too small: " + i + 'x' + i2);
            }
            throw new IllegalArgumentException("Can only encode QR_CODE, but got " + embedBarcodeFormat);
        }
        throw new IllegalArgumentException("Found empty contents");
    }
}
