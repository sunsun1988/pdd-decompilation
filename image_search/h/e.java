package com.xunmeng.pinduoduo.image_search.h;

import android.graphics.Bitmap;
import android.media.ExifInterface;
import android.util.Log;
import com.tencent.mars.xlog.PLog;
import java.nio.Buffer;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {
    public static int b(String str) {
        try {
            ExifInterface u = com.xunmeng.pinduoduo.sensitive_api.c.u(str);
            if (u == null) {
                return 0;
            }
            return c(u.getAttributeInt("Orientation", 1));
        } catch (Exception e) {
            PLog.logI("PDD.ImageSearchBitmapUtils", Log.getStackTraceString(e), "0");
            return 0;
        }
    }

    private static int c(int i) {
        if (i != 3) {
            if (i != 6) {
                if (i != 8) {
                    return 0;
                }
                return 270;
            }
            return 90;
        }
        return 180;
    }

    public static Bitmap.Config a(Buffer buffer, int i, int i2) {
        if (i != 0 && i2 != 0 && buffer.capacity() / (i * i2) == 2) {
            return Bitmap.Config.RGB_565;
        }
        return Bitmap.Config.ARGB_8888;
    }
}
