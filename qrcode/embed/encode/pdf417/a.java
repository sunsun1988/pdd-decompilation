package com.xunmeng.pinduoduo.qrcode.embed.encode.pdf417;

import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.qrcode.embed.encode.EmbedBarcodeFormat;
import com.xunmeng.pinduoduo.qrcode.embed.encode.EmbedEncodeHintType;
import com.xunmeng.pinduoduo.qrcode.embed.encode.WriterException;
import com.xunmeng.pinduoduo.qrcode.embed.encode.common.b;
import com.xunmeng.pinduoduo.qrcode.embed.encode.e;
import com.xunmeng.pinduoduo.qrcode.embed.encode.pdf417.encoder.Compaction;
import com.xunmeng.pinduoduo.qrcode.embed.encode.pdf417.encoder.c;
import com.xunmeng.pinduoduo.qrcode.embed.encode.pdf417.encoder.d;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class a implements e {
    private static byte[][] d(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance(byte.class, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    private static b c(byte[][] bArr, int i) {
        int i2 = i * 2;
        b bVar = new b(bArr[0].length + i2, bArr.length + i2);
        bVar.c();
        int f = (bVar.f() - i) - 1;
        int i3 = 0;
        while (i3 < bArr.length) {
            for (int i4 = 0; i4 < bArr[0].length; i4++) {
                if (bArr[i3][i4] == 1) {
                    bVar.b(i4 + i, f);
                }
            }
            i3++;
            f--;
        }
        return bVar;
    }

    @Override // com.xunmeng.pinduoduo.qrcode.embed.encode.e
    public b a(String str, EmbedBarcodeFormat embedBarcodeFormat, int i, int i2, Map<EmbedEncodeHintType, ?> map) throws WriterException {
        int i3;
        int i4;
        if (embedBarcodeFormat == EmbedBarcodeFormat.PDF_417) {
            d dVar = new d();
            int i5 = 30;
            int i6 = 2;
            if (map != null) {
                Object h = l.h(map, EmbedEncodeHintType.PDF417_COMPACT);
                if (h != null) {
                    dVar.e(h.g(h.toString()));
                }
                Object h2 = l.h(map, EmbedEncodeHintType.PDF417_COMPACTION);
                if (h2 != null) {
                    dVar.d(Compaction.valueOf(h2.toString()));
                }
                Object h3 = l.h(map, EmbedEncodeHintType.PDF417_DIMENSIONS);
                if (h3 != null) {
                    c cVar = (c) h3;
                    dVar.c(cVar.b(), cVar.a(), cVar.d(), cVar.c());
                }
                Object h4 = l.h(map, EmbedEncodeHintType.MARGIN);
                if (h4 != null) {
                    i5 = h.c(h4.toString());
                }
                Object h5 = l.h(map, EmbedEncodeHintType.ERROR_CORRECTION);
                if (h5 != null) {
                    i6 = h.c(h5.toString());
                }
                Object h6 = l.h(map, EmbedEncodeHintType.CHARACTER_SET);
                if (h6 != null) {
                    dVar.f(Charset.forName(h6.toString()));
                }
                i4 = i5;
                i3 = i6;
            } else {
                i3 = 2;
                i4 = 30;
            }
            return b(dVar, str, i3, i, i2, i4);
        }
        throw new IllegalArgumentException("Can only encode PDF_417, but got " + embedBarcodeFormat);
    }

    private static b b(d dVar, String str, int i, int i2, int i3, int i4) throws WriterException {
        boolean z;
        boolean z2;
        boolean z3;
        dVar.b(str, i);
        byte[][] c = dVar.a().c(1, 4);
        if (i3 > i2) {
            z = true;
        } else {
            z = false;
        }
        if (c[0].length < c.length) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z ^ z2) {
            c = d(c);
            z3 = true;
        } else {
            z3 = false;
        }
        int length = i2 / c[0].length;
        int length2 = i3 / c.length;
        if (length >= length2) {
            length = length2;
        }
        if (length > 1) {
            byte[][] c2 = dVar.a().c(length, length * 4);
            if (z3) {
                c2 = d(c2);
            }
            return c(c2, i4);
        }
        return c(c, i4);
    }
}
