package com.xunmeng.pinduoduo.app_widget.utils;

import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.util.r;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class j {
    public static long a() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("widget.home_cycle_interval_5370", "60"), 60L) * 1000;
    }

    public static long b() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("widget.main_biz_cache_time_5400", "0"), 0L) * 1000;
    }

    public static long c() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("widget.refresh_fast_click_5410", "5"), 5L) * 1000;
    }

    public static String d() {
        return Configuration.getInstance().getConfiguration("widget.refresh_drop_config_5500", com.pushsdk.a.d);
    }

    public static String e() {
        return Configuration.getInstance().getConfiguration("widget.screen_off_drop_config_5530", com.pushsdk.a.d);
    }

    public static long f() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("widget.refresh_track_cd_5630", "720"), 720L);
    }

    public static long g() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("widget.stub_refresh_cd_5640", "182"), 182L);
    }

    public static long h() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("widget.refresh_time_track_floor_5640", "3000"), 3000L);
    }

    public static long i() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("widget.stub_refresh_all_fast_click_5810", "1"), 1L) * 1000;
    }

    public static long j() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("widget.refresh_titan_system_cd_5870", "182"), 182L);
    }

    public static long k() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("widget.stub_update_refresh_fast_click_5870", "5"), 5L) * 1000;
    }

    public static long l() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("widget.refresh_home_cd_5870", "30"), 30L);
    }

    public static long m() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("widget.local_stub_data_hours_5870", "30"), 30L);
    }

    public static long n() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("widget.stub_special_click_stale_hour_5900", "25"), 25L);
    }

    public static long o() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("widget.last_pdd_id_valid_6060", "8"), 8L);
    }

    public static int p() {
        return r.b(Configuration.getInstance().getConfiguration("widget.water_mark_color_red_5510", "#02ff0000"), 0);
    }

    public static int q() {
        return r.b(Configuration.getInstance().getConfiguration("widget.water_mark_color_green_5510", "#0200ff00"), 0);
    }

    public static int r() {
        return r.b(Configuration.getInstance().getConfiguration("widget.water_mark_color_blue_5510", "#020000ff"), 0);
    }
}
