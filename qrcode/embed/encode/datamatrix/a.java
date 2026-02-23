package com.xunmeng.pinduoduo.qrcode.embed.encode.datamatrix;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.qrcode.embed.encode.EmbedBarcodeFormat;
import com.xunmeng.pinduoduo.qrcode.embed.encode.EmbedEncodeHintType;
import com.xunmeng.pinduoduo.qrcode.embed.encode.common.b;
import com.xunmeng.pinduoduo.qrcode.embed.encode.datamatrix.encoder.SymbolShapeHint;
import com.xunmeng.pinduoduo.qrcode.embed.encode.datamatrix.encoder.i;
import com.xunmeng.pinduoduo.qrcode.embed.encode.datamatrix.encoder.j;
import com.xunmeng.pinduoduo.qrcode.embed.encode.datamatrix.encoder.k;
import com.xunmeng.pinduoduo.qrcode.embed.encode.e;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class a implements e {
    private static b b(com.xunmeng.pinduoduo.qrcode.embed.encode.datamatrix.encoder.e eVar, k kVar) {
        boolean z;
        boolean z2;
        int g = kVar.g();
        int h = kVar.h();
        com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.a.b bVar = new com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.a.b(kVar.i(), kVar.j());
        int i = 0;
        for (int i2 = 0; i2 < h; i2++) {
            if (i2 % kVar.e == 0) {
                int i3 = 0;
                for (int i4 = 0; i4 < kVar.i(); i4++) {
                    if (i4 % 2 == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    bVar.f(i3, i, z2);
                    i3++;
                }
                i++;
            }
            int i5 = 0;
            for (int i6 = 0; i6 < g; i6++) {
                if (i6 % kVar.d == 0) {
                    bVar.f(i5, i, true);
                    i5++;
                }
                bVar.f(i5, i, eVar.a(i6, i2));
                i5++;
                if (i6 % kVar.d == kVar.d - 1) {
                    if (i2 % 2 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bVar.f(i5, i, z);
                    i5++;
                }
            }
            i++;
            if (i2 % kVar.e == kVar.e - 1) {
                int i7 = 0;
                for (int i8 = 0; i8 < kVar.i(); i8++) {
                    bVar.f(i7, i, true);
                    i7++;
                }
                i++;
            }
        }
        return c(bVar);
    }

    private static b c(com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.a.b bVar) {
        int b = bVar.b();
        int a2 = bVar.a();
        b bVar2 = new b(b, a2);
        bVar2.c();
        for (int i = 0; i < b; i++) {
            for (int i2 = 0; i2 < a2; i2++) {
                if (bVar.c(i, i2) == 1) {
                    bVar2.b(i, i2);
                }
            }
        }
        return bVar2;
    }

    @Override // com.xunmeng.pinduoduo.qrcode.embed.encode.e
    public b a(String str, EmbedBarcodeFormat embedBarcodeFormat, int i, int i2, Map<EmbedEncodeHintType, ?> map) {
        com.xunmeng.pinduoduo.qrcode.embed.encode.b bVar;
        if (!str.isEmpty()) {
            if (embedBarcodeFormat == EmbedBarcodeFormat.DATA_MATRIX) {
                if (i >= 0 && i2 >= 0) {
                    SymbolShapeHint symbolShapeHint = SymbolShapeHint.FORCE_NONE;
                    com.xunmeng.pinduoduo.qrcode.embed.encode.b bVar2 = null;
                    if (map != null) {
                        SymbolShapeHint symbolShapeHint2 = (SymbolShapeHint) l.h(map, EmbedEncodeHintType.DATA_MATRIX_SHAPE);
                        if (symbolShapeHint2 != null) {
                            symbolShapeHint = symbolShapeHint2;
                        }
                        com.xunmeng.pinduoduo.qrcode.embed.encode.b bVar3 = (com.xunmeng.pinduoduo.qrcode.embed.encode.b) l.h(map, EmbedEncodeHintType.MIN_SIZE);
                        if (bVar3 == null) {
                            bVar3 = null;
                        }
                        bVar = (com.xunmeng.pinduoduo.qrcode.embed.encode.b) l.h(map, EmbedEncodeHintType.MAX_SIZE);
                        if (bVar == null) {
                            bVar = null;
                        }
                        bVar2 = bVar3;
                    } else {
                        bVar = null;
                    }
                    String a2 = j.a(str, symbolShapeHint, bVar2, bVar);
                    k f = k.f(l.m(a2), symbolShapeHint, bVar2, bVar, true);
                    com.xunmeng.pinduoduo.qrcode.embed.encode.datamatrix.encoder.e eVar = new com.xunmeng.pinduoduo.qrcode.embed.encode.datamatrix.encoder.e(i.a(a2, f), f.g(), f.h());
                    eVar.b();
                    return b(eVar, f);
                }
                throw new IllegalArgumentException("Requested dimensions are too small: " + i + 'x' + i2);
            }
            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got " + embedBarcodeFormat);
        }
        throw new IllegalArgumentException("Found empty contents");
    }
}
