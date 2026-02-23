package com.xunmeng.pinduoduo.glide.util;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Pair;
import com.bumptech.glide.Glide;
import com.bumptech.glide.i.k;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ImageTypeTransformUtil {
    private static Pair<Boolean, String> a(InputStream inputStream, String str) {
        if (inputStream == null) {
            return new Pair<>(false, str);
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        ImageType a2 = a(bufferedInputStream);
        if (a2 != ImageType.WEBP_STATIC && a2 != ImageType.HEIC) {
            if (a2 == ImageType.PDIC) {
                try {
                    Bitmap a3 = com.xunmeng.pinduoduo.glide.pdic.c.a(Glide.getPdicDecoder(), k.q(bufferedInputStream));
                    if (a3 != null) {
                        return a(a3, 100, str);
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073yU\u0005\u0007%s", "0", str);
                } catch (Exception e) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073yV\u0005\u0007%s\u0005\u0007%s", "0", str, e.toString());
                }
            }
        } else {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            Bitmap decodeStream = BitmapFactory.decodeStream(bufferedInputStream, null, options);
            if (decodeStream != null) {
                return a(decodeStream, 70, str);
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073yM\u0005\u0007%s\u0005\u0007%s", "0", a2.name(), str);
        }
        return new Pair<>(false, str);
    }

    public static Pair<Boolean, String> transformType(File file) {
        if (file == null) {
            return new Pair<>(false, com.pushsdk.a.d);
        }
        try {
            return a(new FileInputStream(file), file.getAbsolutePath());
        } catch (FileNotFoundException e) {
            Logger.logE("Image.TypeTransformUtil", "transformType occur e:" + e + ", sourceFile:" + file.getAbsolutePath(), "0");
            return new Pair<>(false, file.getAbsolutePath());
        }
    }

    private static ImageType a(InputStream inputStream) {
        StringBuilder sb;
        ImageType imageType = ImageType.UNKNOWN;
        inputStream.mark(1024);
        try {
            try {
                imageType = new a(inputStream).a();
            } catch (IOException e) {
                Logger.logE("Image.TypeTransformUtil", "getImageType occur e:" + e, "0");
                try {
                    inputStream.reset();
                } catch (IOException e2) {
                    e = e2;
                    sb = new StringBuilder();
                    sb.append("getImageType occur e:");
                    sb.append(e);
                    Logger.logE("Image.TypeTransformUtil", sb.toString(), "0");
                    return imageType;
                }
            }
            try {
                inputStream.reset();
            } catch (IOException e3) {
                e = e3;
                sb = new StringBuilder();
                sb.append("getImageType occur e:");
                sb.append(e);
                Logger.logE("Image.TypeTransformUtil", sb.toString(), "0");
                return imageType;
            }
            return imageType;
        } catch (Throwable th) {
            try {
                inputStream.reset();
            } catch (IOException e4) {
                Logger.logE("Image.TypeTransformUtil", "getImageType occur e:" + e4, "0");
            }
            throw th;
        }
    }

    private static Pair<Boolean, String> a(Bitmap bitmap, int i, String str) {
        Bitmap.CompressFormat compressFormat;
        String str2;
        if (bitmap.hasAlpha()) {
            compressFormat = Bitmap.CompressFormat.PNG;
            str2 = ".png";
        } else {
            compressFormat = Bitmap.CompressFormat.JPEG;
            str2 = ".jpg";
        }
        try {
            File s = com.xunmeng.pinduoduo.glide.e.a.s();
            File file = new File(s, a() + str2);
            bitmap.compress(compressFormat, i, new BufferedOutputStream(new FileOutputStream(file)));
            return new Pair<>(true, file.getAbsolutePath());
        } catch (Exception e) {
            Logger.logE("Image.TypeTransformUtil", "saveBitmapToFile occur e:" + e, "0");
            return new Pair<>(false, str);
        }
    }

    private static String a() {
        return UUID.randomUUID().toString().replaceAll("-", com.pushsdk.a.d);
    }

    public static Pair<Boolean, String> transformType(String str) {
        if (TextUtils.isEmpty(str)) {
            return new Pair<>(false, str);
        }
        File file = new File(str);
        if (l.G(file)) {
            return transformType(file);
        }
        return new Pair<>(false, str);
    }
}
