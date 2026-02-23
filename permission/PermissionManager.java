package com.xunmeng.pinduoduo.permission;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.i;
import com.xunmeng.pinduoduo.basekit.util.o;
import com.xunmeng.pinduoduo.basekit.util.p;
import com.xunmeng.pinduoduo.permission.step.IPermissionStepCount;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public final class PermissionManager implements com.xunmeng.pinduoduo.device_compat.b.a {
    private static final Map<String, Boolean> PERMISSION_CACHE = new ConcurrentHashMap();
    public static com.android.efix.a efixTag;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface CallBack extends c {
        void onFailedCallBack();

        void onSuccessCallBack();
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static final class a implements CallBack {

        /* renamed from: a  reason: collision with root package name */
        public final CallBack f19039a;
        public final String b;

        @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
        public void onFailedCallBack() {
            CallBack callBack = this.f19039a;
            if (callBack != null) {
                callBack.onFailedCallBack();
            }
        }

        @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
        public void onSuccessCallBack() {
            CallBack callBack = this.f19039a;
            if (callBack != null) {
                callBack.onSuccessCallBack();
            }
        }

        private a(CallBack callBack, String str, int i) {
            this.f19039a = callBack;
            this.b = str;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface b extends c {
        void b(boolean z);
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface c {
    }

    @Deprecated
    public static boolean checkAudioPermission() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], null, efixTag, true, 10460);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return !com.xunmeng.pinduoduo.permission.b.c.k(NewBaseApplication.getContext(), "android.permission.RECORD_AUDIO");
    }

    public static boolean checkPhoneStatePermission(Activity activity) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{activity}, null, efixTag, true, 10488);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.permission.b.c.g(activity)) {
            return false;
        }
        android.support.v4.app.a.j(activity, new String[]{"android.permission.READ_PHONE_STATE"}, 1);
        return true;
    }

    public static void goPermissionSettings(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, null, efixTag, true, 10501).f1422a) {
            return;
        }
        goPermissionSettings(context, -1);
    }

    public static void goPermissionSettings(Context context, int i) {
        if (com.android.efix.d.c(new Object[]{context, new Integer(i)}, null, efixTag, true, 10503).f1422a) {
            return;
        }
        e.b().e(null, i);
    }

    public static boolean hasAlbumStoragePermission(Context context) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{context}, null, efixTag, true, 10461);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.permission.b.c.h(context);
    }

    @Deprecated
    public static boolean hasCameraPermission() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], null, efixTag, true, 10458);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return !com.xunmeng.pinduoduo.permission.b.c.k(NewBaseApplication.getContext(), "android.permission.CAMERA");
    }

    public static boolean hasExternalStoragePermission(Activity activity) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{activity}, null, efixTag, true, 10464);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.permission.b.c.c(activity);
    }

    public static boolean hasExternalStoragePermission(Context context) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{context}, null, efixTag, true, 10466);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.permission.b.c.d(context);
    }

    public static boolean hasLocationPermission(Activity activity) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{activity}, null, efixTag, true, 10468);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.permission.b.c.e(activity);
    }

    public static boolean hasNotificationPermission(Context context) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{context}, null, efixTag, true, 10469);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.permission.b.c.f(context);
    }

    public static boolean hasReadStoragePermission(Context context, String str) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{context, str}, null, efixTag, true, 10471);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return d.a(context, str);
    }

    public static boolean hasSocialAppStoragePermission(Context context) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{context}, null, efixTag, true, 10462);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.permission.b.c.i(context);
    }

    public static boolean hasWriteStoragePermission(Context context) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{context}, null, efixTag, true, 10486);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return d.d(context);
    }

    public static boolean isAutoRequestPhonePermissionDialogDevice() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], null, efixTag, true, 10550);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        String str = Build.MANUFACTURER;
        return (l.S("vivo", str) || l.S("bbk", str)) && (Build.VERSION.SDK_INT == 24 || Build.VERSION.SDK_INT == 25);
    }

    public static boolean isUnknownLocationPermissionDevice() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], null, efixTag, true, 10549);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        String str = Build.MANUFACTURER;
        int i = Build.VERSION.SDK_INT;
        return ((l.S("vivo", str) || l.S("bbk", str)) && i < 26) || (l.S("oppo", str) && i == 23) || ((l.S("huawei", str) && i < 23) || ((i.f8802a && i < 24) || ((i.f8802a && i == 25 && TextUtils.equals(Build.MODEL, "MP1602")) || l.S("smartisan", str) || Arrays.asList("OPPO A59s").contains(o.a(Build.MODEL)))));
    }

    public static boolean needRequestPermission(Activity activity, String... strArr) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{activity, strArr}, null, efixTag, true, 10490);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.permission.b.c.j(activity, strArr);
    }

    public static boolean needRequestPermission(Context context, String... strArr) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{context, strArr}, null, efixTag, true, 10491);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.permission.b.c.k(context, strArr);
    }

    public static void requestNotificationPermission(Context context, CallBack callBack) {
        if (com.android.efix.d.c(new Object[]{context, callBack}, null, efixTag, true, 10470).f1422a) {
            return;
        }
        if (hasNotificationPermission(context)) {
            if (callBack != null) {
                callBack.onSuccessCallBack();
            }
        } else if (com.aimi.android.common.build.a.v >= 33 && Build.VERSION.SDK_INT >= 33) {
            requestPermissions(callBack, 7, "android.permission.POST_NOTIFICATIONS");
        } else {
            p.b(context);
        }
    }

    public static void requestPermissions(CallBack callBack, int i, boolean z, String... strArr) {
        if (com.android.efix.d.c(new Object[]{callBack, new Integer(i), new Byte(z ? (byte) 1 : (byte) 0), strArr}, null, efixTag, true, 10505).f1422a) {
            return;
        }
        requestPermissions(com.pushsdk.a.d, com.pushsdk.a.d, com.pushsdk.a.d, null, callBack, null, i, z, strArr);
    }

    public static void requestPermissions(CallBack callBack, int i, String... strArr) {
        if (com.android.efix.d.c(new Object[]{callBack, new Integer(i), strArr}, null, efixTag, true, 10532).f1422a) {
            return;
        }
        requestPermissions(com.pushsdk.a.d, com.pushsdk.a.d, com.pushsdk.a.d, null, callBack, null, i, true, strArr);
    }

    public static void requestPermissions(CallBack callBack, b bVar, int i, boolean z, String... strArr) {
        if (com.android.efix.d.c(new Object[]{callBack, bVar, new Integer(i), new Byte(z ? (byte) 1 : (byte) 0), strArr}, null, efixTag, true, 10508).f1422a) {
            return;
        }
        requestPermissions(com.pushsdk.a.d, com.pushsdk.a.d, com.pushsdk.a.d, null, callBack, bVar, i, z, strArr);
    }

    public static void requestPermissions(CallBack callBack, b bVar, int i, String... strArr) {
        if (com.android.efix.d.c(new Object[]{callBack, bVar, new Integer(i), strArr}, null, efixTag, true, 10536).f1422a) {
            return;
        }
        requestPermissions(com.pushsdk.a.d, com.pushsdk.a.d, com.pushsdk.a.d, null, callBack, bVar, i, true, strArr);
    }

    public static void requestPermissions(String str, CallBack callBack, int i, boolean z, String... strArr) {
        if (com.android.efix.d.c(new Object[]{str, callBack, new Integer(i), new Byte(z ? (byte) 1 : (byte) 0), strArr}, null, efixTag, true, 10517).f1422a) {
            return;
        }
        requestPermissions(str, com.pushsdk.a.d, com.pushsdk.a.d, null, callBack, null, i, z, strArr);
    }

    public static void requestPermissions(String str, String str2, String str3, CallBack callBack, int i, boolean z, String... strArr) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3, callBack, new Integer(i), new Byte(z ? (byte) 1 : (byte) 0), strArr}, null, efixTag, true, 10519).f1422a) {
            return;
        }
        requestPermissions(str, str2, str3, null, callBack, null, i, z, strArr);
    }

    public static void requestPermissions(String str, Map<String, String> map, CallBack callBack, int i, boolean z, String... strArr) {
        if (com.android.efix.d.c(new Object[]{str, map, callBack, new Integer(i), new Byte(z ? (byte) 1 : (byte) 0), strArr}, null, efixTag, true, 10521).f1422a) {
            return;
        }
        requestPermissions(str, com.pushsdk.a.d, com.pushsdk.a.d, map, callBack, null, i, z, strArr);
    }

    public static void requestPermissions(Map<String, String> map, CallBack callBack, int i, String... strArr) {
        if (com.android.efix.d.c(new Object[]{map, callBack, new Integer(i), strArr}, null, efixTag, true, 10531).f1422a) {
            return;
        }
        requestPermissions(com.pushsdk.a.d, com.pushsdk.a.d, com.pushsdk.a.d, map, callBack, null, i, true, strArr);
    }

    public static void requestPermissionsOrigin(Activity activity, String[] strArr, int i) {
        if (com.android.efix.d.c(new Object[]{activity, strArr, new Integer(i)}, null, efixTag, true, 10538).f1422a) {
            return;
        }
        try {
            android.support.v4.app.a.j(activity, strArr, i);
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.crash.core.a.l().E(th, "handled", null);
        }
    }

    public static void requestPermissionsWithScene(CallBack callBack, int i, Activity activity, String str, String... strArr) {
        if (com.android.efix.d.c(new Object[]{callBack, new Integer(i), activity, str, strArr}, null, efixTag, true, 10534).f1422a) {
            return;
        }
        if (activity == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074kV", "0");
            requestPermissions(callBack, i, strArr);
            return;
        }
        requestPermissions(new a(callBack, str, 0), i, strArr);
    }

    public static void requestPermissionsWithScene(CallBack callBack, b bVar, int i, boolean z, Activity activity, String str, String... strArr) {
        if (com.android.efix.d.c(new Object[]{callBack, bVar, new Integer(i), new Byte(z ? (byte) 1 : (byte) 0), activity, str, strArr}, null, efixTag, true, 10510).f1422a) {
            return;
        }
        if (activity == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074kV", "0");
            requestPermissions(callBack, bVar, i, z, strArr);
            return;
        }
        requestPermissions(new a(callBack, str, 0), bVar, i, z, strArr);
    }

    public static void requestReadStoragePermission(CallBack callBack, b bVar, boolean z, String str) {
        if (com.android.efix.d.c(new Object[]{callBack, bVar, new Byte(z ? (byte) 1 : (byte) 0), str}, null, efixTag, true, 10474).f1422a) {
            return;
        }
        d.b(callBack, bVar, z, str);
    }

    public static void requestReadStoragePermission(CallBack callBack, String str) {
        if (com.android.efix.d.c(new Object[]{callBack, str}, null, efixTag, true, 10472).f1422a) {
            return;
        }
        d.b(callBack, null, true, str);
    }

    public static void requestReadStoragePermission(String str, String str2, String str3, CallBack callBack, b bVar, boolean z, String str4) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3, callBack, bVar, new Byte(z ? (byte) 1 : (byte) 0), str4}, null, efixTag, true, 10478).f1422a) {
            return;
        }
        d.c(str, str2, str3, callBack, bVar, z, str4);
    }

    public static void requestReadStoragePermission(String str, String str2, String str3, CallBack callBack, String str4) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3, callBack, str4}, null, efixTag, true, 10476).f1422a) {
            return;
        }
        d.c(str, str2, str3, callBack, null, true, str4);
    }

    public static void requestReadStoragePermissionWithScene(CallBack callBack, b bVar, String str, String str2) {
        if (com.android.efix.d.c(new Object[]{callBack, bVar, str, str2}, null, efixTag, true, 10481).f1422a) {
            return;
        }
        d.b(new a(callBack, str2, 0), bVar, true, str);
    }

    public static void requestReadStoragePermissionWithScene(CallBack callBack, b bVar, String str, String str2, int i) {
        if (com.android.efix.d.c(new Object[]{callBack, bVar, str, str2, new Integer(i)}, null, efixTag, true, 10483).f1422a) {
            return;
        }
        d.b(new a(callBack, str2, i), bVar, true, str);
    }

    public static void requestReadStoragePermissionWithScene(CallBack callBack, b bVar, boolean z, String str, String str2, int i) {
        if (com.android.efix.d.c(new Object[]{callBack, bVar, new Byte(z ? (byte) 1 : (byte) 0), str, str2, new Integer(i)}, null, efixTag, true, 10484).f1422a) {
            return;
        }
        d.b(new a(callBack, str2, i), bVar, z, str);
    }

    public static void requestReadStoragePermissionWithScene(CallBack callBack, String str, String str2) {
        if (com.android.efix.d.c(new Object[]{callBack, str, str2}, null, efixTag, true, 10480).f1422a) {
            return;
        }
        d.b(new a(callBack, str2, 0), null, true, str);
    }

    public static void requestReadStoragePermissionWithScene(String str, CallBack callBack, Activity activity, String str2, String str3) {
        a aVar;
        if (com.android.efix.d.c(new Object[]{str, callBack, activity, str2, str3}, null, efixTag, true, 10479).f1422a) {
            return;
        }
        if (activity != null) {
            aVar = new a(callBack, str3, 0);
        } else {
            aVar = callBack;
        }
        d.c(str, com.pushsdk.a.d, com.pushsdk.a.d, aVar, null, true, str2);
    }

    public static void requestWriteStoragePermission(CallBack callBack) {
        if (com.android.efix.d.c(new Object[]{callBack}, null, efixTag, true, 10487).f1422a) {
            return;
        }
        d.e(callBack);
    }

    public static void settingPermission(Context context, String str) {
        if (com.android.efix.d.c(new Object[]{context, str}, null, efixTag, true, 10493).f1422a) {
            return;
        }
        settingPermission(context, str, com.pushsdk.a.d, com.pushsdk.a.d, com.pushsdk.a.d, null);
    }

    public static void settingPermission(Context context, String str, b bVar) {
        if (com.android.efix.d.c(new Object[]{context, str, bVar}, null, efixTag, true, 10496).f1422a) {
            return;
        }
        settingPermission(context, str, com.pushsdk.a.d, com.pushsdk.a.d, com.pushsdk.a.d, bVar);
    }

    public static void settingPermission(Context context, String str, String str2) {
        if (com.android.efix.d.c(new Object[]{context, str, str2}, null, efixTag, true, 10494).f1422a) {
            return;
        }
        settingPermission(context, str, str2, com.pushsdk.a.d, com.pushsdk.a.d, null);
    }

    public static void settingPermission(Context context, String str, String str2, b bVar) {
        if (com.android.efix.d.c(new Object[]{context, str, str2, bVar}, null, efixTag, true, 10497).f1422a) {
            return;
        }
        settingPermission(context, str, str2, com.pushsdk.a.d, com.pushsdk.a.d, bVar);
    }

    public static void settingPermission(Context context, String str, String str2, String str3, String str4, b bVar) {
        if (com.android.efix.d.c(new Object[]{context, str, str2, str3, str4, bVar}, null, efixTag, true, 10499).f1422a) {
            return;
        }
        e.b().f(context, str, str2, str3, str4, bVar);
    }

    public static void trackPermissionResult(Activity activity, String str, int i) {
        if (com.android.efix.d.c(new Object[]{activity, str, new Integer(i)}, null, efixTag, true, 10546).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.permission.a.d.c(activity, str, i);
    }

    public static String updateContactPermission(boolean z, boolean z2) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, null, efixTag, true, 10543);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return com.xunmeng.pinduoduo.permission.a.c.a(z, z2);
    }

    public static String updateLocPermission(boolean z, boolean z2) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, null, efixTag, true, 10545);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return com.xunmeng.pinduoduo.permission.a.c.c(z, z2);
    }

    public static String updateStgPermission(boolean z, boolean z2) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, null, efixTag, true, 10544);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return com.xunmeng.pinduoduo.permission.a.c.b(z, z2);
    }

    @Override // com.xunmeng.pinduoduo.device_compat.b.a
    public Map<String, Integer> getAllPermissionStatus(Context context) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{context}, this, efixTag, false, 10454);
        if (c2.f1422a) {
            return (Map) c2.b;
        }
        return com.xunmeng.pinduoduo.permission.b.c.l(context);
    }

    public Map<String, Integer> getAllPermissionStatus(Context context, String str) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{context, str}, this, efixTag, false, 10456);
        if (c2.f1422a) {
            return (Map) c2.b;
        }
        return com.xunmeng.pinduoduo.permission.b.c.m(context, str);
    }

    @Override // com.xunmeng.pinduoduo.device_compat.b.a
    public Map<String, Integer> getAllPermissionStatusWithStep(Context context, long j) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{context, new Long(j)}, this, efixTag, false, 10455);
        if (c2.f1422a) {
            return (Map) c2.b;
        }
        Map<String, Integer> l = com.xunmeng.pinduoduo.permission.b.c.l(context);
        JSONObject checkStepSync = ((IPermissionStepCount) Router.build("IStepCount").getModuleService(IPermissionStepCount.class)).checkStepSync(j);
        if (checkStepSync != null) {
            int optInt = checkStepSync.optInt("status");
            boolean optBoolean = checkStepSync.optBoolean("sdk_support");
            boolean optBoolean2 = checkStepSync.optBoolean("sensor_support");
            if (optBoolean) {
                if (optInt == 1) {
                    l.I(l, "step_permission", 1);
                } else if (optInt == 0) {
                    l.I(l, "step_permission", 2);
                } else {
                    Logger.logI("PermissionManager", "[getAllPermissionStatusWithStep] result is unknown status , " + optInt, "0");
                    l.I(l, "step_permission", 3);
                }
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074ko", "0");
                l.I(l, "step_permission", 3);
            }
            if (AbTest.instance().isFlowControl("ab_permission_sensor_6150", true)) {
                if (optBoolean2) {
                    l.I(l, "sensor_permission", 1);
                } else {
                    l.I(l, "sensor_permission", 2);
                }
            }
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074ks", "0");
            l.I(l, "step_permission", 3);
        }
        return l;
    }

    @Override // com.xunmeng.pinduoduo.device_compat.b.a
    public Map<String, Integer> getAllSettingStatus(Context context) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{context}, this, efixTag, false, 10457);
        if (c2.f1422a) {
            return (Map) c2.b;
        }
        return f.a(context);
    }

    public void goPermissionSettings(Context context, String str) {
        if (com.android.efix.d.c(new Object[]{context, str}, this, efixTag, false, 10453).f1422a) {
            return;
        }
        e.b().e(str, -1);
    }

    @Override // com.xunmeng.pinduoduo.device_compat.b.a
    public boolean hasPermission(Context context, String str) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{context, str}, this, efixTag, false, 10450);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        boolean n = com.xunmeng.pinduoduo.permission.b.c.n(context, str);
        Map<String, Boolean> map = PERMISSION_CACHE;
        if (map != null) {
            l.I(map, str, Boolean.valueOf(n));
        }
        return n;
    }

    public void hasPermissionAsync(final Context context, final String str, final com.xunmeng.pinduoduo.device_compat.b.b<String, Boolean> bVar) {
        if (com.android.efix.d.c(new Object[]{context, str, bVar}, this, efixTag, false, 10452).f1422a || bVar == null) {
            return;
        }
        ThreadPool.getInstance().computeTask(ThreadBiz.CS, "hasPermissionAsync", new Runnable(this, context, str, bVar) { // from class: com.xunmeng.pinduoduo.permission.c

            /* renamed from: a  reason: collision with root package name */
            private final PermissionManager f19044a;
            private final Context b;
            private final String c;
            private final com.xunmeng.pinduoduo.device_compat.b.b d;

            @Override // java.lang.Runnable
            public void run() {
                this.f19044a.lambda$hasPermissionAsync$0$PermissionManager(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19044a = this;
                this.b = context;
                this.c = str;
                this.d = bVar;
            }
        });
    }

    public boolean hasPermissionFromCache(Context context, String str) {
        Boolean bool;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{context, str}, this, efixTag, false, 10451);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        Map<String, Boolean> map = PERMISSION_CACHE;
        if (map != null && map.containsKey(str) && (bool = (Boolean) l.h(map, str)) != null) {
            return com.xunmeng.pinduoduo.aop_defensor.p.g(bool);
        }
        return hasPermission(context, str);
    }

    public static void requestPermissionsWithScene(CallBack callBack, b bVar, int i, boolean z, Activity activity, String str, int i2, String... strArr) {
        if (com.android.efix.d.c(new Object[]{callBack, bVar, new Integer(i), new Byte(z ? (byte) 1 : (byte) 0), activity, str, new Integer(i2), strArr}, null, efixTag, true, 10514).f1422a) {
            return;
        }
        if (activity == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074kV", "0");
            requestPermissions(callBack, bVar, i, z, strArr);
            return;
        }
        requestPermissions(new a(callBack, str, i2), bVar, i, z, strArr);
    }

    public static void requestPermissionsWithScene(String str, Map<String, String> map, CallBack callBack, int i, boolean z, Activity activity, String str2, String... strArr) {
        if (com.android.efix.d.c(new Object[]{str, map, callBack, new Integer(i), new Byte(z ? (byte) 1 : (byte) 0), activity, str2, strArr}, null, efixTag, true, 10526).f1422a) {
            return;
        }
        if (activity == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074kV", "0");
            requestPermissions(str, map, callBack, i, z, strArr);
            return;
        }
        requestPermissions(str, map, new a(callBack, str2, 0), i, z, strArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$hasPermissionAsync$0$PermissionManager(Context context, String str, com.xunmeng.pinduoduo.device_compat.b.b bVar) {
        bVar.a(str, Boolean.valueOf(hasPermission(context, str)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void requestPermissions(String str, String str2, String str3, Map<String, String> map, CallBack callBack, b bVar, int i, boolean z, String... strArr) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3, map, callBack, bVar, new Integer(i), new Byte(z ? (byte) 1 : (byte) 0), strArr}, null, efixTag, true, 10540).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.permission.request.c.c(str, str2, str3, map, callBack, bVar, i, z, strArr);
    }

    public static boolean isTargetSDKAboveAndroidM() {
        return true;
    }

    public static void init(boolean z) {
    }
}
