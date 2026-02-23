package com.xunmeng.pinduoduo.app_home.a;

import android.support.v4.app.Fragment;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.home.api.IHomePageBasic;
import com.xunmeng.pinduoduo.home.base.entity.HomeTopTab;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d extends Trackable<HomeTopTab> {
    private final int b;
    private int c;

    public d(HomeTopTab homeTopTab, int i, String str, int i2) {
        super(homeTopTab, str);
        this.b = i2;
        this.c = i;
    }

    public void a(Fragment fragment) {
        String str;
        String str2;
        EventTrackSafetyUtils.Builder pageElSn = NewEventTrackerUtils.with(fragment).impr().pageElSn(99132);
        String str3 = "0";
        if (this.t == 0) {
            str = "0";
        } else {
            str = ((HomeTopTab) this.t).id;
        }
        EventTrackSafetyUtils.Builder append = pageElSn.append("element_id", str);
        if (this.t != 0) {
            str2 = ((HomeTopTab) this.t).getPRec();
        } else {
            str2 = null;
        }
        EventTrackSafetyUtils.Builder appendSafely = append.appendSafely("p_rec", str2);
        if (IHomePageBasic.b.f16339a.hasRedDot(this.c)) {
            str3 = "1";
        }
        appendSafely.append("has_reddot", str3).idx(this.b).track();
    }
}
