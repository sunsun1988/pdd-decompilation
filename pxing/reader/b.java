package com.xunmeng.pinduoduo.pxing.reader;

import android.graphics.Bitmap;
import com.xunmeng.pinduoduo.qrcode.api.d;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class b implements a {
    long e;

    abstract long b(int[] iArr);

    abstract int c(Bitmap bitmap, String[] strArr);

    abstract void d();

    @Override // com.xunmeng.pinduoduo.pxing.reader.a
    public d a(Bitmap bitmap, int[] iArr) {
        if (com.xunmeng.pinduoduo.pxing.utils.b.a()) {
            if (bitmap != null && !bitmap.isRecycled()) {
                if (bitmap.getConfig() == Bitmap.Config.ARGB_8888) {
                    if (iArr != null && iArr.length != 0) {
                        long b = b(iArr);
                        this.e = b;
                        if (b != 0) {
                            String[] strArr = new String[2];
                            int c = c(bitmap, strArr);
                            d();
                            return new d(c, strArr[0], com.xunmeng.pinduoduo.pxing.utils.a.a(strArr[1], -1));
                        }
                        throw new ReaderException("Native instance creation error");
                    }
                    throw new ReaderException("No available decoding formats");
                }
                throw new ReaderException("Only ARGB_8888 format supported");
            }
            throw new ReaderException("Image is null or recycled");
        }
        throw new ReaderException("so is not ready");
    }
}
