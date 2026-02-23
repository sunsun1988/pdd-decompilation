package com.xunmeng.pinduoduo.arch.config.internal.util;

import android.os.Build;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8243a;

    public static Map<String, String> b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8243a, true, 20963);
        if (c.f1422a) {
            return (Map) c.b;
        }
        HashMap hashMap = new HashMap();
        String d = d();
        if (!TextUtils.isEmpty(d)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "secure_patch_version", d);
        }
        String c2 = c(RomOsUtil.k());
        if (!TextUtils.isEmpty(c2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "rom_os_version", c2);
        }
        String str = Build.MANUFACTURER;
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "manufacturer", str);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072oE\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", d, c2, str);
        return hashMap;
    }

    private static String c(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f8243a, true, 20964);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (!TextUtils.isEmpty(str) && !com.xunmeng.pinduoduo.aop_defensor.l.S("null", str)) {
            if (RomOsUtil.a() && str.startsWith("EmotionUI_")) {
                return "huawei/" + com.xunmeng.pinduoduo.aop_defensor.i.a(str, 10);
            } else if (RomOsUtil.d() && str.startsWith("V")) {
                return "oppo/" + com.xunmeng.pinduoduo.aop_defensor.i.a(str, 1);
            } else if (RomOsUtil.c()) {
                return "vivo/" + str;
            } else if (RomOsUtil.b() && str.startsWith("V")) {
                return "xiaomi/" + com.xunmeng.pinduoduo.aop_defensor.i.a(str, 1);
            } else {
                return str;
            }
        }
        return com.pushsdk.a.d;
    }

    private static String d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8243a, true, 20973);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            if (RomOsUtil.a()) {
                String b = com.xunmeng.pinduoduo.basekit.util.e.a().b("ro.huawei.build.version.security_patch");
                if (!TextUtils.isEmpty(b)) {
                    return b;
                }
            }
            return Build.VERSION.SECURITY_PATCH;
        }
        return com.pushsdk.a.d;
    }
}
