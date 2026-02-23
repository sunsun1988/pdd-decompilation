package com.xunmeng.pinduoduo.sensitive_api_impl.c;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.sensitive_api.b.b;
import com.xunmeng.pinduoduo.sensitive_api.c;
import com.xunmeng.pinduoduo.sensitive_api.l;
import com.xunmeng.pinduoduo.sensitive_api_impl.storage.k;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements b {
    private File j = null;

    private List<c.a> k(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        if (cursor != null) {
            if (cursor.getCount() == 0) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074On", "0");
                k.h();
            }
            while (cursor.moveToNext()) {
                arrayList.add(l(cursor));
            }
            if (!cursor.isClosed()) {
                cursor.close();
            }
        }
        return arrayList;
    }

    private c.a l(Cursor cursor) {
        int i;
        int i2;
        Uri uri;
        String m = m(cursor, cursor.getColumnIndex("_data"));
        String m2 = m(cursor, cursor.getColumnIndex("_display_name"));
        long o = o(cursor, cursor.getColumnIndex("date_modified"));
        String m3 = m(cursor, cursor.getColumnIndex("mime_type"));
        long o2 = o(cursor, cursor.getColumnIndex("_size"));
        int n = n(cursor, cursor.getColumnIndex("_id"));
        long o3 = o(cursor, cursor.getColumnIndex("datetaken"));
        if (Build.VERSION.SDK_INT >= 16) {
            i = n(cursor, cursor.getColumnIndex("width"));
            i2 = n(cursor, cursor.getColumnIndex("height"));
        } else {
            i = 0;
            i2 = 0;
        }
        float p = p(cursor, cursor.getColumnIndex("latitude"));
        float p2 = p(cursor, cursor.getColumnIndex("longitude"));
        if (com.xunmeng.pinduoduo.sensitive_api_impl.storage.c.s()) {
            uri = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, n);
        } else {
            uri = Uri.EMPTY;
        }
        return new c.a(m, m2, o, m3, o2, n, o3, i, i2, p, p2, uri);
    }

    private String m(Cursor cursor, int i) {
        if (cursor != null && i >= 0) {
            return cursor.getString(i);
        }
        return com.pushsdk.a.d;
    }

    private int n(Cursor cursor, int i) {
        if (cursor != null && i >= 0) {
            return cursor.getInt(i);
        }
        return 0;
    }

    private long o(Cursor cursor, int i) {
        if (cursor != null && i >= 0) {
            return cursor.getLong(i);
        }
        return 0L;
    }

    private float p(Cursor cursor, int i) {
        if (cursor != null && i >= 0) {
            return cursor.getFloat(i);
        }
        return 0.0f;
    }

    private List<c.b> q(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        if (cursor != null) {
            while (cursor.moveToNext()) {
                arrayList.add(r(cursor));
            }
            if (!cursor.isClosed()) {
                cursor.close();
            }
        }
        return arrayList;
    }

    private c.b r(Cursor cursor) {
        Uri uri;
        int n = n(cursor, cursor.getColumnIndex("_id"));
        String m = m(cursor, cursor.getColumnIndex("_data"));
        String m2 = m(cursor, cursor.getColumnIndex("mime_type"));
        long o = o(cursor, cursor.getColumnIndex("_size"));
        String m3 = m(cursor, cursor.getColumnIndex(Consts.DURATION));
        String m4 = m(cursor, cursor.getColumnIndex("_display_name"));
        long o2 = o(cursor, cursor.getColumnIndex("date_modified"));
        String m5 = m(cursor, cursor.getColumnIndex("resolution"));
        if (com.xunmeng.pinduoduo.sensitive_api_impl.storage.c.s()) {
            uri = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, n);
        } else {
            uri = Uri.EMPTY;
        }
        return new c.b(n, m, m2, o, m3, m4, o2, m5, uri);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.b.b
    public c.a a(Context context, Uri uri, String str) {
        Cursor cursor;
        c.a aVar = null;
        if (com.xunmeng.pinduoduo.sensitive_api.m.b.a().b("access_album", "pickedUriToImage", str)) {
            return null;
        }
        com.xunmeng.pinduoduo.sensitive_api.h.a.a("access_album", "queryImage", str);
        try {
            cursor = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
        } catch (Exception e) {
            Logger.e("SAPDDAlbum", e);
            cursor = null;
        }
        if (cursor == null) {
            return null;
        }
        if (uri.toString().contains("content://com.android.providers.media.documents/document/image")) {
            String decode = Uri.decode(uri.toString());
            String substring = decode.substring(decode.lastIndexOf(":") + 1);
            Cursor query = context.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, null, " _id = " + substring, null, null);
            if (query == null) {
                return null;
            }
            query.moveToFirst();
            c.a l = l(query);
            if (!query.isClosed()) {
                query.close();
            }
            if (!cursor.isClosed()) {
                cursor.close();
            }
            return l;
        }
        if (cursor.moveToFirst()) {
            aVar = l(cursor);
            if (!cursor.isClosed()) {
                cursor.close();
            }
        }
        return aVar;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.b.b
    public List<c.a> b(Context context, Uri uri, String[] strArr, String str, String[] strArr2, String str2, String str3) {
        boolean z;
        if (com.xunmeng.pinduoduo.sensitive_api.m.b.a().b("access_album", "queryImage", str3)) {
            return new ArrayList();
        }
        com.xunmeng.pinduoduo.sensitive_api.h.a.a("access_album", "queryImage", str3);
        Cursor cursor = null;
        try {
            cursor = context.getContentResolver().query(uri, strArr, str, strArr2, str2);
            if (cursor.getCount() == 0 && com.xunmeng.pinduoduo.sensitive_api_impl.storage.c.r()) {
                cursor = context.getContentResolver().query(uri, strArr, str, strArr2, str2);
                if (cursor.getCount() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074NG\u0005\u0007%s", "0", Boolean.valueOf(z));
                if (z) {
                    k.i(str3);
                }
            }
        } catch (Exception e) {
            Logger.e("SAPDDAlbum", e);
        }
        return k(cursor);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.b.b
    public List<c.a> c(Context context, Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal, String str) {
        boolean z;
        if (com.xunmeng.pinduoduo.sensitive_api.m.b.a().b("access_album", "queryImage", str)) {
            return new ArrayList();
        }
        com.xunmeng.pinduoduo.sensitive_api.h.a.a("access_album", "queryImage", str);
        Cursor cursor = null;
        try {
            cursor = context.getContentResolver().query(uri, strArr, bundle, cancellationSignal);
            if (cursor.getCount() == 0 && com.xunmeng.pinduoduo.sensitive_api_impl.storage.c.r()) {
                cursor = context.getContentResolver().query(uri, strArr, bundle, cancellationSignal);
                if (cursor.getCount() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074NG\u0005\u0007%s", "0", Boolean.valueOf(z));
                if (z) {
                    k.i(str);
                }
            }
        } catch (Exception e) {
            Logger.e("SAPDDAlbum", e);
        }
        return k(cursor);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.b.b
    public List<c.b> d(Context context, Uri uri, String[] strArr, String str, String[] strArr2, String str2, String str3) {
        if (com.xunmeng.pinduoduo.sensitive_api.m.b.a().b("access_album", "queryVideo", str3)) {
            return new ArrayList();
        }
        com.xunmeng.pinduoduo.sensitive_api.h.a.a("access_album", "queryVideo", str3);
        Cursor cursor = null;
        try {
            cursor = context.getContentResolver().query(uri, strArr, str, strArr2, str2);
        } catch (Exception e) {
            Logger.e("SAPDDAlbum", e);
        }
        return q(cursor);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.b.b
    public List<c.b> e(Context context, Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal, String str) {
        if (com.xunmeng.pinduoduo.sensitive_api.m.b.a().b("access_album", "queryVideo", str)) {
            return new ArrayList();
        }
        com.xunmeng.pinduoduo.sensitive_api.h.a.a("access_album", "queryVideo", str);
        Cursor cursor = null;
        try {
            cursor = context.getContentResolver().query(uri, strArr, bundle, cancellationSignal);
        } catch (Exception e) {
            Logger.e("SAPDDAlbum", e);
        }
        return q(cursor);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.b.b
    public String f(Context context, String str) {
        Cursor cursor;
        String str2 = null;
        if (com.xunmeng.pinduoduo.sensitive_api.m.b.a().b("access_album", "getLatestVideoPhoto", str) || context == null || context.getContentResolver() == null) {
            return null;
        }
        String[] strArr = {"_data", "date_modified"};
        com.xunmeng.pinduoduo.sensitive_api.h.a.a("access_album", "getLatestVideoPhoto", str);
        try {
            if (com.aimi.android.common.build.a.v >= 30 && Build.VERSION.SDK_INT > 29) {
                Bundle bundle = new Bundle();
                bundle.putString("android:query-arg-sql-selection", "mime_type=?");
                bundle.putStringArray("android:query-arg-sql-selection-args", new String[]{"video/mp4"});
                bundle.putInt("android:query-arg-limit", 1);
                bundle.putInt("android:query-arg-sort-direction", 1);
                bundle.putString("android:query-arg-sql-sort-order", "date_modified DESC");
                cursor = context.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, bundle, null);
            } else {
                cursor = context.getContentResolver().query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, strArr, "mime_type=?", new String[]{"video/mp4"}, "date_modified DESC LIMIT 1");
            }
        } catch (Exception e) {
            Logger.e("SAPDDAlbum", e);
            cursor = null;
        }
        if (cursor != null && cursor.getCount() > 0) {
            cursor.moveToFirst();
            str2 = cursor.getString(cursor.getColumnIndex("_data"));
            cursor.close();
        }
        if (cursor != null && !cursor.isClosed()) {
            cursor.close();
        }
        if (TextUtils.isEmpty(str2)) {
            return str2;
        }
        return l.a(str2);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.b.b
    public String g(Context context, String str) {
        Cursor cursor;
        String str2 = null;
        if (com.xunmeng.pinduoduo.sensitive_api.m.b.a().b("access_album", "getNewestPhoto", str) || context == null || context.getContentResolver() == null) {
            return null;
        }
        String[] strArr = {"_data", "date_modified"};
        com.xunmeng.pinduoduo.sensitive_api.h.a.a("access_album", "getNewestPhoto", str);
        try {
            if (com.aimi.android.common.build.a.v >= 30 && Build.VERSION.SDK_INT > 29) {
                Bundle bundle = new Bundle();
                bundle.putInt("android:query-arg-limit", 1);
                bundle.putInt("android:query-arg-sort-direction", 1);
                bundle.putString("android:query-arg-sql-sort-order", "date_modified DESC");
                cursor = context.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, bundle, null);
            } else {
                cursor = context.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, null, null, "date_modified DESC LIMIT 1");
            }
        } catch (Exception e) {
            Logger.e("SAPDDAlbum", e);
            cursor = null;
        }
        if (cursor != null && cursor.getCount() > 0) {
            cursor.moveToFirst();
            str2 = cursor.getString(cursor.getColumnIndex("_data"));
            cursor.close();
        }
        if (cursor != null && !cursor.isClosed()) {
            cursor.close();
        }
        if (TextUtils.isEmpty(str2)) {
            return str2;
        }
        return l.a(str2);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.b.b
    public void h(Context context, String str, String str2) {
        if (com.xunmeng.pinduoduo.sensitive_api.m.b.a().b("access_album", "refreshAlbumWithBroadcast", str2)) {
            return;
        }
        com.xunmeng.pinduoduo.sensitive_api.h.a.a("access_album", "refreshAlbumWithBroadcast", str2);
        com.xunmeng.pinduoduo.sensitive_api_impl.storage.l.a(context, str);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.b.b
    public void i(Context context, String str, String str2) {
        if (com.xunmeng.pinduoduo.sensitive_api.m.b.a().b("access_album", "refreshAlbumWithInsertDB", str2)) {
            return;
        }
        com.xunmeng.pinduoduo.sensitive_api.h.a.a("access_album", "refreshAlbumWithInsertDB", str2);
        com.xunmeng.pinduoduo.sensitive_api_impl.storage.l.b(context, str);
    }
}
