package com.xunmeng.pinduoduo.app_default_home.e;

import android.graphics.Bitmap;
import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class m {
    public static boolean a(Bitmap bitmap, com.xunmeng.pinduoduo.arch.foundation.a.d<Integer> dVar) {
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        if (height >= 20 && width >= 20) {
            int i = height / 6;
            int i2 = width / 11;
            for (int i3 = i; i3 < height; i3 += i) {
                for (int i4 = i2; i4 < width; i4 += i2) {
                    int pixel = bitmap.getPixel(i4, i3);
                    if (dVar.test(Integer.valueOf(pixel))) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u000723p\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(pixel), Integer.valueOf(i4), Integer.valueOf(i3));
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
