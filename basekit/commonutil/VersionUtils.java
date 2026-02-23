package com.xunmeng.pinduoduo.basekit.commonutil;

import android.content.Context;
import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class VersionUtils {
    public static boolean needUpgrade(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        String versionName = getVersionName(context);
        if (TextUtils.isEmpty(versionName)) {
            return false;
        }
        try {
            String[] split = str.split("\\.");
            String[] split2 = versionName.split("\\.");
            int length = split.length;
            int length2 = split2.length;
            for (int i = 0; i < Math.min(length2, length); i++) {
                int a2 = b.a(split[i]);
                int a3 = b.a(split2[i]);
                if (a2 > a3) {
                    return true;
                }
                if (a2 < a3) {
                    return false;
                }
            }
            if (length > length2) {
                while (length2 < length) {
                    if (b.a(split[length2]) != 0) {
                        return true;
                    }
                    length2++;
                }
                return false;
            } else if (length != length2 || b.a(split[length - 1]) <= b.a(split2[length2 - 1])) {
                return false;
            } else {
                return true;
            }
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean versionCompare(String str, String str2) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || TextUtils.equals(str2, str)) {
            return false;
        }
        try {
            String[] split = str2.split("\\.");
            String[] split2 = str.split("\\.");
            int length = split.length;
            int length2 = split2.length;
            for (int i = 0; i < Math.min(length2, length); i++) {
                int a2 = b.a(split[i]);
                int a3 = b.a(split2[i]);
                if (a2 > a3) {
                    return true;
                }
                if (a2 < a3) {
                    return false;
                }
            }
            if (length > length2) {
                while (length2 < length) {
                    if (b.a(split[length2]) != 0) {
                        return true;
                    }
                    length2++;
                }
                return false;
            } else if (length != length2 || b.a(split[length - 1]) <= b.a(split2[length2 - 1])) {
                return false;
            } else {
                return true;
            }
        } catch (Exception unused) {
            return false;
        }
    }

    public static int getManifestVersionCode() {
        return com.aimi.android.common.build.a.e;
    }

    public static String getManifestVersionName() {
        return com.aimi.android.common.build.a.f;
    }

    public static int getVersionCode() {
        return com.aimi.android.common.build.a.g;
    }

    public static String getVersionName() {
        return com.aimi.android.common.build.a.h;
    }

    public static long getVolantisNo() {
        return com.aimi.android.common.build.a.S;
    }

    @Deprecated
    public static int getVersionCode(Context context) {
        return com.aimi.android.common.build.a.g;
    }

    @Deprecated
    public static String getVersionName(Context context) {
        return com.aimi.android.common.build.a.h;
    }
}
