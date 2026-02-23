package com.xunmeng.pinduoduo.tea.tequlia;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotDateUtil;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e {
    private static final Uri k = r.a("content://com.bbk.launcher2.settings/favorites");

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(Context context, ComponentName componentName, int i) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000756e\u0005\u0007%s\u0005\u0007%s", "0", componentName.getClassName(), Integer.valueOf(i));
        PackageManager packageManager = context.getPackageManager();
        if (packageManager.getComponentEnabledSetting(componentName) == i) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000756f", "0");
        } else {
            packageManager.setComponentEnabledSetting(componentName, i, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean f(Context context, boolean z) {
        Cursor cursor = null;
        try {
            try {
                boolean z2 = false;
                Cursor a2 = com.xunmeng.pinduoduo.sensitive_api_impl.a.a(com.xunmeng.pinduoduo.sa.e.c.a(context, "com.xunmeng.pinduoduo.tea.tequlia.MomoUtil"), k, null, "title=? and itemType=?", new String[]{"拼多多", "31"}, null, "com.xunmeng.pinduoduo.tea.tequlia.MomoUtil");
                if (a2 == null) {
                    if (a2 != null && !a2.isClosed()) {
                        a2.close();
                    }
                    return z;
                }
                if (a2.getCount() > 0) {
                    z2 = true;
                }
                if (a2 != null && !a2.isClosed()) {
                    a2.close();
                }
                return z2;
            } catch (Exception e) {
                Logger.i("Pdd.MomoUtil", e);
                if (0 != 0 && !cursor.isClosed()) {
                    cursor.close();
                }
                return z;
            }
        } catch (Throwable th) {
            if (0 != 0 && !cursor.isClosed()) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Boolean a(Context context, String str) {
        try {
            return Boolean.valueOf(l(context, new ComponentName(context, str)));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean d(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 25) {
            Iterator V = l.V(((ShortcutManager) com.xunmeng.pinduoduo.sa.e.c.b(context, ShortcutManager.class, "com.xunmeng.pinduoduo.tea.tequlia.MomoUtil")).getPinnedShortcuts());
            while (V.hasNext()) {
                if (TextUtils.equals(MD5Utils.digest(((ShortcutInfo) V.next()).getId()), str)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000756F", "0");
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean e() {
        if (Build.VERSION.SDK_INT >= 23 && RomOsUtil.u() && m("2023-01-01")) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void g(Context context) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000757g", "0");
        if (Build.VERSION.SDK_INT < 21 || AppUtils.a(context)) {
            return;
        }
        MessageCenter.getInstance().send(new Message0("msg_momo_clear"));
        try {
            for (ActivityManager.AppTask appTask : ((ActivityManager) l.P(context.getApplicationContext(), "activity")).getAppTasks()) {
                appTask.finishAndRemoveTask();
            }
        } catch (Exception unused) {
        }
    }

    private static boolean m(String str) {
        if (Build.VERSION.SDK_INT < 23) {
            return true;
        }
        String d = com.xunmeng.pinduoduo.basekit.commonutil.c.d();
        if (TextUtils.isEmpty(d)) {
            d = Build.VERSION.SECURITY_PATCH;
        }
        if (TextUtils.isEmpty(d)) {
            return false;
        }
        try {
            Date parse = new SimpleDateFormat(BotDateUtil.FORMAT_DATE, Locale.CHINA).parse(str);
            Date parse2 = new SimpleDateFormat(BotDateUtil.FORMAT_DATE, Locale.CHINA).parse(d);
            Logger.logI(com.pushsdk.a.d, "\u0005\u000756M\u0005\u0007%s\u0005\u0007%s", "0", parse, parse2);
            if (parse2 == null) {
                return false;
            }
            return !parse2.before(parse);
        } catch (Exception e) {
            Logger.i("Pdd.MomoUtil", "check security path over fail: %s", e);
            return false;
        }
    }

    private static String n(String str) {
        return new String(Base64.decode(Base64.decode(str, 2), 2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean b(Context context, ComponentName componentName, boolean z) {
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(componentName);
        if (componentEnabledSetting == 1) {
            return true;
        }
        if (z && componentEnabledSetting == 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long h() {
        if (com.xunmeng.pinduoduo.bridge.a.e()) {
            return System.currentTimeMillis();
        }
        return TimeStamp.getRealLocalTimeV2();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean i(String str, boolean z) {
        return h.g(m.j().y(str, String.valueOf(z)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean j(String str, String str2) {
        return TextUtils.equals(com.xunmeng.pinduoduo.ag.a.d(n(str), true, "CS").getString(n(str2), com.pushsdk.a.d), "ACTIVE");
    }

    private static boolean l(Context context, ComponentName componentName) {
        if (context.getPackageManager().getComponentEnabledSetting(componentName) == 2) {
            return true;
        }
        return false;
    }
}
