package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.b;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.util.Log;
import android.util.Pair;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f13052a;

    public static String c(File file) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{file}, null, f13052a, true, 5562);
        if (c.f1422a) {
            return (String) c.b;
        }
        try {
            return com.xunmeng.pinduoduo.az.a.a(new FileInputStream(file));
        } catch (Exception e) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u0007342\u0005\u0007%s", "0", Log.getStackTraceString(e));
            return com.pushsdk.a.d;
        }
    }

    public static String d(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f13052a, true, 5563);
        if (c.f1422a) {
            return (String) c.b;
        }
        try {
            return com.xunmeng.pinduoduo.az.a.b(new FileInputStream(str));
        } catch (Exception e) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000734a\u0005\u0007%s", "0", Log.getStackTraceString(e));
            return com.pushsdk.a.d;
        }
    }

    public static byte[] f(Bitmap bitmap, long j) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bitmap, new Long(j)}, null, f13052a, true, 5565);
        if (c.f1422a) {
            return (byte[]) c.b;
        }
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 100;
        if (com.xunmeng.pinduoduo.chat.base.c.a.r()) {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        } else {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        }
        while (i > 40 && byteArrayOutputStream.toByteArray().length > j) {
            byteArrayOutputStream.reset();
            i -= 10;
            if (com.xunmeng.pinduoduo.chat.base.c.a.r()) {
                bitmap.compress(Bitmap.CompressFormat.PNG, i, byteArrayOutputStream);
            } else {
                bitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
            }
        }
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static Bitmap g(String str, int i) {
        int i2;
        int i3 = 1;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i)}, null, f13052a, true, 5566);
        if (c.f1422a) {
            return (Bitmap) c.b;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        options.inJustDecodeBounds = false;
        int i4 = options.outWidth;
        int i5 = options.outHeight;
        PLog.logI("Pdd.BitmapUtils", "before bitmap Width :=" + i4 + "bitmap Height :=" + i5, "0");
        if (i4 < i) {
            Bitmap decodeFile = BitmapFactory.decodeFile(str);
            Bitmap d = com.xunmeng.pinduoduo.basekit.util.d.d(decodeFile, i);
            if (decodeFile != null && !decodeFile.isRecycled()) {
                decodeFile.recycle();
                return d;
            }
            return d;
        }
        if (i4 >= i5 && i4 > 1080) {
            i2 = options.outWidth / 1080;
        } else if (i4 <= i5 && i5 > 1920) {
            i2 = options.outHeight / 1920;
        } else {
            i2 = 1;
        }
        if (i2 > 0) {
            i3 = i2;
        }
        options.inSampleSize = i3;
        return BitmapFactory.decodeFile(str, options);
    }

    public static String b(Bitmap bitmap, String str) {
        StringBuilder sb;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bitmap, str}, null, f13052a, true, 5561);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (bitmap == null) {
            return com.pushsdk.a.d;
        }
        File file = new File(str);
        if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000733x\u0005\u0007%s", "0", com.xunmeng.pinduoduo.aop_defensor.l.H(file));
        }
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    if (!bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                } catch (IOException e) {
                    e = e;
                    fileOutputStream2 = fileOutputStream;
                    PLog.logE("MediaHelper", "saveImage " + e.getMessage(), "0");
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (IOException e2) {
                            e = e2;
                            sb = new StringBuilder();
                            sb.append("close ");
                            sb.append(e.getMessage());
                            PLog.logE("MediaHelper", sb.toString(), "0");
                            return file.getAbsolutePath();
                        }
                    }
                    return file.getAbsolutePath();
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream2 = fileOutputStream;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (IOException e3) {
                            PLog.logE("MediaHelper", "close " + e3.getMessage(), "0");
                        }
                    }
                    throw th;
                }
            } catch (IOException e4) {
                e = e4;
            }
            try {
                fileOutputStream.close();
            } catch (IOException e5) {
                e = e5;
                sb = new StringBuilder();
                sb.append("close ");
                sb.append(e.getMessage());
                PLog.logE("MediaHelper", sb.toString(), "0");
                return file.getAbsolutePath();
            }
            return file.getAbsolutePath();
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static Pair<Boolean, String> e(String str, long j) {
        boolean z = false;
        FileOutputStream fileOutputStream = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Long(j)}, null, f13052a, true, 5564);
        if (c.f1422a) {
            return (Pair) c.b;
        }
        String a2 = com.xunmeng.pinduoduo.chat.unifylayer.util.a.a();
        try {
            Bitmap g = g(str, CommandConfig.VIDEO_DUMP);
            if (g != null) {
                int e = com.xunmeng.pinduoduo.chat.api.a.a.e(str);
                if (e != 0) {
                    Matrix matrix = new Matrix();
                    matrix.preRotate(e);
                    Bitmap createBitmap = Bitmap.createBitmap(g, 0, 0, g.getWidth(), g.getHeight(), matrix, true);
                    if (createBitmap != null) {
                        g.recycle();
                        g = createBitmap;
                    }
                }
                byte[] f = f(g, j);
                FileOutputStream fileOutputStream2 = new FileOutputStream(a2);
                try {
                    fileOutputStream2.write(f);
                    fileOutputStream = fileOutputStream2;
                    z = true;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    try {
                        PLog.logE(com.pushsdk.a.d, "\u0005\u000734A\u0005\u0007%s", "0", Log.getStackTraceString(th));
                        com.aimi.android.common.util.g.d(fileOutputStream);
                        return new Pair<>(Boolean.valueOf(z), a2);
                    } catch (Throwable th2) {
                        com.aimi.android.common.util.g.d(fileOutputStream);
                        throw th2;
                    }
                }
            } else {
                PLog.logE("MediaHelper", "new bitmap is null. " + str, "0");
            }
        } catch (Throwable th3) {
            th = th3;
        }
        com.aimi.android.common.util.g.d(fileOutputStream);
        return new Pair<>(Boolean.valueOf(z), a2);
    }
}
