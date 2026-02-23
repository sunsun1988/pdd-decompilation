package com.xunmeng.pinduoduo.faceantispoofing.b;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class m {
    public static String b() {
        return a() + File.separator + System.currentTimeMillis() + File.separator;
    }

    public static String c(String str) {
        return a() + File.separator + str;
    }

    public static String e(int i) {
        return "color_" + i + ".jpg";
    }

    public static File g(String str) {
        if (TextUtils.isEmpty(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073mF", "0");
            return null;
        }
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (parentFile == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073mR", "0");
                return null;
            }
            if (!parentFile.exists()) {
                boolean a2 = com.xunmeng.pinduoduo.app_storage.monitor.a.a(parentFile, "com.xunmeng.pinduoduo.faceantispoofing.b.f_1#c");
                Logger.logI("FaceAntiSpoofing.FileUtil", "mk parent dirs success: " + a2, "0");
            }
            if (!file.exists()) {
                boolean a3 = StorageApi.a(file, "com.xunmeng.pinduoduo.faceantispoofing.b.f_1");
                Logger.logI("FaceAntiSpoofing.FileUtil", "create file success: " + a3, "0");
                if (!a3) {
                    return null;
                }
                return file;
            }
            return file;
        } catch (Exception e) {
            Logger.logI("FaceAntiSpoofing.FileUtil", "e: " + com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
            return null;
        }
    }

    public static String a() {
        return com.xunmeng.pinduoduo.sensitive_api.storage.l.b(NewBaseApplication.getContext(), SceneType.FACE_ANTI_SPOOFING).toString();
    }

    public static String d(String str, int i) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.m(str) < com.xunmeng.pinduoduo.aop_defensor.l.m(a())) {
            return com.pushsdk.a.d;
        }
        String b = com.xunmeng.pinduoduo.aop_defensor.i.b(str, com.xunmeng.pinduoduo.aop_defensor.l.m(a()) + 1, com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 1);
        return b + "_color_" + i + ".jpg";
    }

    public static boolean f(String str) {
        if (TextUtils.isEmpty(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073mh", "0");
            return false;
        }
        try {
            File file = new File(str);
            if (!file.exists()) {
                return com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.faceantispoofing.b.f_1#b");
            }
            return true;
        } catch (Exception unused) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073mE", "0");
            return false;
        }
    }

    public static boolean h(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            File file = new File(str);
            if (!file.exists()) {
                return false;
            }
            return com.xunmeng.pinduoduo.sensitive_api.storage.l.d(file, "com.xunmeng.pinduoduo.faceantispoofing.utils");
        } catch (Exception e) {
            Logger.logE("FaceAntiSpoofing.FileUtil", "e: " + com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
            return false;
        }
    }
}
