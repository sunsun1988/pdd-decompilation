package com.xunmeng.pinduoduo.basekit.util;

import android.content.Context;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class m {
    private static Long c;
    private static String d;

    public static long a() {
        if (c == null) {
            try {
                Context context = NewBaseApplication.getContext();
                c = Long.valueOf(com.xunmeng.pinduoduo.aop_defensor.d.a(context.getPackageManager(), context.getPackageName(), TDnsSourceType.kDSourceSession).firstInstallTime);
            } catch (Exception unused) {
                c = 0L;
            }
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.c(c);
    }

    public static String b() {
        if (d == null) {
            if (RomOsUtil.u()) {
                d = "HarmonyOS " + RomOsUtil.v();
            } else if (RomOsUtil.y()) {
                d = "MagicUI " + RomOsUtil.z();
            } else if (RomOsUtil.w()) {
                d = "OriginOS " + RomOsUtil.x();
            } else {
                d = com.pushsdk.a.d;
            }
        }
        return d;
    }
}
