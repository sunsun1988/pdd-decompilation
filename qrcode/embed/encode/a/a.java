package com.xunmeng.pinduoduo.qrcode.embed.encode.a;

import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.qrcode.embed.encode.EmbedBarcodeFormat;
import com.xunmeng.pinduoduo.qrcode.embed.encode.EmbedEncodeHintType;
import com.xunmeng.pinduoduo.qrcode.embed.encode.a.a.c;
import com.xunmeng.pinduoduo.qrcode.embed.encode.common.b;
import com.xunmeng.pinduoduo.qrcode.embed.encode.e;
import java.nio.charset.Charset;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class a implements e {
    private static final Charset b = Charset.forName("ISO-8859-1");

    private static b c(String str, EmbedBarcodeFormat embedBarcodeFormat, int i, int i2, Charset charset, int i3, int i4) {
        if (embedBarcodeFormat == EmbedBarcodeFormat.AZTEC) {
            return d(c.a(str.getBytes(charset), i3, i4), i, i2);
        }
        throw new IllegalArgumentException("Can only encode AZTEC, but got " + embedBarcodeFormat);
    }

    @Override // com.xunmeng.pinduoduo.qrcode.embed.encode.e
    public b a(String str, EmbedBarcodeFormat embedBarcodeFormat, int i, int i2, Map<EmbedEncodeHintType, ?> map) {
        Charset charset;
        int i3;
        int i4;
        Charset charset2 = b;
        int i5 = 33;
        if (map != null) {
            if (l.h(map, EmbedEncodeHintType.CHARACTER_SET) != null) {
                charset2 = Charset.forName(l.h(map, EmbedEncodeHintType.CHARACTER_SET).toString());
            }
            Object h = l.h(map, EmbedEncodeHintType.ERROR_CORRECTION);
            if (h != null) {
                i5 = h.c(h.toString());
            }
            if (l.h(map, EmbedEncodeHintType.AZTEC_LAYERS) != null) {
                charset = charset2;
                i3 = i5;
                i4 = h.c(l.h(map, EmbedEncodeHintType.AZTEC_LAYERS).toString());
                return c(str, embedBarcodeFormat, i, i2, charset, i3, i4);
            }
            charset = charset2;
            i3 = i5;
        } else {
            charset = charset2;
            i3 = 33;
        }
        i4 = 0;
        return c(str, embedBarcodeFormat, i, i2, charset, i3, i4);
    }

    private static b d(com.xunmeng.pinduoduo.qrcode.embed.encode.a.a.a aVar, int i, int i2) {
        b e = aVar.e();
        if (e != null) {
            int e2 = e.e();
            int f = e.f();
            int max = Math.max(i, e2);
            int max2 = Math.max(i2, f);
            int min = Math.min(max / e2, max2 / f);
            int i3 = (max - (e2 * min)) / 2;
            int i4 = (max2 - (f * min)) / 2;
            b bVar = new b(max, max2);
            int i5 = 0;
            while (i5 < f) {
                int i6 = i3;
                int i7 = 0;
                while (i7 < e2) {
                    if (e.a(i7, i5)) {
                        bVar.d(i6, i4, min, min);
                    }
                    i7++;
                    i6 += min;
                }
                i5++;
                i4 += min;
            }
            return bVar;
        }
        throw new IllegalStateException();
    }
}
