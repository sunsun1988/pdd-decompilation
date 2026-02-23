package com.xunmeng.pinduoduo.pddplaycontrol.data;

import com.media.tronplayer.util.InnerPlayerGreyUtil;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f19023a = InnerPlayerGreyUtil.isAB("ab_open_http_dns_action_5940", false);
    public static boolean b = com.xunmeng.pinduoduo.apollo.a.l().s("ab_muti_player_5410", false);
    public static boolean c;
    public static boolean d;
    public static boolean e;
    public static boolean f;

    static {
        boolean z;
        boolean s = com.xunmeng.pinduoduo.apollo.a.l().s("ab_use_glexp_5570", true);
        c = s;
        if (s && ((com.xunmeng.pinduoduo.apollo.a.l().s("ab_use_glexp_surfaceview_5580", false) || InnerPlayerGreyUtil.isAB("ab_enable_live_surfaceview_os_11", false) || InnerPlayerGreyUtil.isABWithSuffix("ab_enable_live_surfaceview_os_12", false) || InnerPlayerGreyUtil.isABWithSuffix("ab_enable_live_surfaceview_os_13", false)) && !InnerPlayerGreyUtil.isABWithSuffix("ab_disable_live_surfaceview_0689", false))) {
            z = true;
        } else {
            z = false;
        }
        d = z;
        e = com.xunmeng.pinduoduo.apollo.a.l().s("ab_enable_player_stop_all_5750", false);
        f = com.xunmeng.pinduoduo.apollo.a.l().s("ab_fix_exception_handler_5550", true);
    }
}
