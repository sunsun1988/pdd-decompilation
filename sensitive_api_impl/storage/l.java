package com.xunmeng.pinduoduo.sensitive_api_impl.storage;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.r;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class l {
    public static Uri b(Context context, String str) {
        if (!d()) {
            String str2 = com.pushsdk.a.d;
            if (context != null && !TextUtils.isEmpty(str)) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("_data", str);
                contentValues.put("description", "save image ---");
                contentValues.put("mime_type", "image/jpeg");
                try {
                    Uri insert = context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                    StringBuilder sb = new StringBuilder();
                    sb.append("path:");
                    sb.append(str);
                    sb.append(", uri:");
                    if (insert != null) {
                        str2 = insert.toString();
                    }
                    sb.append(str2);
                    Logger.logI("RefreshAlbumUtils", sb.toString(), "0");
                    return insert;
                } catch (Exception e) {
                    Logger.e("RefreshAlbumUtils", e);
                    return null;
                }
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Pp", "0");
            return null;
        }
        return null;
    }

    public static boolean d() {
        if (com.aimi.android.common.build.a.v >= 30 && Build.VERSION.SDK_INT > 29 && AbTest.instance().isFlowControl("sensitive_api_refresh_on_android30_5660", true)) {
            return true;
        }
        return false;
    }

    private static Uri e(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (!file.exists()) {
                com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.sensitive_api_impl.storage.k_5#d");
            }
            com.xunmeng.pinduoduo.sa.aop.a.a(context, new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(file)), "com.xunmeng.pinduoduo.sensitive_api_impl.storage.k_5#d");
            return f(context, file);
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074OQ", "0");
        return null;
    }

    private static Uri f(Context context, File file) {
        Cursor cursor = null;
        if (file == null || !file.exists()) {
            return null;
        }
        try {
            Cursor query = context.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{"_id"}, "_data=? ", new String[]{file.getAbsolutePath()}, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        int columnIndex = query.getColumnIndex("_id");
                        if (columnIndex == -1) {
                            if (query != null) {
                                query.close();
                            }
                            return null;
                        }
                        int i = query.getInt(columnIndex);
                        Uri a2 = r.a("content://media/external/images/media");
                        Uri withAppendedPath = Uri.withAppendedPath(a2, com.pushsdk.a.d + i);
                        if (query != null) {
                            query.close();
                        }
                        return withAppendedPath;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = query;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (query != null) {
                query.close();
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static Uri a(Context context, String str) {
        if (!d()) {
            if (context != null && !TextUtils.isEmpty(str)) {
                File file = new File(str);
                if (!file.exists()) {
                    com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.sensitive_api_impl.storage.k_5#a");
                }
                Uri fromFile = Uri.fromFile(file);
                Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", fromFile);
                intent.setPackage(context.getPackageName());
                com.xunmeng.pinduoduo.sa.aop.a.a(context, intent, "com.xunmeng.pinduoduo.sensitive_api_impl.storage.k_5#a");
                return fromFile;
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074OM", "0");
            return null;
        }
        return e(context, str);
    }

    public static Uri c(Context context, String str) {
        if (!d()) {
            if (context != null && !TextUtils.isEmpty(str)) {
                try {
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    mediaMetadataRetriever.setDataSource(str);
                    int parseInt = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
                    File file = new File(str);
                    long currentTimeMillis = System.currentTimeMillis();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_data", str);
                    contentValues.put("description", "save video ---");
                    contentValues.put("mime_type", "video/mp4");
                    contentValues.put("_display_name", file.getName());
                    contentValues.put("datetaken", Long.valueOf(currentTimeMillis));
                    contentValues.put("date_modified", Long.valueOf(currentTimeMillis));
                    contentValues.put("date_added", Long.valueOf(currentTimeMillis));
                    contentValues.put("_size", Long.valueOf(file.length()));
                    contentValues.put(Consts.DURATION, Integer.valueOf(parseInt));
                    return context.getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);
                } catch (Exception e) {
                    Logger.e("RefreshAlbumUtils", e);
                    return null;
                }
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Pp", "0");
            return null;
        }
        return e(context, str);
    }
}
