package com.xunmeng.pinduoduo.basekit.util;

import android.app.PddActivityThread;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import java.io.ByteArrayOutputStream;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    public static Bitmap f(Context context, Uri uri) {
        Bitmap bitmap = null;
        try {
            ParcelFileDescriptor openFileDescriptor = com.xunmeng.pinduoduo.sa.e.c.a(context, "com.xunmeng.pinduoduo.basekit.util.BitmapUtils").openFileDescriptor(uri, "r");
            if (openFileDescriptor != null) {
                bitmap = BitmapFactory.decodeFileDescriptor(openFileDescriptor.getFileDescriptor());
                openFileDescriptor.close();
                return bitmap;
            }
            return null;
        } catch (Exception e) {
            Logger.e("BitmapUtils", e);
            return bitmap;
        }
    }

    public static Bitmap b(String str, int i) {
        int i2;
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i3 = 1;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        options.inJustDecodeBounds = false;
        int i4 = options.outWidth;
        int i5 = options.outHeight;
        Logger.logD("BitmapUtils", "before bitmap Width :=" + i4 + "bitmap Height :=" + i5, "0");
        if (i4 < i) {
            Bitmap decodeFile = BitmapFactory.decodeFile(str);
            Bitmap d = d(decodeFile, i);
            if (decodeFile != null && !decodeFile.isRecycled()) {
                decodeFile.recycle();
                return d;
            }
            return d;
        }
        if (i4 > i5 && i4 > 720) {
            i2 = options.outWidth / 720;
        } else if (i4 < i5 && i5 > 1280) {
            i2 = options.outHeight / 1280;
        } else {
            i2 = 1;
        }
        if (i2 > 0) {
            i3 = i2;
        }
        options.inSampleSize = i3;
        return BitmapFactory.decodeFile(str, options);
    }

    public static Bitmap d(Bitmap bitmap, int i) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f = i / width;
        Matrix matrix = new Matrix();
        matrix.postScale(f, f);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    public static Bitmap e(Context context, String str, Uri uri) {
        if (Build.VERSION.SDK_INT > 28 && uri != null) {
            return f(context, uri);
        }
        return BitmapFactory.decodeFile(str);
    }

    public static Bitmap g(Bitmap bitmap, float f, float f2) {
        if (bitmap == null) {
            return null;
        }
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        float f3 = f / width;
        float f4 = f2 / height;
        if (f4 > f3) {
            f3 = f4;
        }
        matrix.postScale(f3, f3);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, (int) width, (int) height, matrix, true);
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    public static byte[] h(Bitmap bitmap, long j) {
        if (bitmap != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int i = 100;
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            while (i > 0 && byteArrayOutputStream.toByteArray().length > j) {
                byteArrayOutputStream.reset();
                i -= 10;
                bitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
            }
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
            return byteArrayOutputStream.toByteArray();
        }
        return null;
    }

    public static void j(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
    }

    private static String k(Context context, Uri uri) {
        Cursor cursor;
        try {
            cursor = com.xunmeng.pinduoduo.sensitive_api_impl.a.a(com.xunmeng.pinduoduo.sa.e.c.a(context, "com.xunmeng.pinduoduo.basekit.util.BitmapUtils"), uri, new String[]{"_data"}, null, null, null, "com.xunmeng.pinduoduo.basekit.util.BitmapUtils");
        } catch (Exception e) {
            Logger.e("BitmapUtils", e);
            cursor = null;
        }
        if (cursor == null) {
            return uri.getPath();
        }
        boolean contains = uri.toString().contains("content://com.android.providers.media.documents/document/image");
        String str = com.pushsdk.a.d;
        if (contains) {
            String decode = Uri.decode(uri.toString());
            String a2 = com.xunmeng.pinduoduo.aop_defensor.i.a(decode, com.xunmeng.pinduoduo.aop_defensor.l.o(decode, ":") + 1);
            ContentResolver a3 = com.xunmeng.pinduoduo.sa.e.c.a(context, "com.xunmeng.pinduoduo.basekit.util.BitmapUtils");
            Uri uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            Cursor a4 = com.xunmeng.pinduoduo.sensitive_api_impl.a.a(a3, uri2, null, " _id = " + a2, null, null, "com.xunmeng.pinduoduo.basekit.util.BitmapUtils");
            if (a4 == null) {
                cursor.close();
                return uri.getPath();
            }
            a4.moveToFirst();
            int columnIndex = a4.getColumnIndex("_data");
            if (columnIndex >= 0) {
                str = a4.getString(columnIndex);
            }
            a4.close();
            cursor.close();
            return str;
        }
        if (cursor.moveToFirst()) {
            int columnIndex2 = cursor.getColumnIndex("_data");
            if (columnIndex2 >= 0) {
                str = cursor.getString(columnIndex2);
            }
            cursor.close();
        }
        return str;
    }

    public static Bitmap a(String str) {
        int indexOf;
        Bitmap decodeByteArray;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Logger.logD("BitmapUtils", "uri:=" + str, "0");
        if (str.startsWith("data:") && (indexOf = str.indexOf("base64,")) != -1) {
            String a2 = com.xunmeng.pinduoduo.aop_defensor.i.a(str, indexOf + 7);
            Logger.logD("BitmapUtils", "base64Uri:=" + a2, "0");
            byte[] b = com.xunmeng.pinduoduo.basekit.commonutil.a.b(a2);
            if (b != null && (decodeByteArray = BitmapFactory.decodeByteArray(b, 0, b.length)) != null) {
                Logger.logD(com.pushsdk.a.d, "\u0005\u00072LF", "0");
                return decodeByteArray;
            }
        }
        return null;
    }

    public static Bitmap c(Intent intent, int i) {
        int i2;
        Uri data = intent.getData();
        if (data == null) {
            return null;
        }
        String k = k(PddActivityThread.getApplication(), data);
        if (TextUtils.isEmpty(k)) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i3 = 1;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(k, options);
        options.inJustDecodeBounds = false;
        int i4 = options.outWidth;
        int i5 = options.outHeight;
        Logger.logD("BitmapUtils", "before bitmap Width :=" + i4 + "bitmap Height :=" + i5, "0");
        if (i4 < i) {
            Bitmap decodeFile = BitmapFactory.decodeFile(k);
            Bitmap d = d(decodeFile, i);
            if (decodeFile != null && !decodeFile.isRecycled()) {
                decodeFile.recycle();
                return d;
            }
            return d;
        }
        if (i4 > i5 && i4 > 720) {
            i2 = options.outWidth / 720;
        } else if (i4 < i5 && i5 > 1280) {
            i2 = options.outHeight / 1280;
        } else {
            i2 = 1;
        }
        if (i2 > 0) {
            i3 = i2;
        }
        options.inSampleSize = i3;
        return BitmapFactory.decodeFile(k, options);
    }

    public static byte[] i(Context context) {
        Bitmap decodeResource = BitmapFactory.decodeResource(context.getResources(), t.a(context));
        if (decodeResource != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            decodeResource.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        }
        return null;
    }
}
