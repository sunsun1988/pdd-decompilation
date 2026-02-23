package com.xunmeng.pinduoduo.wallet.common.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Build;
import android.renderscript.RSRuntimeException;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {
    public static Bitmap a(Context context, Bitmap bitmap, float f, int i) {
        return b(context, bitmap, f, i, false);
    }

    public static Bitmap b(Context context, Bitmap bitmap, float f, int i, boolean z) {
        Bitmap a2;
        if (bitmap != null && bitmap.getWidth() != 0 && bitmap.getHeight() != 0) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Matrix matrix = new Matrix();
            matrix.setScale(f, f);
            Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            if (Build.VERSION.SDK_INT >= 17) {
                a2 = c(context, createBitmap, i, z);
            } else {
                a2 = com.xunmeng.pinduoduo.glide.g.a.a.a(createBitmap, i, z);
            }
            if (f == 1.0f) {
                if (z && !bitmap.isRecycled() && a2 != bitmap) {
                    bitmap.recycle();
                }
                return a2;
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(a2, width, height, true);
            if (!a2.isRecycled()) {
                a2.recycle();
            }
            if (z && !bitmap.isRecycled() && createScaledBitmap != bitmap) {
                bitmap.recycle();
            }
            return createScaledBitmap;
        }
        return null;
    }

    public static Bitmap c(Context context, Bitmap bitmap, int i, boolean z) {
        if (!z) {
            bitmap = bitmap.copy(bitmap.getConfig(), true);
        }
        try {
            return com.xunmeng.pinduoduo.glide.g.a.b.a(context, bitmap, i);
        } catch (RSRuntimeException unused) {
            return com.xunmeng.pinduoduo.glide.g.a.a.a(bitmap, i, z);
        }
    }
}
