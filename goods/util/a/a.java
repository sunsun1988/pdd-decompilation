package com.xunmeng.pinduoduo.goods.util.a;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import java.lang.reflect.Array;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static float d(int[][] iArr, int[][] iArr2) {
        if (iArr == null || iArr.length == 0 || iArr[0].length == 0 || iArr2 == null || iArr2.length == 0 || iArr2[0].length == 0 || iArr.length != iArr2.length || iArr[0].length != iArr2[0].length) {
            return 0.0f;
        }
        int i = 0;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            for (int i3 = 0; i3 < iArr[0].length; i3++) {
                if (iArr[i2][i3] != iArr2[i2][i3]) {
                    i++;
                }
            }
        }
        return 1.0f - ((i * 1.0f) / (iArr.length * iArr[0].length));
    }

    public static Bitmap a(Bitmap bitmap, int i, int i2) {
        if (bitmap != null && !bitmap.isRecycled() && i2 != 0 && i != 0) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Matrix matrix = new Matrix();
            matrix.postScale(i / width, i2 / height);
            return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, false);
        }
        return null;
    }

    public static int[][] b(Bitmap bitmap, float f, float f2, float f3) {
        if (bitmap != null && !bitmap.isRecycled()) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int[] iArr = new int[width * height];
            int[][] iArr2 = (int[][]) Array.newInstance(int.class, width, height);
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            for (int i = 0; i < height; i++) {
                for (int i2 = 0; i2 < width; i2++) {
                    int i3 = iArr[(width * i) + i2];
                    iArr2[i][i2] = (int) ((((16711680 & i3) >> 16) * f) + (((65280 & i3) >> 8) * f2) + ((i3 & 255) * f3));
                }
            }
            return iArr2;
        }
        return null;
    }

    public static int[][] c(Bitmap bitmap, float f, float f2, float f3) {
        if (bitmap != null && !bitmap.isRecycled()) {
            return f(e(b(bitmap, f, f2, f3)));
        }
        return null;
    }

    private static int[][] e(int[][] iArr) {
        int i;
        if (iArr != null && iArr.length != 0 && iArr[0].length != 0) {
            int length = iArr.length / 16;
            int length2 = iArr[0].length / 16;
            int[][] iArr2 = (int[][]) Array.newInstance(int.class, length, length2);
            for (int i2 = 0; i2 < length; i2++) {
                for (int i3 = 0; i3 < length2; i3++) {
                    iArr2[i2][i3] = 0;
                    for (int i4 = 0; i4 < 16; i4++) {
                        for (int i5 = 0; i5 < 16; i5++) {
                            int i6 = (i2 * 16) + i4;
                            if (i6 < iArr.length && (i = (i3 * 16) + i5) < iArr[0].length) {
                                int[] iArr3 = iArr2[i2];
                                iArr3[i3] = iArr3[i3] + iArr[i6][i];
                            }
                        }
                    }
                    iArr2[i2][i3] = iArr2[i2][i3] / TDnsSourceType.kDSourceProxy;
                }
            }
            return iArr2;
        }
        return null;
    }

    private static int[][] f(int[][] iArr) {
        int i;
        if (iArr != null && iArr.length != 0 && iArr[0].length != 0) {
            int length = iArr.length;
            int length2 = iArr[0].length - 1;
            int[][] iArr2 = (int[][]) Array.newInstance(int.class, length, length2);
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = 0;
                while (i3 < length2) {
                    int[] iArr3 = iArr2[i2];
                    int i4 = i3 + 1;
                    if (iArr[i2][i4] > iArr[i2][i3]) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    iArr3[i3] = i;
                    i3 = i4;
                }
            }
            return iArr2;
        }
        return null;
    }
}
