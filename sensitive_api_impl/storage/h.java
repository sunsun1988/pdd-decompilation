package com.xunmeng.pinduoduo.sensitive_api_impl.storage;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Log;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class h {
    private static File i(Context context, String str) {
        try {
            return GlideUtils.with(context).load(str).asBitmap().memoryCache(false).diskCacheStrategy(DiskCacheStrategy.RESULT).downloadOnly();
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Pe\u0005\u0007%s", "0", str);
            Logger.logE("SAPDDStorage", th.getMessage(), "0");
            return null;
        }
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                Logger.logE("SAPDDStorage", Log.getStackTraceString(th), "0");
            }
        }
    }

    public static void b(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (!(inputStream instanceof BufferedInputStream)) {
            inputStream = new BufferedInputStream(inputStream);
        }
        if (!(outputStream instanceof BufferedOutputStream)) {
            outputStream = new BufferedOutputStream(outputStream);
        }
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                outputStream.write(bArr, 0, read);
            } else {
                outputStream.flush();
                return;
            }
        }
    }

    private static Uri j(String str) {
        File file = new File(str);
        Cursor query = NewBaseApplication.getContext().getContentResolver().query(MediaStore.Images.Media.getContentUri("external"), new String[]{"_id"}, "_data=? ", new String[]{file.getAbsolutePath()}, null);
        Uri uri = null;
        if (query != null && query.moveToFirst()) {
            int columnIndex = query.getColumnIndex("_id");
            if (columnIndex < 0) {
                query.close();
                return null;
            }
            uri = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, query.getInt(columnIndex));
        }
        if (query != null) {
            query.close();
        }
        return uri;
    }

    private static Uri k(String str) {
        File file = new File(str);
        Cursor query = NewBaseApplication.getContext().getContentResolver().query(MediaStore.Video.Media.getContentUri("external"), new String[]{"_id"}, "_data=? ", new String[]{file.getAbsolutePath()}, null);
        Uri uri = null;
        if (query != null && query.moveToFirst()) {
            int columnIndex = query.getColumnIndex("_id");
            if (columnIndex < 0) {
                query.close();
                return null;
            }
            uri = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, query.getInt(columnIndex));
        }
        if (query != null) {
            query.close();
        }
        return uri;
    }

    public static boolean c(Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i, File file) {
        if (g(file)) {
            BufferedOutputStream bufferedOutputStream = null;
            try {
                try {
                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file));
                    try {
                        bitmap.compress(compressFormat, i, bufferedOutputStream2);
                        a(bufferedOutputStream2);
                        return true;
                    } catch (FileNotFoundException e) {
                        e = e;
                        bufferedOutputStream = bufferedOutputStream2;
                        Logger.logE("SAPDDStorage", Log.getStackTraceString(e), "0");
                        a(bufferedOutputStream);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        bufferedOutputStream = bufferedOutputStream2;
                        a(bufferedOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (FileNotFoundException e2) {
                e = e2;
            }
        }
        return false;
    }

    public static boolean d(byte[] bArr, File file) {
        FileOutputStream fileOutputStream;
        if (!g(file)) {
            return false;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(file);
        } catch (Throwable th) {
            th = th;
        }
        try {
            fileOutputStream.write(bArr);
            a(fileOutputStream);
            return true;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            try {
                Logger.logE("SAPDDStorage", Log.getStackTraceString(th), "0");
                return false;
            } finally {
                a(fileOutputStream2);
            }
        }
    }

    public static boolean e(InputStream inputStream, File file) {
        FileOutputStream fileOutputStream;
        if (!g(file)) {
            return false;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(file);
        } catch (Throwable th) {
            th = th;
        }
        try {
            b(inputStream, fileOutputStream);
            a(fileOutputStream);
            return true;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            try {
                Logger.logE("SAPDDStorage", Log.getStackTraceString(th), "0");
                return false;
            } finally {
                a(fileOutputStream2);
            }
        }
    }

    public static boolean f(File file, File file2) {
        FileOutputStream fileOutputStream;
        InputStream openInputStream;
        boolean z = false;
        if (!file.exists()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Or", "0");
            return false;
        }
        if (g(file2)) {
            InputStream inputStream = null;
            try {
                openInputStream = new FileInputStream(file);
            } catch (Throwable th) {
                try {
                    if ((th instanceof FileNotFoundException) && Build.VERSION.SDK_INT >= 29) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074OH", "0");
                        Uri l = l(file.getAbsolutePath());
                        if (l != null) {
                            openInputStream = NewBaseApplication.getContext().getContentResolver().openInputStream(l);
                        } else {
                            throw th;
                        }
                    } else {
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = null;
                    try {
                        Logger.logE("SAPDDStorage", Log.getStackTraceString(th), "0");
                        a(inputStream);
                        a(fileOutputStream);
                        return z;
                    } catch (Throwable th3) {
                        a(inputStream);
                        a(fileOutputStream);
                        throw th3;
                    }
                }
            }
            try {
                fileOutputStream = new FileOutputStream(file2);
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream = null;
            }
            try {
                b(openInputStream, fileOutputStream);
                z = true;
                a(openInputStream);
            } catch (Throwable th5) {
                th = th5;
                inputStream = openInputStream;
                Logger.logE("SAPDDStorage", Log.getStackTraceString(th), "0");
                a(inputStream);
                a(fileOutputStream);
                return z;
            }
            a(fileOutputStream);
        }
        return z;
    }

    public static boolean g(File file) {
        boolean z;
        File parentFile = file.getParentFile();
        if (!parentFile.exists() && !com.xunmeng.pinduoduo.app_storage.monitor.a.a(parentFile, "com.xunmeng.pinduoduo.sensitive_api_impl.storage.g_5#a")) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            Logger.logE("SAPDDStorage", "mkdirs failed,dir:" + parentFile.getPath(), "0");
        }
        return z;
    }

    public static boolean h(String str, File file) {
        File i = i(NewBaseApplication.getContext(), str);
        if (i != null && i.length() != 0) {
            return f(i, file);
        }
        return false;
    }

    private static Uri l(String str) {
        if (str.toLowerCase().endsWith("mp4")) {
            return k(str);
        }
        return j(str);
    }
}
