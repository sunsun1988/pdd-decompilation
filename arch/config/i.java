package com.xunmeng.pinduoduo.arch.config;

import android.app.PddActivityThread;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.arch.config.bean.UpgradeEntity;
import com.xunmeng.pinduoduo.arch.config.exception.ErrorCode;
import com.xunmeng.pinduoduo.arch.config.exception.FrozenUpgradeException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class i {
    public static void c(int i, String str) {
        f(i, str, null, null);
    }

    public static void d(int i, String str, String str2) {
        f(i, str, str2, null);
    }

    public static void e(int i, String str, Map<String, String> map) {
        f(i, str, null, map);
    }

    public static void f(int i, String str, String str2, Map<String, String> map) {
        String str3;
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(i);
        if (str != null) {
            str3 = str;
        } else {
            str3 = com.pushsdk.a.d;
        }
        objArr[1] = str3;
        Logger.logE(com.pushsdk.a.d, "\u0005\u00072mc\u0005\u0007%s\u0005\u0007%s", "0", objArr);
        com.xunmeng.core.track.api.b c = ITracker.error().e(30504).d(i).c(PddActivityThread.getApplication());
        if (map == null) {
            map = Collections.emptyMap();
        }
        com.xunmeng.core.track.api.b g = c.g(map);
        if (!TextUtils.isEmpty(str)) {
            g.f(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            g.i(str2);
        }
        g.l();
    }

    public static void a(FrozenUpgradeException frozenUpgradeException, UpgradeEntity upgradeEntity) {
        Map<String, String> map;
        if (frozenUpgradeException.errorCode == ErrorCode.PatchFailure) {
            g(upgradeEntity, frozenUpgradeException.errMsg);
            return;
        }
        int i = frozenUpgradeException.errorCode.code;
        String str = frozenUpgradeException.errMsg;
        if (upgradeEntity != null) {
            map = upgradeEntity.toMap();
        } else {
            map = null;
        }
        f(i, str, null, map);
    }

    public static void b(String str, String str2, String str3) {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "eventType", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "newVersion", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "oldVersion", str3);
        int i = ErrorCode.MMKVStoreVerErr.code;
        e(i, str + " save mmkv version error", hashMap);
    }

    private static void g(UpgradeEntity upgradeEntity, String str) {
        String str2;
        StringBuilder sb = new StringBuilder();
        sb.append("Diff fail. ");
        if (str != null) {
            str2 = str;
        } else {
            str2 = com.pushsdk.a.d;
        }
        sb.append(str2);
        Logger.logE("PinRC.MReporter", sb.toString(), "0");
        j b = com.xunmeng.pinduoduo.arch.config.internal.d.b();
        String e = com.xunmeng.pinduoduo.arch.foundation.c.c().e().e();
        if (TextUtils.isEmpty(b.f("KEY_IGNORE_FIRST_DIFF_FAIL_" + e, null))) {
            Logger.logI("PinRC.MReporter", "Ignore first diff fail for " + e, "0");
            b.e("KEY_IGNORE_FIRST_DIFF_FAIL_" + e, "true");
            return;
        }
        f(ErrorCode.PatchFailure.code, str, null, upgradeEntity.toMap());
    }
}
