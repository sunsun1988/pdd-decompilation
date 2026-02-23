package com.xunmeng.pinduoduo.power_monitor.utils;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.m;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    public static long a(String str) {
        String y = m.j().y("power_collect_delay_init_mills", "5000");
        Logger.logI(str, "getCalDelayMills == " + y, "0");
        return com.xunmeng.pinduoduo.basekit.commonutil.b.b(y);
    }

    public static long b(String str) {
        String y = m.j().y("power_collect_task_interval_mills", "30000");
        Logger.logI(str, "getCalTaskIntervalMills == " + y, "0");
        return com.xunmeng.pinduoduo.basekit.commonutil.b.b(y);
    }

    public static long c(String str) {
        String y = m.j().y("power_report_interval_mills", "20000");
        Logger.logI(str, "getReportDelayInitMills == " + y, "0");
        return com.xunmeng.pinduoduo.basekit.commonutil.b.b(y);
    }

    public static int d(String str) {
        String y = m.j().y("power_record_max_value", "20");
        Logger.logI(str, "getRecordMaxValueMills == " + y, "0");
        return com.xunmeng.pinduoduo.basekit.commonutil.b.a(y);
    }

    public static List<String> e(String str) {
        String y = m.j().y("power_page_monitor_list", com.pushsdk.a.d);
        Logger.logI(str, "getPageMonitorList == " + y, "0");
        ArrayList arrayList = new ArrayList();
        if (l.R("empty", y)) {
            return arrayList;
        }
        if (!TextUtils.isEmpty(y)) {
            try {
                arrayList.addAll(Arrays.asList(y.split(",")));
            } catch (Exception e) {
                Logger.i("PowerConfigUtils", e);
            }
        }
        return arrayList;
    }

    public static int f() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.a(m.j().y("power_net_speed_scale_6790", "2"));
    }

    public static String g() {
        return m.j().y("power_exceed_config_6820", com.pushsdk.a.d);
    }

    public static int h() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.a(m.j().y("power_filter_threshold_6830", "1"));
    }
}
