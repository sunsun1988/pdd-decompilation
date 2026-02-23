package com.xunmeng.pinduoduo.pxing.writer;

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class b implements a {
    long e;

    abstract long b(int i);

    abstract Bitmap c(byte[] bArr, int i, int i2, Map<String, ?> map);

    abstract void d();

    @Override // com.xunmeng.pinduoduo.pxing.writer.a
    public Bitmap a(String str, int i, int i2, int i3, Map<String, ?> map) {
        if (com.xunmeng.pinduoduo.pxing.utils.b.a()) {
            if (!TextUtils.isEmpty(str)) {
                if (i2 >= 0 && i3 >= 0) {
                    long b = b(i);
                    this.e = b;
                    if (b != 0) {
                        try {
                            Bitmap c = c(str.getBytes("UTF-8"), i2, i3, map);
                            d();
                            return c;
                        } catch (UnsupportedEncodingException unused) {
                            throw new WriterException("Unsupported Encoding UTF-8");
                        }
                    }
                    throw new WriterException("Native instance creation error");
                }
                throw new WriterException("Requested dimensions are too small: " + i2 + 'x' + i3);
            }
            throw new WriterException("Contents are empty");
        }
        throw new WriterException("so is not ready");
    }
}
