package com.xunmeng.pinduoduo.force_permission;

import android.os.Build;
import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static String b(String str, String str2) {
        String str3;
        if (com.aimi.android.common.build.a.q) {
            str3 = " app_type/lite";
        } else {
            str3 = com.pushsdk.a.d;
        }
        if (TextUtils.isEmpty(str)) {
            return " phh_android_version/" + str2 + " phh_android_channel/" + com.xunmeng.pinduoduo.basekit.a.b.b().c() + str3;
        }
        return " phh_android_version/" + str2 + " phh_android_build/" + str + " phh_android_channel/" + com.xunmeng.pinduoduo.basekit.a.b.b().c() + str3;
    }

    public static String a() {
        String str;
        String o = com.aimi.android.common.e.b.a().o();
        if (!TextUtils.isEmpty(o) && o.contains(com.aimi.android.common.build.a.o)) {
            return o;
        }
        if (com.aimi.android.common.build.a.p) {
            str = com.aimi.android.common.build.a.o + "_pdd_patch";
        } else {
            str = com.aimi.android.common.build.a.o;
        }
        return "android " + ("Mozilla/5.0 (Linux; Android " + Build.VERSION.RELEASE + "; " + Build.MODEL + " Build/" + Build.ID + ")") + " " + b(str, com.aimi.android.common.build.a.f);
    }
}
