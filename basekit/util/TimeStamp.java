package com.xunmeng.pinduoduo.basekit.util;

import android.os.SystemClock;
import android.text.TextUtils;
import java.lang.reflect.Field;
import java.util.Date;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class TimeStamp {
    public static final long DEVICE_BOOT_TIMESTAMP = System.currentTimeMillis() - SystemClock.elapsedRealtime();
    private static long compensationTime = 0;
    private static long compensationTimeV2 = 0;
    public static boolean isDebug;

    public static long elapsedTimeToMillis(long j) {
        return DEVICE_BOOT_TIMESTAMP + j;
    }

    public static Long getRealLocalTime() {
        long c;
        if (isDebug) {
            c = System.currentTimeMillis();
        } else {
            c = com.xunmeng.pinduoduo.aop_defensor.p.c(getRealLocalTime(System.currentTimeMillis()));
        }
        return Long.valueOf(c);
    }

    public static void syncNetStamp(long j) {
        syncNetStamp(j, 0L);
    }

    public static void syncNetStamp(Object obj) {
        if (obj == null) {
            return;
        }
        try {
            Field declaredField = obj.getClass().getDeclaredField("server_time");
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(obj);
            if (obj2 != null && (obj2 instanceof String)) {
                long b = com.xunmeng.pinduoduo.basekit.commonutil.b.b((String) obj2);
                if (b > 0) {
                    syncNetStamp(b);
                }
            } else if (obj2 != null && (obj2 instanceof Long)) {
                syncNetStamp(((Long) obj2).longValue());
            }
        } catch (Exception unused) {
        }
    }

    public static void syncNetStamp(String str) {
        if (str != null && com.xunmeng.pinduoduo.aop_defensor.l.m(str) >= 20 && com.xunmeng.pinduoduo.aop_defensor.l.m(str) <= 1000) {
            try {
                String optString = new JSONObject(str).optString("server_time");
                if (!TextUtils.isEmpty(optString)) {
                    long b = com.xunmeng.pinduoduo.basekit.commonutil.b.b(optString);
                    if (b > 0) {
                        syncNetStamp(b);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public static void syncNetStamp(Date date) {
        if (date == null) {
            return;
        }
        syncNetStamp(date.getTime());
    }

    public static long getMills(long j) {
        if (!isMills(j)) {
            return j * 1000;
        }
        return j;
    }

    @Deprecated
    public static Long getRealLocalTime(long j) {
        return Long.valueOf(getMills(j) - compensationTime);
    }

    public static long getRealLocalTimeV2() {
        return getMills(System.currentTimeMillis()) - compensationTimeV2;
    }

    @Deprecated
    public static void syncNetStamp(long j, long j2) {
        compensationTime = (System.currentTimeMillis() - getMills(j)) - j2;
    }

    public static void syncSvrTimeStamp(long j) {
        compensationTimeV2 = System.currentTimeMillis() - getMills(j);
    }

    public static boolean isMills(long j) {
        if (j / 31536000000L > 0) {
            return true;
        }
        return false;
    }
}
