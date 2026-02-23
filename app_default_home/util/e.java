package com.xunmeng.pinduoduo.app_default_home.util;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e {
    private int e = 20;
    private int f = 8;

    public void d(BaseFragment baseFragment, int i, long j, int i2, String str, int i3) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000723R", "0");
        EventTrackSafetyUtils.Builder appendSafely = EventTrackSafetyUtils.with(baseFragment).pageElSn(1192446).append("network_status", com.aimi.android.common.util.j.l(baseFragment.getActivity()) ? 1 : 0).append("loading_status", i).append("loading_scene", i2).appendSafely("loading_list_type", (Object) Integer.valueOf(i3));
        if (i == 1) {
            appendSafely.append("loading_time", (Object) Long.valueOf(System.currentTimeMillis() - j));
            appendSafely.appendSafely("loading_org", str);
        }
        appendSafely.impr().track();
    }

    public void c(int i) {
        this.f = i;
    }

    public int a() {
        return this.e;
    }

    public int b() {
        return this.f;
    }
}
