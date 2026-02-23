package com.xunmeng.pinduoduo.l.e;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.l.d.b;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes2.dex */
public class a {
    public static void e(List<b.a> list, Throwable th) {
        for (int i = 0; i < l.u(list); i++) {
            if (((b.a) l.y(list, i)).c(th)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072HT\u0005\u0007%s", "0", th, l.y(list, i));
                list.remove(i);
                return;
            }
        }
    }

    public static List<Throwable> c(Throwable th, int i) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(th);
        int i2 = 0;
        while (th.getCause() != null && th.getCause() != th && i2 < i) {
            i2++;
            th = th.getCause();
            arrayList.add(th);
        }
        return arrayList;
    }

    public static boolean d(List<String> list, List<b.a> list2, Throwable th) {
        int u;
        int u2;
        int u3;
        Throwable th2 = th;
        ArrayList arrayList = null;
        if (th2 != null && list != null) {
            Logger.i("Pdd.BandageDataMatcher", h.h("stacks : %s, throwable : ", list), th2);
            long currentTimeMillis = System.currentTimeMillis();
            List<Throwable> c = c(th2, 10);
            if (c.isEmpty()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Hj", "0");
                return false;
            }
            ArrayList arrayList2 = new ArrayList(list);
            if (list2 != null && !list2.isEmpty()) {
                arrayList = new ArrayList(list2);
            }
            int i = 0;
            for (int i2 = 10; i < l.u(c) && i < i2; i2 = 10) {
                Throwable th3 = (Throwable) l.y(c, i);
                StackTraceElement[] stackTrace = th3.getStackTrace();
                if (i > 0 && arrayList != null) {
                    e(arrayList, th3);
                }
                int i3 = 0;
                while (i3 < stackTrace.length && i3 <= 40) {
                    StackTraceElement stackTraceElement = stackTrace[i3];
                    String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
                    if (!arrayList2.isEmpty()) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072HM\u0005\u0007%s\u0005\u0007%s", "0", str, Boolean.valueOf(arrayList2.remove(str)));
                        i3++;
                        c = c;
                    }
                }
                i++;
                c = c;
            }
            Logger.logI("Pdd.BandageDataMatcher", "stacks size:" + l.u(arrayList2) + " config.stacks size:" + l.u(list), "0");
            StringBuilder sb = new StringBuilder();
            sb.append("causes size:");
            if (arrayList == null) {
                u2 = 0;
            } else {
                u2 = l.u(arrayList);
            }
            sb.append(u2);
            sb.append(" config.causes size:");
            if (list2 == null) {
                u3 = 0;
            } else {
                u3 = l.u(list2);
            }
            sb.append(u3);
            Logger.logI("Pdd.BandageDataMatcher", sb.toString(), "0");
            Logger.logI("Pdd.BandageDataMatcher", "match stack cost:" + (System.currentTimeMillis() - currentTimeMillis), "0");
            if (arrayList2.isEmpty() && (arrayList == null || arrayList.isEmpty())) {
                return true;
            }
            return false;
        }
        Object[] objArr = new Object[2];
        if (th2 == null) {
            th2 = null;
        }
        objArr[0] = th2;
        if (list == null) {
            u = 0;
        } else {
            u = l.u(list);
        }
        objArr[1] = Integer.valueOf(u);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072He\u0005\u0007%s\u0005\u0007%s", "0", objArr);
        return false;
    }

    public static boolean f(Throwable th, String str) {
        List<Throwable> c = c(th, 10);
        if (c.isEmpty()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Hj", "0");
            return false;
        }
        for (int i = 0; i < l.u(c); i++) {
            if (TextUtils.equals(((Throwable) l.y(c, i)).getClass().getName(), str)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Io\u0005\u0007%s\u0005\u0007%s", "0", th.getClass().getName(), str);
                return true;
            }
        }
        return false;
    }

    public static boolean a(String str) {
        String str2;
        if (!TextUtils.isEmpty(str) && !b("main", str)) {
            if (b("all", str)) {
                return true;
            }
            str2 = "com.xunmeng.pinduoduo:" + str;
        } else {
            str2 = "com.xunmeng.pinduoduo";
        }
        return TextUtils.equals(str2, com.xunmeng.pinduoduo.l.a.c().d().f());
    }

    public static boolean b(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        return TextUtils.equals(str, str2.toLowerCase());
    }
}
