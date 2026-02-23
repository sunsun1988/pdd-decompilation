package com.xunmeng.pinduoduo.process_start_stat;

import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import java.util.Calendar;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j {
    private static com.xunmeng.pinduoduo.mmkv.a e;

    private static com.xunmeng.pinduoduo.mmkv.a f() {
        com.xunmeng.pinduoduo.mmkv.a aVar = e;
        if (aVar != null) {
            return aVar;
        }
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.CS, "track_main_proc_trace_utils").a(MMKVCompat.ProcessMode.singleProcess).f();
        e = f;
        return f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a() {
        f().putInt("last_track_main_proc_day", i());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long b() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(TimeStamp.getRealLocalTimeV2());
        int i = calendar.get(11);
        int i2 = calendar.get(12);
        if (i == 0 && i2 <= 1) {
            return h();
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c() {
        if (i() == g()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean d() {
        return com.xunmeng.pinduoduo.aop_defensor.h.g(m.j().y("pinduoduo_Android.track_main_proc_once_58900", "false"));
    }

    private static int g() {
        return f().getInt("last_track_main_proc_day", 0);
    }

    private static long h() {
        long d = com.xunmeng.pinduoduo.aop_defensor.h.d(m.j().y("pinduoduo_Android.track_main_proc_scatter_time_58900", "300"));
        double random = Math.random();
        double d2 = d;
        Double.isNaN(d2);
        return (long) (random * d2);
    }

    private static int i() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(TimeStamp.getRealLocalTimeV2());
        return calendar.get(6);
    }
}
