package com.xunmeng.pinduoduo.pxing.reader;

import android.graphics.Bitmap;
import com.xunmeng.pinduoduo.qrcode.api.d;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MultiFormatReader extends b {
    private native long createInstance(int[] iArr);

    private native int decode(long j, Bitmap bitmap, Object[] objArr);

    private native void destroyInstance(long j);

    @Override // com.xunmeng.pinduoduo.pxing.reader.b
    int c(Bitmap bitmap, String[] strArr) {
        return decode(this.e, bitmap, strArr);
    }

    @Override // com.xunmeng.pinduoduo.pxing.reader.b
    void d() {
        destroyInstance(this.e);
    }

    @Override // com.xunmeng.pinduoduo.pxing.reader.b, com.xunmeng.pinduoduo.pxing.reader.a
    public d a(Bitmap bitmap, int[] iArr) {
        List<Integer> c = com.xunmeng.pinduoduo.qrcode.api.a.c();
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            if (c.contains(Integer.valueOf(i))) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        int[] b = com.xunmeng.pinduoduo.pxing.utils.a.b(arrayList);
        if (b.length != 0) {
            return super.a(bitmap, b);
        }
        throw new ReaderException("Unsupported formats");
    }

    @Override // com.xunmeng.pinduoduo.pxing.reader.b
    long b(int[] iArr) {
        return createInstance(iArr);
    }
}
