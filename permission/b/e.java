package com.xunmeng.pinduoduo.permission.b;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class e implements b {
    @Override // com.xunmeng.pinduoduo.permission.b.b
    public Map<String, Integer> a(Context context) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        l.I(linkedHashMap, "development_settings_show", Integer.valueOf(b(context)));
        l.I(linkedHashMap, "development_settings_enabled", Integer.valueOf(c(context)));
        l.I(linkedHashMap, "adb_enabled", Integer.valueOf(d(context)));
        return linkedHashMap;
    }

    public int c(Context context) {
        if (Build.VERSION.SDK_INT < 17) {
            return 3;
        }
        if (Settings.Global.getInt(com.xunmeng.pinduoduo.sa.e.c.a(context, "com.xunmeng.pinduoduo.permission.checker.b_0"), "development_settings_enabled") != 1) {
            return 2;
        }
        return 1;
    }

    public int d(Context context) {
        if (Build.VERSION.SDK_INT < 17) {
            return 3;
        }
        if (Settings.Global.getInt(com.xunmeng.pinduoduo.sa.e.c.a(context, "com.xunmeng.pinduoduo.permission.checker.b_0"), "adb_enabled") != 1) {
            return 2;
        }
        return 1;
    }

    public int b(Context context) {
        return c(context);
    }
}
