package com.xunmeng.pinduoduo.qrcode.embed.encode.oned;

import com.xunmeng.pinduoduo.qrcode.embed.encode.EmbedBarcodeFormat;
import com.xunmeng.pinduoduo.qrcode.embed.encode.EmbedEncodeHintType;
import com.xunmeng.pinduoduo.qrcode.embed.encode.WriterException;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class n implements com.xunmeng.pinduoduo.qrcode.embed.encode.e {
    private static com.xunmeng.pinduoduo.qrcode.embed.encode.common.b c(boolean[] zArr, int i, int i2, int i3) {
        int length = zArr.length;
        int i4 = i3 + length;
        int max = Math.max(i, i4);
        int max2 = Math.max(1, i2);
        int i5 = max / i4;
        int i6 = (max - (length * i5)) / 2;
        com.xunmeng.pinduoduo.qrcode.embed.encode.common.b bVar = new com.xunmeng.pinduoduo.qrcode.embed.encode.common.b(max, max2);
        int i7 = 0;
        while (i7 < length) {
            if (zArr[i7]) {
                bVar.d(i6, 0, i5, max2);
            }
            i7++;
            i6 += i5;
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static int d(boolean[] zArr, int i, int[] iArr, boolean z) {
        int length = iArr.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            int b = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i3);
            int i4 = 0;
            while (i4 < b) {
                zArr[i] = z;
                i4++;
                i++;
            }
            i2 += b;
            z = !z;
        }
        return i2;
    }

    public abstract boolean[] b(String str);

    @Override // com.xunmeng.pinduoduo.qrcode.embed.encode.e
    public com.xunmeng.pinduoduo.qrcode.embed.encode.common.b a(String str, EmbedBarcodeFormat embedBarcodeFormat, int i, int i2, Map<EmbedEncodeHintType, ?> map) throws WriterException {
        if (!str.isEmpty()) {
            if (i >= 0 && i2 >= 0) {
                int e = e();
                Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(map, EmbedEncodeHintType.MARGIN);
                if (map != null && h != null) {
                    e = com.xunmeng.pinduoduo.aop_defensor.h.c(h.toString());
                }
                return c(b(str), i, i2, e);
            }
            throw new IllegalArgumentException("Negative size is not allowed. Input: " + i + 'x' + i2);
        }
        throw new IllegalArgumentException("Found empty contents");
    }

    public int e() {
        return 10;
    }
}
