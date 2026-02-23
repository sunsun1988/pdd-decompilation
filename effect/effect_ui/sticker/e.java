package com.xunmeng.pinduoduo.effect.effect_ui.sticker;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {
    public static String a(File file, Bitmap bitmap) {
        if (bitmap == null) {
            Log.e("StickerView", "saveImageToGallery: the bitmap is null");
            return com.pushsdk.a.d;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (IOException e) {
            ThrowableExtension.printStackTrace(e);
        }
        Log.e("StickerView", "saveImageToGallery: the path of bmp is " + file.getAbsolutePath());
        return file.getAbsolutePath();
    }

    public static void b(Context context, File file) {
        if (file != null && l.G(file)) {
            try {
                MediaStore.Images.Media.insertImage(com.xunmeng.pinduoduo.sa.e.c.a(context, "com.xunmeng.pinduoduo.effect.effect_ui.sticker.f_0"), file.getAbsolutePath(), file.getName(), (String) null);
            } catch (FileNotFoundException e) {
                ThrowableExtension.printStackTrace(e);
            }
            com.xunmeng.pinduoduo.sa.aop.a.a(context, new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(file)), "com.xunmeng.pinduoduo.effect.effect_ui.sticker.f_0#a");
            return;
        }
        Log.e("StickerView", "notifySystemGallery: the file do not exist.");
    }

    public static RectF c(float[] fArr) {
        RectF rectF = new RectF(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
        for (int i = 1; i < fArr.length; i += 2) {
            float round = Math.round(l.d(fArr, i - 1) * 10.0f) / 10.0f;
            float round2 = Math.round(l.d(fArr, i) * 10.0f) / 10.0f;
            rectF.left = Math.min(round, rectF.left);
            rectF.top = Math.min(round2, rectF.top);
            rectF.right = Math.max(round, rectF.right);
            rectF.bottom = Math.max(round2, rectF.bottom);
        }
        rectF.sort();
        return rectF;
    }
}
