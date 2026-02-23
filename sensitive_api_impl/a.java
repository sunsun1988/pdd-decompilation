package com.xunmeng.pinduoduo.sensitive_api_impl;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.provider.CalendarContract;
import android.provider.ContactsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.sensitive_api_impl.storage.k;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static final Map<Uri, String> h = new HashMap();
    private static final String i = MediaStore.Images.Media.EXTERNAL_CONTENT_URI.toString();
    private static final String j = MediaStore.Video.Media.EXTERNAL_CONTENT_URI.toString();
    private static final String k = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI.toString();
    private static final String l = ContactsContract.Contacts.CONTENT_URI.getHost();
    private static final String m = CalendarContract.Calendars.CONTENT_URI.getHost();

    private static boolean o(int i2, Uri uri, String str) {
        if (i2 != 1 && i2 != 2 && i2 != 6) {
            if (i2 == 4) {
                p("7", uri, "contacts", str, true);
                if (com.xunmeng.pinduoduo.sensitive_api_impl.storage.c.k()) {
                    return true;
                }
            } else if (i2 == 3) {
                p("9", uri, "external storage", str, true);
                if (com.xunmeng.pinduoduo.sensitive_api_impl.storage.c.l()) {
                    return true;
                }
            } else if (com.xunmeng.pinduoduo.sensitive_api_impl.storage.c.h()) {
                p(GalerieService.APPID_OTHERS, uri, "others", str, false);
            }
        } else {
            p("6", uri, "external media file", str, true);
            if (com.xunmeng.pinduoduo.sensitive_api_impl.storage.c.n()) {
                return true;
            }
        }
        if (uri != null && com.xunmeng.pinduoduo.sensitive_api_impl.storage.c.i()) {
            if (com.xunmeng.pinduoduo.sensitive_api_impl.storage.e.f20599a.m(uri.getHost(), str)) {
                p("12", uri, " ", str, false);
                return false;
            }
            p("11", uri, " ", str, false);
            return true;
        }
        return false;
    }

    private static int q(Uri uri, String str, String str2) {
        if (uri != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ox\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, uri.toString(), str2);
            String uri2 = uri.toString();
            String host = uri.getHost();
            k.g(uri2, host, str, str2);
            com.xunmeng.pinduoduo.sensitive_api.h.a.d(host, str, str2);
            if (uri2.startsWith(i)) {
                com.xunmeng.pinduoduo.sensitive_api.h.a.a("access_album", str + "Image", str2);
                return 1;
            } else if (uri2.startsWith(j)) {
                com.xunmeng.pinduoduo.sensitive_api.h.a.a("access_album", str + "Video", str2);
                return 2;
            } else if (uri2.startsWith(k)) {
                com.xunmeng.pinduoduo.sensitive_api.h.a.a("access_album", str + "Audio", str2);
                return 6;
            } else if (r(uri, l)) {
                com.xunmeng.pinduoduo.sensitive_api.h.a.a("read_contacts", str + "Contacts", str2);
                return 4;
            } else if (r(uri, m)) {
                com.xunmeng.pinduoduo.sensitive_api.h.a.a("read_calendar", str + "Calendar", str2);
                return 5;
            } else if (r(uri, "media")) {
                com.xunmeng.pinduoduo.sensitive_api.h.a.a("1", str + "ExternalStorage", str2);
                return 3;
            }
        }
        return 0;
    }

    static {
        try {
            n();
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
        }
    }

    public static Uri d(ContentResolver contentResolver, Uri uri, ContentValues contentValues, String str) {
        q(uri, "insert", str);
        return contentResolver.insert(uri, contentValues);
    }

    public static int e(ContentResolver contentResolver, Uri uri, String str, String[] strArr, String str2) {
        String uri2;
        if (o(q(uri, "delete", str2), uri, str2)) {
            Object[] objArr = new Object[2];
            objArr[0] = str2;
            if (uri == null) {
                uri2 = com.pushsdk.a.d;
            } else {
                uri2 = uri.toString();
            }
            objArr[1] = uri2;
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074O1\u0005\u0007%s\u0005\u0007%s", "0", objArr);
            return 0;
        }
        return contentResolver.delete(uri, str, strArr);
    }

    public static int f(ContentResolver contentResolver, Uri uri, ContentValues contentValues, String str, String[] strArr, String str2) {
        q(uri, "update", str2);
        return contentResolver.update(uri, contentValues, str, strArr);
    }

    public static InputStream g(ContentResolver contentResolver, Uri uri, String str) throws FileNotFoundException {
        q(uri, "openInputStream", str);
        String uri2 = uri.toString();
        if ((uri2.startsWith(i) || uri2.startsWith(j)) && com.xunmeng.pinduoduo.sensitive_api.m.b.a().b("access_album", "openInputStream", str)) {
            return null;
        }
        return contentResolver.openInputStream(uri);
    }

    private static void p(String str, Uri uri, String str2, String str3, boolean z) {
        String str4;
        String str5 = com.pushsdk.a.d;
        if (uri != null) {
            str4 = uri.toString();
        } else {
            str4 = com.pushsdk.a.d;
        }
        String format = String.format("%s delete %s, uri: %s", str3, str2, str4);
        if (uri != null) {
            str5 = uri.getHost();
        }
        k.e(str, format, str4, str3, str5, z);
    }

    private static boolean r(Uri uri, String str) {
        if (uri == null) {
            return false;
        }
        return TextUtils.equals(uri.getHost(), str);
    }

    public static Cursor a(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, String str3) {
        if (!com.xunmeng.pinduoduo.sensitive_api.e.b.i()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Nt", "0");
            return null;
        }
        int q = q(uri, "query", str3);
        if ((q == 1 || q == 2 || q == 4 || q == 5) && !com.xunmeng.pinduoduo.sensitive_api.e.b.d()) {
            Logger.logE("SAPDD", "intercept query album,type:" + q, "0");
            return null;
        }
        return contentResolver.query(uri, strArr, str, strArr2, str2);
    }

    public static Cursor b(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal, String str3) {
        if (!com.xunmeng.pinduoduo.sensitive_api.e.b.i()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Nt", "0");
            return null;
        }
        int q = q(uri, "query", str3);
        if ((q == 1 || q == 2 || q == 4) && !com.xunmeng.pinduoduo.sensitive_api.e.b.d()) {
            Logger.logE("SAPDD", "intercept query album,type:" + q, "0");
            return null;
        }
        return contentResolver.query(uri, strArr, str, strArr2, str2, cancellationSignal);
    }

    public static Cursor c(ContentResolver contentResolver, Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal, String str) {
        if (!com.xunmeng.pinduoduo.sensitive_api.e.b.i()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Nt", "0");
            return null;
        }
        int q = q(uri, "query", str);
        if ((q == 1 || q == 2 || q == 4) && !com.xunmeng.pinduoduo.sensitive_api.e.b.d()) {
            Logger.logE("SAPDD", "intercept query album,type:" + q, "0");
            return null;
        }
        return contentResolver.query(uri, strArr, bundle, cancellationSignal);
    }

    private static void n() {
    }
}
