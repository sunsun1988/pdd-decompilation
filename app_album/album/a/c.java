package com.xunmeng.pinduoduo.app_album.album.a;

import com.xunmeng.core.config.Configuration;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    public static long a() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("album.null_gallery_kibana_cd_hours", "1"), 1L) * 60 * 60 * 1000;
    }

    public static long b() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("album.invalid_image_kibana_cd_hours", "4"), 4L) * 60 * 60 * 1000;
    }

    public static long c() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("album.invalid_file_kibana_cd_hours", "24"), 24L) * 60 * 60 * 1000;
    }

    public static long d() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("album.invalid_cache_kibana_cd_hours", "24"), 24L) * 60 * 60 * 1000;
    }

    public static long e() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("album.screen_shot_max_time_diff_second", "60"), 60L) * 1000;
    }

    public static long f() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("album.screen_shot_min_time_interval_second", "1000"), 1000L);
    }
}
