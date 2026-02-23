package com.xunmeng.pinduoduo.msg_floating.biz;

import android.content.Context;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.msg_base_resource.util.ReadyImprCode;
import com.xunmeng.pinduoduo.msg_floating.data.FloatingData;
import com.xunmeng.pinduoduo.msg_floating.data.TemplateData;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {
    public static boolean a(FloatingData floatingData, Context context) {
        String str;
        int i;
        boolean z;
        if (floatingData != null) {
            str = floatingData.getBizType();
        } else {
            str = "null";
        }
        if (floatingData != null) {
            i = floatingData.getImprOccasion();
        } else {
            i = -10;
        }
        Map<String, String> l = com.xunmeng.pinduoduo.msg_floating.a.a.l(floatingData);
        com.xunmeng.pinduoduo.market_ad_common.scheduler.g n = com.xunmeng.pinduoduo.msg_floating.a.a.n(i, floatingData);
        if (AppUtils.z() == 2) {
            z = true;
        } else {
            z = false;
        }
        Logger.logI("LFS.IprStrategy", "startRenderView, enableShowView, landscape: " + z + ", bizType=" + str, "0");
        if (z) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000743j", "0");
            if (context != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(l, "screen_width", String.valueOf(ScreenUtil.getDisplayWidth(context)));
                com.xunmeng.pinduoduo.aop_defensor.l.I(l, "screen_height", String.valueOf(ScreenUtil.getDisplayHeight(context)));
                com.xunmeng.pinduoduo.msg_floating.a.f a2 = com.xunmeng.pinduoduo.msg_floating.a.f.a(context);
                com.xunmeng.pinduoduo.aop_defensor.l.I(l, "is_landscape_by_metrics", Boolean.toString(a2.c()));
                com.xunmeng.pinduoduo.aop_defensor.l.I(l, "is_landscape_by_rotate", Boolean.toString(a2.b()));
            }
            com.xunmeng.pinduoduo.msg_base_resource.util.h.c(i, ReadyImprCode.RENDER_RESTRICT_LANDSCAPE, "check landscape when impr", l, n);
            if (com.xunmeng.pinduoduo.market_ad_common.tracker.a.a()) {
                com.xunmeng.pinduoduo.market_ad_common.tracker.a.f(String.valueOf(i), n.l(), true, String.valueOf(ReadyImprCode.RENDER_RESTRICT_LANDSCAPE.getCode()));
            }
            return false;
        } else if (!ScreenUtil.isScreenOn()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000743l", "0");
            com.xunmeng.pinduoduo.msg_base_resource.util.h.c(i, ReadyImprCode.RENDER_RESTRICT_SCREEN_OFF, "check screen off when impr", l, n);
            if (com.xunmeng.pinduoduo.market_ad_common.tracker.a.a()) {
                com.xunmeng.pinduoduo.market_ad_common.tracker.a.f(String.valueOf(i), n.l(), true, String.valueOf(ReadyImprCode.RENDER_RESTRICT_SCREEN_OFF.getCode()));
            }
            return false;
        } else if (ScreenUtil.isScreenLocked()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000743T", "0");
            com.xunmeng.pinduoduo.msg_base_resource.util.h.c(i, ReadyImprCode.RENDER_RESTRICT_LOCK, "check lock screen when impr", l, n);
            if (com.xunmeng.pinduoduo.market_ad_common.tracker.a.a()) {
                com.xunmeng.pinduoduo.market_ad_common.tracker.a.f(String.valueOf(i), n.l(), true, String.valueOf(ReadyImprCode.RENDER_RESTRICT_LOCK.getCode()));
            }
            return false;
        } else if (c.n() && AppUtils.B()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000743V", "0");
            com.xunmeng.pinduoduo.msg_base_resource.util.h.c(i, ReadyImprCode.RENDER_RESTRICT_PHONE_CALLING, "check phone calling when impr", l, n);
            if (com.xunmeng.pinduoduo.market_ad_common.tracker.a.a()) {
                com.xunmeng.pinduoduo.market_ad_common.tracker.a.f(String.valueOf(i), n.l(), true, String.valueOf(ReadyImprCode.RENDER_RESTRICT_PHONE_CALLING.getCode()));
            }
            return false;
        } else if (c.A() && AppUtils.A()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000744G", "0");
            com.xunmeng.pinduoduo.msg_base_resource.util.h.c(i, ReadyImprCode.RENDER_RESTRICT_AUDIO_PLAY, "check audio playing when impr", l, n);
            if (com.xunmeng.pinduoduo.market_ad_common.tracker.a.a()) {
                com.xunmeng.pinduoduo.market_ad_common.tracker.a.f(String.valueOf(i), n.l(), true, String.valueOf(ReadyImprCode.RENDER_RESTRICT_AUDIO_PLAY.getCode()));
            }
            return false;
        } else if (!c.o() || com.xunmeng.pinduoduo.msg_floating.a.a.o(floatingData) || !com.xunmeng.pinduoduo.msg_base_resource.util.a.e()) {
            return true;
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000744I", "0");
            com.xunmeng.pinduoduo.msg_base_resource.util.h.c(i, ReadyImprCode.RENDER_RESTRICT_DAU, "check has dau when impr", l, n);
            if (com.xunmeng.pinduoduo.market_ad_common.tracker.a.a()) {
                com.xunmeng.pinduoduo.market_ad_common.tracker.a.f(String.valueOf(i), n.l(), true, String.valueOf(ReadyImprCode.RENDER_RESTRICT_DAU.getCode()));
            }
            return false;
        }
    }

    public static boolean b(FloatingData floatingData, TemplateData templateData) {
        int i;
        if (floatingData != null) {
            i = floatingData.getImprOccasion();
        } else {
            i = -10;
        }
        Map<String, String> l = com.xunmeng.pinduoduo.msg_floating.a.a.l(floatingData);
        com.xunmeng.pinduoduo.market_ad_common.scheduler.g n = com.xunmeng.pinduoduo.msg_floating.a.a.n(i, floatingData);
        if (com.xunmeng.pinduoduo.msg_base_resource.util.a.f()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000745w", "0");
            com.xunmeng.pinduoduo.msg_base_resource.util.h.c(i, ReadyImprCode.RENDER_RESTRICT_PDD_FOREGROUND_V2, "check app foreground when render success", l, n);
            return false;
        } else if (com.xunmeng.pinduoduo.msg_base_resource.util.b.c() && com.xunmeng.pinduoduo.msg_base_resource.util.a.g()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000745x", "0");
            com.xunmeng.pinduoduo.msg_base_resource.util.h.c(i, ReadyImprCode.RENDER_RESTRICT_AIRPLANE_MODE, "check airplane mode when render success", l, n);
            return false;
        } else {
            return true;
        }
    }
}
