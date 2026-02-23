package com.xunmeng.pinduoduo.service_hook;

import android.app.PddActivityThread;
import android.os.Build;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotRomOsUtil;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.basekit.util.o;
import com.xunmeng.pinduoduo.permission.PmmCheckPermission;
import java.util.Arrays;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e {
    private static Boolean g;

    public static boolean a() {
        String str = Build.MANUFACTURER;
        int i = Build.VERSION.SDK_INT;
        List asList = Arrays.asList("OPPO A59s");
        if (((l.S("vivo", str) || l.S("bbk", str)) && i < 26) || ((l.S("oppo", str) && i == 23) || ((l.S("huawei", str) && i < 23) || l.S("smartisan", str) || asList.contains(o.a(Build.MODEL)) || h(i, str)))) {
            return true;
        }
        return false;
    }

    public static boolean b() {
        String str = Build.MANUFACTURER;
        int i = Build.VERSION.SDK_INT;
        if ((!l.S("vivo", str) && !l.S("bbk", str)) || (Build.VERSION.SDK_INT != 24 && i != 25)) {
            return false;
        }
        return true;
    }

    public static boolean c() {
        String str = Build.MANUFACTURER;
        int i = Build.VERSION.SDK_INT;
        if ((i == 29 || i == 30) && l.S(BotRomOsUtil.ROM_OPPO, str) && com.xunmeng.pinduoduo.e.e.a("ab_intercept_oppo_getdeviceid_5510", false, true)) {
            return true;
        }
        return false;
    }

    public static boolean e() {
        boolean z;
        if (g == null) {
            int i = Build.VERSION.SDK_INT;
            if ((i < 28 || (!RomOsUtil.a() && !RomOsUtil.u())) && ((i < 29 || !RomOsUtil.e()) && !f() && ((i < 31 || !RomOsUtil.c()) && (i < 33 || !RomOsUtil.h())))) {
                z = false;
            } else {
                z = true;
            }
            g = Boolean.valueOf(z);
        }
        return p.g(g);
    }

    private static boolean h(int i, String str) {
        if (i < 24 && (l.S("meizu", str) || com.xunmeng.pinduoduo.basekit.util.i.f8802a)) {
            return true;
        }
        return false;
    }

    public static boolean d() {
        if (PmmCheckPermission.checkSelfPermissionPmm(PddActivityThread.getApplication(), "android.permission.READ_PHONE_STATE", "com.xunmeng.pinduoduo.service_hook.d_1", "e") == 0) {
            return true;
        }
        return false;
    }

    static boolean f() {
        String t;
        String[] k;
        if (!RomOsUtil.b() || (t = RomOsUtil.t()) == null || (k = l.k(l.l(t), "\\.")) == null || k.length <= 0 || com.xunmeng.pinduoduo.basekit.commonutil.b.a(k[0]) < 13) {
            return false;
        }
        return true;
    }
}
