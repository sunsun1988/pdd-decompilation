package com.xunmeng.pinduoduo.permission.b;

import android.app.Activity;
import android.content.Context;
import android.hardware.Camera;
import android.media.AudioRecord;
import android.os.Build;
import android.support.v4.app.s;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.permission.b.a.g;
import com.xunmeng.pinduoduo.permission.b.a.i;
import com.xunmeng.pinduoduo.permission.b.a.k;
import java.util.Collections;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    private static volatile a o;

    public static boolean c(Activity activity) {
        if (activity == null) {
            return false;
        }
        if (com.aimi.android.common.build.a.v >= 33 && Build.VERSION.SDK_INT >= 33 && com.xunmeng.pinduoduo.permission.a.a.b()) {
            return true;
        }
        return !j(activity, "android.permission.WRITE_EXTERNAL_STORAGE");
    }

    public static boolean d(Context context) {
        if (context == null) {
            return false;
        }
        if (com.aimi.android.common.build.a.v >= 33 && Build.VERSION.SDK_INT >= 33 && com.xunmeng.pinduoduo.permission.a.a.b()) {
            return true;
        }
        return !k(context, "android.permission.WRITE_EXTERNAL_STORAGE");
    }

    public static boolean e(Activity activity) {
        if (activity == null) {
            return false;
        }
        return !j(activity, "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION");
    }

    public static boolean g(Activity activity) {
        if (activity == null) {
            return false;
        }
        return !j(activity, "android.permission.READ_PHONE_STATE");
    }

    public static boolean h(Context context) {
        return context != null && p().k(context) == 1;
    }

    public static boolean i(Context context) {
        return context != null && p().l(context) == 1;
    }

    @Deprecated
    public static boolean a() {
        try {
            Camera.open().release();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074kI", "0");
            return true;
        } catch (RuntimeException unused) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074kK", "0");
            return false;
        }
    }

    @Deprecated
    public static boolean b() {
        int minBufferSize = AudioRecord.getMinBufferSize(44100, 16, 2);
        AudioRecord audioRecord = null;
        try {
            try {
                try {
                    AudioRecord audioRecord2 = new AudioRecord(1, 44100, 16, 2, minBufferSize);
                    try {
                        com.xunmeng.pinduoduo.sensitive_api_impl.l.a.a(audioRecord2, "com.xunmeng.pinduoduo.permission.checker.PermissionCheckHelper");
                        if (audioRecord2.getRecordingState() != 3) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00074li", "0");
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00074lh", "0");
                            com.xunmeng.pinduoduo.sensitive_api_impl.l.a.c(audioRecord2, "com.xunmeng.pinduoduo.permission.checker.PermissionCheckHelper");
                            return false;
                        } else if (audioRecord2.read(new byte[minBufferSize], 0, minBufferSize) <= 0) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00074lH", "0");
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00074lh", "0");
                            com.xunmeng.pinduoduo.sensitive_api_impl.l.a.c(audioRecord2, "com.xunmeng.pinduoduo.permission.checker.PermissionCheckHelper");
                            return false;
                        } else {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00074me", "0");
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00074lh", "0");
                            com.xunmeng.pinduoduo.sensitive_api_impl.l.a.c(audioRecord2, "com.xunmeng.pinduoduo.permission.checker.PermissionCheckHelper");
                            return true;
                        }
                    } catch (Exception e) {
                        e = e;
                        audioRecord = audioRecord2;
                        Logger.e("PermissionCheckHelper", e);
                        if (audioRecord != null) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00074lh", "0");
                            com.xunmeng.pinduoduo.sensitive_api_impl.l.a.c(audioRecord, "com.xunmeng.pinduoduo.permission.checker.PermissionCheckHelper");
                        }
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        audioRecord = audioRecord2;
                        if (audioRecord != null) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00074lh", "0");
                            com.xunmeng.pinduoduo.sensitive_api_impl.l.a.c(audioRecord, "com.xunmeng.pinduoduo.permission.checker.PermissionCheckHelper");
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (SecurityException unused) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074lf", "0");
            return false;
        }
    }

    public static boolean f(Context context) {
        boolean z;
        if (Build.VERSION.SDK_INT < 33) {
            z = true;
        } else {
            z = false;
        }
        try {
            return s.a(context).d();
        } catch (Throwable th) {
            Logger.e("PermissionCheckHelper", th);
            return z;
        }
    }

    public static boolean j(Activity activity, String... strArr) {
        if (strArr != null && strArr.length != 0) {
            if (activity == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00074nr", "0");
                return false;
            } else if (com.xunmeng.pinduoduo.e.e.a("ab_permission_using_context", false, true)) {
                return k(activity.getApplicationContext(), strArr);
            } else {
                if (Build.VERSION.SDK_INT >= 23) {
                    for (String str : strArr) {
                        if (!TextUtils.isEmpty(str) && com.xunmeng.pinduoduo.aop_defensor.d.g(activity, str) != 0) {
                            Logger.logI("PermissionCheckHelper", str + ": denied, need to request", "0");
                            return true;
                        }
                    }
                } else {
                    for (String str2 : strArr) {
                        char c = 65535;
                        switch (l.i(str2)) {
                            case -406040016:
                                if (l.R(str2, "android.permission.READ_EXTERNAL_STORAGE")) {
                                    c = 2;
                                    break;
                                }
                                break;
                            case 463403621:
                                if (l.R(str2, "android.permission.CAMERA")) {
                                    c = 0;
                                    break;
                                }
                                break;
                            case 1365911975:
                                if (l.R(str2, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                                    c = 3;
                                    break;
                                }
                                break;
                            case 1831139720:
                                if (l.R(str2, "android.permission.RECORD_AUDIO")) {
                                    c = 1;
                                    break;
                                }
                                break;
                        }
                        if (c != 0) {
                            if (c != 1) {
                                if (c != 2 && c != 3) {
                                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074nt", "0");
                                }
                                return false;
                            } else if (!b()) {
                                return true;
                            }
                        } else if (!a()) {
                            return true;
                        }
                    }
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074nt", "0");
                return false;
            }
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00074nq", "0");
        return false;
    }

    public static boolean k(Context context, String... strArr) {
        if (strArr != null && strArr.length != 0) {
            if (context == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00074o5", "0");
                return false;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                for (String str : strArr) {
                    if (com.xunmeng.pinduoduo.aop_defensor.d.g(context, str) != 0) {
                        Logger.logI("PermissionCheckHelper", str + ": denied, need to request", "0");
                        return true;
                    }
                }
            } else {
                for (String str2 : strArr) {
                    char c = 65535;
                    switch (l.i(str2)) {
                        case -406040016:
                            if (l.R(str2, "android.permission.READ_EXTERNAL_STORAGE")) {
                                c = 2;
                                break;
                            }
                            break;
                        case 463403621:
                            if (l.R(str2, "android.permission.CAMERA")) {
                                c = 0;
                                break;
                            }
                            break;
                        case 1365911975:
                            if (l.R(str2, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                                c = 3;
                                break;
                            }
                            break;
                        case 1831139720:
                            if (l.R(str2, "android.permission.RECORD_AUDIO")) {
                                c = 1;
                                break;
                            }
                            break;
                    }
                    if (c != 0) {
                        if (c != 1) {
                            if (c != 2 && c != 3) {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00074nt", "0");
                            }
                            return false;
                        } else if (!b()) {
                            return true;
                        }
                    } else if (!a()) {
                        return true;
                    }
                }
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074nt", "0");
            return false;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00074nq", "0");
        return false;
    }

    private static a p() {
        if (o != null) {
            return o;
        }
        try {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074oA", "0");
            if (RomOsUtil.a()) {
                o = new com.xunmeng.pinduoduo.permission.b.a.c();
            } else if (RomOsUtil.d()) {
                o = new com.xunmeng.pinduoduo.permission.b.a.a();
            } else if (RomOsUtil.c()) {
                o = new g();
            } else if (RomOsUtil.b()) {
                o = new i();
            } else if (RomOsUtil.e()) {
                o = new com.xunmeng.pinduoduo.permission.b.a.e();
            } else if ("samsung".equalsIgnoreCase(Build.MANUFACTURER)) {
                o = new k();
            } else {
                o = new com.xunmeng.pinduoduo.permission.b.a.l();
            }
            return o;
        } catch (Exception e) {
            Logger.e("PermissionCheckHelper", "getPermissionChecker: " + l.s(e), e);
            throw e;
        }
    }

    public static Map<String, Integer> l(Context context) {
        a p = p();
        if (p == null) {
            return Collections.emptyMap();
        }
        return p.m(context);
    }

    public static Map<String, Integer> m(Context context, String str) {
        a p = p();
        if (p == null) {
            return Collections.emptyMap();
        }
        return p.n(context, str);
    }

    public static boolean n(Context context, String str) {
        a p;
        if (TextUtils.isEmpty(str) || (p = p()) == null) {
            return false;
        }
        char c = 65535;
        switch (l.i(str)) {
            case -1819792435:
                if (l.R(str, "AUTO_STARTUP")) {
                    c = 0;
                    break;
                }
                break;
            case -1382453013:
                if (l.R(str, "NOTIFICATION")) {
                    c = '\b';
                    break;
                }
                break;
            case -373305296:
                if (l.R(str, "OVERLAY")) {
                    c = 3;
                    break;
                }
                break;
            case -250824830:
                if (l.R(str, "RUN_BACKGROUND")) {
                    c = 2;
                    break;
                }
                break;
            case 22403397:
                if (l.R(str, "COARSE_LOCATION")) {
                    c = 6;
                    break;
                }
                break;
            case 401402221:
                if (l.R(str, "SHOW_WHEN_LOCKED")) {
                    c = 4;
                    break;
                }
                break;
            case 1146135706:
                if (l.R(str, "FINE_LOCATION")) {
                    c = 7;
                    break;
                }
                break;
            case 1156111773:
                if (l.R(str, "BACKGROUND_START_ACTIVITY")) {
                    c = 5;
                    break;
                }
                break;
            case 1300159803:
                if (l.R(str, "BRING_UP_OTHER_APP")) {
                    c = 1;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                if (p.a(context) != 1) {
                    return false;
                }
                return true;
            case 1:
                if (p.b(context) != 1) {
                    return false;
                }
                return true;
            case 2:
                if (p.c(context) != 1) {
                    return false;
                }
                return true;
            case 3:
                if (p.d(context) != 1) {
                    return false;
                }
                return true;
            case 4:
                if (p.e(context) != 1) {
                    return false;
                }
                return true;
            case 5:
                if (p.f(context) != 1) {
                    return false;
                }
                return true;
            case 6:
                if (p.h(context) != 1) {
                    return false;
                }
                return true;
            case 7:
                if (p.g(context) != 1) {
                    return false;
                }
                return true;
            case '\b':
                if (p.i(context) != 1) {
                    return false;
                }
                return true;
            default:
                return false;
        }
    }
}
