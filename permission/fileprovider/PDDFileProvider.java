package com.xunmeng.pinduoduo.permission.fileprovider;

import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.support.v4.content.FileProvider;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.e.e;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PDDFileProvider extends FileProvider {
    @Override // android.support.v4.content.FileProvider, android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        try {
            boolean b = b(uri);
            boolean c = c(uri);
            d("delete", uri, b);
            if (b && c) {
                return super.delete(uri, str, strArr);
            }
            return -1;
        } catch (Throwable th) {
            Logger.e("PDDFileProvider", th);
            return -1;
        }
    }

    @Override // android.support.v4.content.FileProvider, android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        try {
            boolean b = b(uri);
            d("insert", uri, b);
            if (b) {
                return super.insert(uri, contentValues);
            }
            return null;
        } catch (Throwable th) {
            Logger.e("PDDFileProvider", th);
            return null;
        }
    }

    @Override // android.support.v4.content.FileProvider, android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) throws FileNotFoundException {
        try {
            boolean b = b(uri);
            d("openFile", uri, b);
            if (b) {
                return super.openFile(uri, str);
            }
            return null;
        } catch (Throwable th) {
            Logger.e("PDDFileProvider", th);
            if (th instanceof FileNotFoundException) {
                throw th;
            }
            return null;
        }
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal) {
        try {
            if (TextUtils.isEmpty(uri.getEncodedPath())) {
                return null;
            }
            boolean b = b(uri);
            d("query", uri, b);
            if (b) {
                return super.query(uri, strArr, bundle, cancellationSignal);
            }
            return null;
        } catch (Throwable th) {
            Logger.e("PDDFileProvider", th);
            return null;
        }
    }

    @Override // android.support.v4.content.FileProvider, android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        try {
            if (TextUtils.isEmpty(uri.getEncodedPath())) {
                return null;
            }
            boolean b = b(uri);
            d("query2", uri, b);
            if (b) {
                return super.query(uri, strArr, str, strArr2, str2);
            }
            return null;
        } catch (Throwable th) {
            Logger.e("PDDFileProvider", th);
            return null;
        }
    }

    @Override // android.support.v4.content.FileProvider, android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        try {
            boolean b = b(uri);
            d("update", uri, b);
            if (b) {
                return super.update(uri, contentValues, str, strArr);
            }
            return -1;
        } catch (Throwable th) {
            Logger.e("PDDFileProvider", th);
            return -1;
        }
    }

    private static boolean b(Uri uri) {
        String encodedPath = uri.getEncodedPath();
        if (TextUtils.isEmpty(encodedPath)) {
            return false;
        }
        int indexOf = encodedPath.indexOf(47, 1);
        if (indexOf < 0) {
            return true;
        }
        String decode = Uri.decode(i.b(encodedPath, 1, indexOf));
        String decode2 = Uri.decode(i.a(encodedPath, indexOf + 1));
        try {
            if ("pdd_files".equals(decode)) {
                String canonicalPath = new File(decode2).getCanonicalPath();
                Logger.logD("PDDFileProvider", "checkUri: filePath : " + canonicalPath, "0");
                if (!canonicalPath.endsWith(".apk")) {
                    return false;
                }
                if (canonicalPath.substring(1).contains("/") && !canonicalPath.startsWith("/upgrade/")) {
                    return false;
                }
                return true;
            } else if ("pdd_root".equals(decode)) {
                String canonicalPath2 = new File(decode2).getCanonicalPath();
                Logger.logD("PDDFileProvider", "checkRootUri: tmp: " + canonicalPath2, "0");
                if (canonicalPath2.length() < 2 || !canonicalPath2.substring(1).startsWith("storage/")) {
                    return false;
                }
                return true;
            } else if (!"pdd_photo".equals(decode)) {
                return true;
            } else {
                String canonicalPath3 = new File(decode2).getCanonicalPath();
                if (!canonicalPath3.endsWith(".jpg") || canonicalPath3.substring(1).contains("/")) {
                    return false;
                }
                return true;
            }
        } catch (Exception e) {
            Logger.e("PDDFileProvider", e);
            return false;
        }
    }

    private static boolean c(Uri uri) {
        if (e.c("ab_permission_file_provider_delete_jump_6170", false)) {
            return true;
        }
        String encodedPath = uri.getEncodedPath();
        if (TextUtils.isEmpty(encodedPath)) {
            return false;
        }
        int indexOf = encodedPath.indexOf(47, 1);
        if (indexOf < 0) {
            return true;
        }
        try {
            return !new File(Uri.decode(i.a(encodedPath, indexOf + 1))).getCanonicalPath().endsWith(".jpg");
        } catch (Exception e) {
            Logger.e("PDDFileProvider", e);
            return false;
        }
    }

    private static void d(String str, Uri uri, boolean z) {
        if (!e.c("ab_permission_disable_file_provider_submit_6260", true) && !Uri.EMPTY.equals(uri)) {
            HashMap hashMap = new HashMap();
            l.K(hashMap, EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION, str);
            l.K(hashMap, "uri", uri.getEncodedPath());
            l.K(hashMap, "is_valid", Boolean.toString(b(uri)));
            l.K(hashMap, "root_is_valid", Boolean.toString(z));
            ITracker.PMMReport().customReport(new c.a().q(91266L).l(hashMap).n(hashMap).v());
        }
    }

    @Override // android.support.v4.content.FileProvider, android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        try {
            super.attachInfo(context, providerInfo);
        } catch (Throwable th) {
            Logger.e("PDDFileProvider", th);
        }
    }

    @Override // android.support.v4.content.FileProvider, android.content.ContentProvider
    public String getType(Uri uri) {
        try {
            return super.getType(uri);
        } catch (Throwable th) {
            Logger.e("PDDFileProvider", th);
            return com.pushsdk.a.d;
        }
    }

    @Override // android.support.v4.content.FileProvider, android.content.ContentProvider
    public boolean onCreate() {
        try {
            return super.onCreate();
        } catch (Throwable th) {
            Logger.e("PDDFileProvider", th);
            if (e.c("ab_permission_on_create_6320", true)) {
                return false;
            }
            return super.onCreate();
        }
    }
}
