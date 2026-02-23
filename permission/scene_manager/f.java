package com.xunmeng.pinduoduo.permission.scene_manager;

import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class f {

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static int f19056a = -999;
        public static int b = -998;
        public static int c = -1;
        public static int d = 1;
    }

    public static int a(com.xunmeng.pinduoduo.permission.scene_manager.a aVar) {
        Logger.logI("Pdd.ScenePermissionChecker", "hasPermission.PermissionCheckBuilder@%s subScene:%s ,permissions:%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(aVar)), aVar.g(), Arrays.toString(aVar.h()));
        if (aVar.h().length == 0 && !aVar.e()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074kS\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(aVar)));
            return a.f19056a;
        } else if (!d(aVar.h())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074l3\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(aVar)));
            return a.c;
        } else {
            Pair<Boolean, Integer> j = j(aVar.h());
            if (!com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) j.first)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074l4\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(aVar)));
                return com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) j.second);
            }
            String g = aVar.g();
            if (g == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074lp\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(aVar)));
                return a.b;
            } else if (!c(aVar.h(), g)) {
                Logger.logI("Pdd.ScenePermissionChecker", "hasPermission.PermissionCheckBuilder@%s permission:%s not matched scene:%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(aVar)), Arrays.asList(aVar.h()), g);
                return a.b;
            } else if (!i(aVar.h())) {
                Logger.logI("Pdd.ScenePermissionChecker", "hasPermission.PermissionCheckBuilder@%s not hit all permission:%s ab", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(aVar)), Arrays.asList(aVar.h()));
                return a.d;
            } else if (b(aVar.h(), g)) {
                Logger.logI("Pdd.ScenePermissionChecker", "hasPermission.PermissionCheckBuilder@%s permission:%s switch all granted", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(aVar)), Arrays.asList(aVar.h()));
                return a.d;
            } else {
                Logger.logI("Pdd.ScenePermissionChecker", "hasPermission.PermissionCheckBuilder@%s permission:%s switch not all granted", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(aVar)), Arrays.asList(aVar.h()));
                return a.c;
            }
        }
    }

    static boolean b(String[] strArr, String str) {
        for (String str2 : strArr) {
            String h = q.a().h(str2);
            if (h != null) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(q.a().n(h, str));
                boolean z = false;
                while (V.hasNext()) {
                    String str3 = (String) V.next();
                    if (str3 != null && t.f(h, str3)) {
                        z = true;
                    }
                }
                if (!z) {
                    return false;
                }
            }
        }
        return true;
    }

    static boolean c(String[] strArr, String str) {
        for (String str2 : strArr) {
            String h = q.a().h(str2);
            if (h == null || !q.a().e(str, h)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean f(String[] strArr) {
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str) && com.xunmeng.pinduoduo.aop_defensor.d.g(NewBaseApplication.getContext(), str) == 0) {
                return true;
            }
        }
        return false;
    }

    private static boolean i(String[] strArr) {
        for (String str : strArr) {
            if (!q.a().f(str)) {
                return false;
            }
        }
        return true;
    }

    private static Pair<Boolean, Integer> j(String[] strArr) {
        boolean z = true;
        boolean z2 = true;
        for (String str : strArr) {
            if (str != null && !TextUtils.isEmpty(str)) {
                if (!q.a().c(str) && z) {
                    z = false;
                }
                if (z && z2) {
                    z2 = false;
                }
            } else {
                return new Pair<>(false, Integer.valueOf(a.f19056a));
            }
        }
        if (z) {
            return new Pair<>(true, Integer.valueOf(a.d));
        }
        if (z2) {
            return new Pair<>(false, Integer.valueOf(a.d));
        }
        return new Pair<>(false, Integer.valueOf(a.f19056a));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean e(String[] strArr) {
        if (com.aimi.android.common.build.a.v < 31 || Build.VERSION.SDK_INT < 31 || !com.xunmeng.pinduoduo.permission.a.a.c() || strArr.length != 2) {
            return false;
        }
        boolean z = false;
        boolean z2 = false;
        for (String str : strArr) {
            if (TextUtils.equals(str, "android.permission.ACCESS_COARSE_LOCATION")) {
                z = true;
            }
            if (TextUtils.equals(str, "android.permission.ACCESS_FINE_LOCATION")) {
                z2 = true;
            }
        }
        if (!z || !z2) {
            return false;
        }
        return true;
    }

    static boolean g(String str) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("android.permission.POST_NOTIFICATIONS", str) && com.xunmeng.pinduoduo.permission.b.c.f(NewBaseApplication.getContext())) {
            return true;
        }
        if ((com.xunmeng.pinduoduo.aop_defensor.l.R("android.permission.ACTIVITY_RECOGNITION", str) && Build.VERSION.SDK_INT < 29) || com.xunmeng.pinduoduo.aop_defensor.l.R("com.xunmeng.pinduoduo.permission.THIRD_PART", str)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean d(String[] strArr) {
        if (e(strArr)) {
            return f(strArr);
        }
        if (Build.VERSION.SDK_INT >= 23) {
            for (String str : strArr) {
                if (!g(str) && !TextUtils.isEmpty(str) && com.xunmeng.pinduoduo.aop_defensor.d.g(NewBaseApplication.getContext(), str) != 0) {
                    return false;
                }
            }
        } else {
            for (String str2 : strArr) {
                char c = 65535;
                int i = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
                if (i != -1925850455) {
                    if (i != 463403621) {
                        if (i == 1831139720 && com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "android.permission.RECORD_AUDIO")) {
                            c = 1;
                        }
                    } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "android.permission.CAMERA")) {
                        c = 0;
                    }
                } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "android.permission.POST_NOTIFICATIONS")) {
                    c = 2;
                }
                if (c != 0) {
                    if (c != 1) {
                        if (c == 2 && !com.xunmeng.pinduoduo.permission.b.c.f(NewBaseApplication.getContext())) {
                            return false;
                        }
                    } else if (!com.xunmeng.pinduoduo.permission.b.c.b()) {
                        return false;
                    }
                } else if (!com.xunmeng.pinduoduo.permission.b.c.a()) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean h(String str, boolean z) {
        return s.f19072a.getBoolean(s.c(str), z);
    }
}
