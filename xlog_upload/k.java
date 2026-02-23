package com.xunmeng.pinduoduo.xlog_upload;

import android.os.Looper;
import android.util.Pair;
import com.google.gson.Gson;
import com.xunmeng.core.a.a;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class k {
    private static final Gson h = new Gson();

    public static Pair<Boolean, Integer> c() {
        long j = XlogUpload.f26246a.j();
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(j));
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(new Date(currentTimeMillis));
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        int time = (int) ((calendar2.getTime().getTime() - calendar.getTime().getTime()) / 86400000);
        if (time == 0) {
            return new Pair<>(false, Integer.valueOf(time));
        }
        return new Pair<>(true, Integer.valueOf(time));
    }

    public static String d(long j) {
        return new SimpleDateFormat("yyyyMMdd", Locale.US).format(new Date(j));
    }

    public static Set<String> e(long j, long j2) {
        long j3;
        if (j2 < j) {
            j2 = j;
        }
        HashSet hashSet = new HashSet();
        String d = d(j);
        try {
            j3 = new SimpleDateFormat("yyyyMMdd").parse(d).getTime();
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00076da\u0005\u0007%s", "0", l.r(th));
            j3 = 0;
        }
        hashSet.add(d);
        if (j3 == 0) {
            return hashSet;
        }
        while (true) {
            j3 += 86400000;
            if (j3 <= j2) {
                hashSet.add(d(j3));
            } else {
                return hashSet;
            }
        }
    }

    public static a.InterfaceC0181a a() {
        return com.xunmeng.core.a.b.c().a("XlogUpload", true);
    }

    public static boolean f() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return true;
        }
        return false;
    }

    public static String g() {
        String id = TimeZone.getDefault().getID();
        if (id == null) {
            return com.pushsdk.a.d;
        }
        return id;
    }

    public static Gson b() {
        return h;
    }
}
