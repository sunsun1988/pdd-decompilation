package com.xunmeng.pinduoduo.comment.camera_video;

import android.app.Activity;
import android.content.Context;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class t {
    public static void A(Context context, int i, int i2) {
        if (i2 == -1) {
            return;
        }
        NewEventTrackerUtils.with(context).pageElSn(i).append("reward_style", i2).impr().track();
    }

    public static void B(BaseFragment baseFragment) {
        NewEventTrackerUtils.with(baseFragment).pageElSn(3127120).impr().track();
    }

    public static void C(PDDFragment pDDFragment) {
        NewEventTrackerUtils.with(pDDFragment).appendSafely("page_sn", "53494").pageElSn(3128667).click().track();
    }

    public static void D(BaseFragment baseFragment) {
        NewEventTrackerUtils.with(baseFragment).pageElSn(3127121).click().track();
    }

    public static void a(PDDFragment pDDFragment, boolean z) {
        int i;
        EventTrackSafetyUtils.Builder with = NewEventTrackerUtils.with(pDDFragment);
        if (z) {
            i = 2622358;
        } else {
            i = 2622367;
        }
        with.pageElSn(i).click().track();
    }

    public static void b(PDDFragment pDDFragment) {
        NewEventTrackerUtils.with(pDDFragment).pageElSn(2622362).click().track();
    }

    public static void c(PDDFragment pDDFragment, boolean z) {
        int i;
        EventTrackSafetyUtils.Builder with = NewEventTrackerUtils.with(pDDFragment);
        if (z) {
            i = 2622356;
        } else {
            i = 2622357;
        }
        with.pageElSn(i).click().track();
    }

    public static void d(PDDFragment pDDFragment, boolean z) {
        int i;
        EventTrackSafetyUtils.Builder with = NewEventTrackerUtils.with(pDDFragment);
        if (z) {
            i = 2622353;
        } else {
            i = 2622352;
        }
        with.pageElSn(i).impr().track();
    }

    public static void e(PDDFragment pDDFragment) {
        NewEventTrackerUtils.with(pDDFragment).pageElSn(2622361).impr().track();
    }

    public static void f(PDDFragment pDDFragment) {
        NewEventTrackerUtils.with(pDDFragment).pageElSn(2622355).impr().track();
    }

    public static void g(BaseFragment baseFragment) {
        NewEventTrackerUtils.with(baseFragment).pageElSn(3127122).click().track();
    }

    public static void h(PDDFragment pDDFragment, boolean z) {
        EventTrackSafetyUtils.Builder pageElSn = EventTrackSafetyUtils.with(pDDFragment).pageElSn(3260032);
        if (z) {
            pageElSn.click();
        } else {
            pageElSn.impr();
        }
        pageElSn.track();
    }

    public static void i(Context context, boolean z) {
        EventTrackSafetyUtils.with(context).pageElSn(3498626).append("type", !z ? 1 : 0).click().track();
    }

    public static void j(Context context, String str, String str2, int i) {
        EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(context);
        with.pageElSn(3498800);
        with.append("ps_category", str);
        with.append("ps_type", str2);
        with.append("type", i);
        with.click().track();
    }

    public static void k(PDDFragment pDDFragment, boolean z, float f) {
        int i;
        EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(pDDFragment);
        if (z) {
            i = 3678380;
        } else {
            i = 3678369;
        }
        with.pageElSn(i).append("fps", (Object) Float.valueOf(f)).impr().track();
    }

    public static void l(Context context) {
        NewEventTrackerUtils.with(context).pageElSn(3766062).impr().track();
    }

    public static void m(Context context) {
        NewEventTrackerUtils.with(context).pageElSn(3824474).click().track();
    }

    public static void n(Context context) {
        NewEventTrackerUtils.with(context).pageElSn(3766510).click().track();
    }

    public static void o(Context context) {
        NewEventTrackerUtils.with(context).pageElSn(3766356).impr().track();
    }

    public static void p(Context context) {
        NewEventTrackerUtils.with(context).pageElSn(3766355).impr().track();
    }

    public static void q(BaseFragment baseFragment) {
        NewEventTrackerUtils.with(baseFragment).pageElSn(3766242).click().track();
    }

    public static void r(Context context) {
        NewEventTrackerUtils.with(context).pageElSn(3766241).impr().track();
    }

    public static void s(Context context) {
        NewEventTrackerUtils.with(context).pageElSn(3766960).click().track();
    }

    public static void t(Activity activity) {
        if (!com.xunmeng.pinduoduo.util.x.a(activity)) {
            return;
        }
        boolean c = com.xunmeng.pinduoduo.comment_base.c.b.c(activity, 4);
        int i = 3;
        boolean c2 = com.xunmeng.pinduoduo.comment_base.c.b.c(activity, 3);
        if (!c || !c2) {
            if (c) {
                i = 1;
            } else if (c2) {
                i = 2;
            } else {
                i = 0;
            }
        }
        NewEventTrackerUtils.with(activity).pageElSn(5390591).append("permission_type", i).impr().track();
    }

    public static void u(Context context, int i) {
        NewEventTrackerUtils.with(context).pageElSn(5390731).append("permission_type", i).impr().track();
    }

    public static void v(Activity activity, int i) {
        w(activity, i).track();
    }

    public static IEventTrack.Builder w(Activity activity, int i) {
        return ITracker.event().with(activity).pageElSn(5390733).append("button_permission_type", i).click();
    }

    public static void x(Context context, int i) {
        NewEventTrackerUtils.with(context).pageElSn(5390732).append("button_permission_type", i).click().track();
    }

    public static void y(Context context, String str, int i, String str2, String str3) {
        NewEventTrackerUtils.with(context).pageElSn(5622176).append("fps", str).append("makeup_value", i).append("ps_category", str2).append("ps_type", str3).click().track();
    }

    public static void z(Context context, boolean z, boolean z2) {
        String str;
        IEventTrack.Builder pageElSn = ITracker.event().with(context).pageElSn(6235877);
        if (z) {
            pageElSn.click();
        } else {
            pageElSn.impr();
        }
        if (z2) {
            str = "1";
        } else {
            str = "0";
        }
        pageElSn.append("type", str);
        pageElSn.track();
    }
}
