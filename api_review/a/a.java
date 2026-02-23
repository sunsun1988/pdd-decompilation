package com.xunmeng.pinduoduo.api_review.a;

import android.graphics.Bitmap;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_review.review.constant.ServicePmmEvent;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static String a(Bitmap bitmap, boolean z) {
        String str;
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (z) {
                str = ".png";
            } else {
                str = com.pushsdk.a.d;
            }
            return b(byteArray, str);
        } catch (Throwable th) {
            ServicePmmEvent servicePmmEvent = ServicePmmEvent.PMM_ERROR_SHARE_PIC;
            com.xunmeng.pinduoduo.api_review.review.b.c.a(servicePmmEvent, "Fail to generate bitmap array, " + th);
            return null;
        }
    }

    private static String b(byte[] bArr, String str) {
        String str2;
        BufferedOutputStream bufferedOutputStream = null;
        try {
            File file = new File(StorageApi.p(SceneType.GOODS), System.currentTimeMillis() + str);
            str2 = file.getAbsolutePath();
            try {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071UY\u0005\u0007%s", "0", str2);
                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file));
                try {
                    bufferedOutputStream2.write(bArr);
                    bufferedOutputStream2.flush();
                    bufferedOutputStream2.close();
                } catch (Exception e) {
                    e = e;
                    bufferedOutputStream = bufferedOutputStream2;
                    if (bufferedOutputStream != null) {
                        try {
                            bufferedOutputStream.close();
                        } catch (IOException unused) {
                            Logger.logE(com.pushsdk.a.d, "\u0005\u00071V5", "0");
                        }
                    }
                    Logger.i("GoodsBitmapUtils", e);
                    return str2;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
            str2 = com.pushsdk.a.d;
        }
        return str2;
    }
}
