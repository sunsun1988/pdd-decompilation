package com.xunmeng.pinduoduo.permission;

import android.app.Activity;
import android.app.PddActivityThread;
import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.permission.PmmRequestPermission;
import java.util.LinkedHashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PmmCheckPermission {
    private static final String TAG = "PmmCheckPermission";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        static void a(String str, String str2, String[] strArr) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074kp", "0");
            if (!com.xunmeng.pinduoduo.e.e.c("an_permission_check_pmm_report_6110", true)) {
                return;
            }
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                if (strArr != null && strArr.length > 0) {
                    for (String str3 : strArr) {
                        if (!TextUtils.isEmpty(str3)) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            l.I(linkedHashMap, "check_permission", str3);
                            l.I(linkedHashMap, "method_name", str2);
                            l.I(linkedHashMap, "caller", str);
                            l.I(linkedHashMap, "process", PddActivityThread.currentProcessName());
                            ITracker.PMMReport().customReport(new c.a().q(91111L).l(linkedHashMap).v());
                        }
                    }
                    return;
                }
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074kr", "0");
        }
    }

    @Deprecated
    public static boolean checkAudioPermissionPmm(String str, String str2) {
        a.a(str, str2, new String[]{"android.permission.RECORD_AUDIO"});
        return PermissionManager.checkAudioPermission();
    }

    public static boolean checkPhoneStatePermissionPmm(Activity activity, String str, String str2) {
        a.a(str, str2, new String[]{"android.permission.READ_PHONE_STATE"});
        if (!com.xunmeng.pinduoduo.permission.b.c.g(activity)) {
            PmmRequestPermission.a.a(str, str2, new String[]{"android.permission.READ_PHONE_STATE"});
        }
        return PermissionManager.checkPhoneStatePermission(activity);
    }

    public static int checkSelfPermissionPmm(Context context, String str, String str2, String str3) {
        a.a(str2, str3, new String[]{str});
        return com.xunmeng.pinduoduo.al.a.a(context, str);
    }

    public static boolean hasAlbumStoragePermissionPmm(Context context, String str, String str2) {
        a.a(str, str2, new String[]{"android.permission.READ_EXTERNAL_STORAGE"});
        return PermissionManager.hasAlbumStoragePermission(context);
    }

    @Deprecated
    public static boolean hasCameraPermissionPmm(String str, String str2) {
        a.a(str, str2, new String[]{"android.permission.CAMERA"});
        return PermissionManager.hasCameraPermission();
    }

    public static boolean hasExternalStoragePermissionPmm(Activity activity, String str, String str2) {
        a.a(str, str2, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"});
        return PermissionManager.hasExternalStoragePermission(activity);
    }

    public static boolean hasExternalStoragePermissionPmm(Context context, String str, String str2) {
        a.a(str, str2, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"});
        return PermissionManager.hasExternalStoragePermission(context);
    }

    public static boolean hasLocationPermissionPmm(Activity activity, String str, String str2) {
        a.a(str, str2, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
        return PermissionManager.hasLocationPermission(activity);
    }

    public static boolean hasSocialAppStoragePermissionPmm(Context context, String str, String str2) {
        a.a(str, str2, new String[]{"android.permission.READ_EXTERNAL_STORAGE"});
        return PermissionManager.hasSocialAppStoragePermission(context);
    }

    public static boolean needRequestPermissionPmm(Activity activity, String str, String str2, String... strArr) {
        a.a(str, str2, strArr);
        return com.xunmeng.pinduoduo.permission.b.c.j(activity, strArr);
    }

    public static boolean needRequestPermissionPmm(Context context, String str, String str2, String... strArr) {
        a.a(str, str2, strArr);
        return com.xunmeng.pinduoduo.permission.b.c.k(context, strArr);
    }
}
