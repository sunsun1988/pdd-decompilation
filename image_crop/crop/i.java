package com.xunmeng.pinduoduo.image_crop.crop;

import android.graphics.Rect;
import android.view.View;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i {
    private static Rect c(int i, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        int i8;
        int i9 = i5 * 2;
        int i10 = i4 - i9;
        int i11 = i3 - i9;
        Logger.logI("imageViewUtil", "getBitmapRectCenterInsideHelper bitmapWidth:" + i + " bitmapHeight:" + i2 + " viewWidth:" + i11 + " viewHeight:" + i10, "0");
        int i12 = 0;
        if (i2 != 0 && i != 0) {
            if ((i11 * 1.0f) / i <= (i10 * 1.0f) / i2) {
                i7 = (i2 * i11) / i;
                i6 = i11;
            } else {
                i6 = (i * i10) / i2;
                i7 = i10;
            }
            if (i6 == i11) {
                i8 = (i10 - i7) / 2;
            } else {
                i12 = (i11 - i6) / 2;
                i8 = 0;
            }
            int i13 = i12 + i5;
            int i14 = i8 + i5;
            return new Rect(i13, i14, i6 + i13, i7 + i14);
        }
        return new Rect(0, 0, i11, i10);
    }

    public static Rect a(int i, int i2, View view, int i3) {
        return c(i, i2, view.getWidth(), view.getHeight(), i3);
    }

    public static Rect b(int i, int i2, int i3, int i4, int i5) {
        return c(i, i2, i3, i4, i5);
    }
}
