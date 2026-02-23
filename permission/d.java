package com.xunmeng.pinduoduo.permission;

import android.content.Context;
import android.os.Build;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.permission.PermissionManager;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(Context context, String str) {
        if (Build.VERSION.SDK_INT < 23) {
            return true;
        }
        if (com.aimi.android.common.build.a.v >= 33) {
            return f(context, str);
        }
        return !PermissionManager.needRequestPermission(context, "android.permission.READ_EXTERNAL_STORAGE");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(PermissionManager.CallBack callBack, PermissionManager.b bVar, boolean z, String str) {
        c(com.pushsdk.a.d, com.pushsdk.a.d, com.pushsdk.a.d, callBack, bVar, z, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(String str, String str2, String str3, PermissionManager.CallBack callBack, PermissionManager.b bVar, boolean z, String str4) {
        if (Build.VERSION.SDK_INT < 23) {
            i(callBack, true);
        }
        if (com.aimi.android.common.build.a.v >= 33) {
            g(str, str2, str3, callBack, bVar, z, str4);
        } else {
            PermissionManager.requestPermissions(str, str2, str3, null, callBack, bVar, 5, z, "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean d(Context context) {
        if (Build.VERSION.SDK_INT < 23) {
            return true;
        }
        if (com.aimi.android.common.build.a.v >= 33 && Build.VERSION.SDK_INT >= 33 && com.xunmeng.pinduoduo.permission.a.a.b()) {
            return true;
        }
        return !PermissionManager.needRequestPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void e(PermissionManager.CallBack callBack) {
        if (Build.VERSION.SDK_INT < 23) {
            i(callBack, true);
        }
        if (com.aimi.android.common.build.a.v >= 33) {
            h(callBack);
        } else {
            PermissionManager.requestPermissions(callBack, 5, "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
        }
    }

    private static boolean f(Context context, String str) {
        boolean needRequestPermission;
        if (Build.VERSION.SDK_INT < 33) {
            needRequestPermission = PermissionManager.needRequestPermission(context, "android.permission.READ_EXTERNAL_STORAGE");
        } else {
            char c = 65535;
            int i = l.i(str);
            if (i != -1134679304) {
                if (i != 1790995779) {
                    if (i == 1908706890 && l.R(str, "xunmeng.permission.READ_EXTERNAL_IMAGES_AND_VIDEO")) {
                        c = 0;
                    }
                } else if (l.R(str, "xunmeng.permission.READ_EXTERNAL_ALL")) {
                    c = 2;
                }
            } else if (l.R(str, "xunmeng.permission.READ_EXTERNAL_AUDIO")) {
                c = 1;
            }
            if (c != 0) {
                if (c != 1) {
                    if (c != 2) {
                        return false;
                    }
                    needRequestPermission = PermissionManager.needRequestPermission(context, "android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_AUDIO");
                } else {
                    needRequestPermission = PermissionManager.needRequestPermission(context, "android.permission.READ_MEDIA_AUDIO");
                }
            } else {
                needRequestPermission = PermissionManager.needRequestPermission(context, "android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO");
            }
        }
        return !needRequestPermission;
    }

    private static void g(String str, String str2, String str3, PermissionManager.CallBack callBack, PermissionManager.b bVar, boolean z, String str4) {
        if (Build.VERSION.SDK_INT < 33) {
            PermissionManager.requestPermissions(str, str2, str3, null, callBack, bVar, 5, z, "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
            return;
        }
        char c = 65535;
        int i = l.i(str4);
        if (i != -1134679304) {
            if (i != 1790995779) {
                if (i == 1908706890 && l.R(str4, "xunmeng.permission.READ_EXTERNAL_IMAGES_AND_VIDEO")) {
                    c = 0;
                }
            } else if (l.R(str4, "xunmeng.permission.READ_EXTERNAL_ALL")) {
                c = 2;
            }
        } else if (l.R(str4, "xunmeng.permission.READ_EXTERNAL_AUDIO")) {
            c = 1;
        }
        if (c != 0) {
            if (c != 1) {
                if (c == 2) {
                    PermissionManager.requestPermissions(str, str2, str3, null, callBack, bVar, 11, z, "android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_AUDIO");
                    return;
                }
                return;
            }
            PermissionManager.requestPermissions(str, str2, str3, null, callBack, bVar, 10, z, "android.permission.READ_MEDIA_AUDIO");
            return;
        }
        PermissionManager.requestPermissions(str, str2, str3, null, callBack, bVar, 9, z, "android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO");
    }

    private static void h(PermissionManager.CallBack callBack) {
        if (Build.VERSION.SDK_INT < 33) {
            PermissionManager.requestPermissions(callBack, 5, "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
        } else {
            PermissionManager.requestPermissions(callBack, 11, "android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_AUDIO");
        }
    }

    private static void i(PermissionManager.CallBack callBack, boolean z) {
        if (callBack != null) {
            if (z) {
                callBack.onSuccessCallBack();
            } else {
                callBack.onFailedCallBack();
            }
        }
    }
}
