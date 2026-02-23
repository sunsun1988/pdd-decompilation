package com.xunmeng.pinduoduo.pddplaycontrol.b;

import com.media.tronplayer.util.InnerPlayerGreyUtil;
import com.xunmeng.pinduoduo.aop_defensor.p;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f19021a;
    public static final boolean b;
    public static final boolean c;
    private static Boolean g;
    private static Boolean h;

    public static boolean d() {
        if (g == null) {
            g = Boolean.valueOf(com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("ab_remove_snap_in_small_window_6370", "false")));
        }
        return p.g(g);
    }

    public static boolean e() {
        if (h == null) {
            h = Boolean.valueOf(com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("ab_enable_surface_view_in_small_window_6370", "false")));
        }
        return p.g(h);
    }

    static {
        boolean z = false;
        if ((com.xunmeng.pinduoduo.apollo.a.l().s("ab_moore_surface_view_5570", false) || InnerPlayerGreyUtil.isABWithSuffix("ab_enable_surfaceview_above_os_10", false)) && !InnerPlayerGreyUtil.isABWithSuffix("ab_disable_video_surfaceview_0689", false)) {
            z = true;
        }
        f19021a = z;
        b = com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("tgl_seek_to_support_62300", "true"));
        c = com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("ab_use_texture_view_as_default_62800", "false"));
    }

    public static boolean f() {
        return com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("ab_enable_select_stream_default_64800", "false"));
    }
}
