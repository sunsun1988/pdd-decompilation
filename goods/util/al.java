package com.xunmeng.pinduoduo.goods.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class al {
    public static boolean a(Bitmap bitmap, Rect rect) {
        if (bitmap != null && !bitmap.isRecycled()) {
            if (rect == null) {
                try {
                    rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                } catch (OutOfMemoryError e) {
                    Logger.logE("GoodsDetail.ImageUtils", "isDeepBitmap(), oom, e = " + e, "0");
                    com.xunmeng.pinduoduo.goods.m.a.c.a(107, "OutOfMemoryError", com.pushsdk.a.d + e);
                    return false;
                }
            }
            int i = (rect.right - rect.left) + 1;
            int i2 = ((rect.bottom - rect.top) + 1) * i;
            if (i2 <= 0) {
                return false;
            }
            int[] iArr = new int[i2];
            try {
                bitmap.getPixels(iArr, 0, i, rect.left, rect.top, rect.right, rect.bottom);
                long j = 0;
                for (int i3 = 0; i3 < i2; i3++) {
                    j += e(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i3));
                }
                long j2 = j / i2;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Fz\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(j), Integer.valueOf(i2), Long.valueOf(j2));
                return j2 < 128;
            } catch (Exception e2) {
                com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.ImageUtils#isDeepBitmap", e2);
            }
        }
        return false;
    }

    public static Rect b(Bitmap bitmap, int i) {
        if (bitmap == null) {
            return null;
        }
        return new Rect(0, 0, bitmap.getWidth(), i);
    }

    public static void c(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
    }

    private static int e(int i) {
        double d = (16711680 & i) >> 16;
        Double.isNaN(d);
        double d2 = (65280 & i) >> 8;
        Double.isNaN(d2);
        double d3 = (d * 0.299d) + (d2 * 0.587d);
        double d4 = i & 255;
        Double.isNaN(d4);
        return (int) (d3 + (d4 * 0.114d));
    }

    public static void d(Context context, ImageView imageView, int i, int i2, String str) {
        if (TextUtils.isEmpty(str) && i > 0 && i2 > 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 8);
            return;
        }
        int dip2px = ScreenUtil.dip2px(i);
        int dip2px2 = ScreenUtil.dip2px(i2);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = dip2px;
            layoutParams.height = dip2px2;
            imageView.setLayoutParams(layoutParams);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 0);
        GlideUtils.with(context).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).load(str).decodeDesiredSize(dip2px, dip2px2).diskCacheStrategy(DiskCacheStrategy.RESULT).into(imageView);
    }
}
