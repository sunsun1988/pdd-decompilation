package com.xunmeng.pinduoduo.app_home.a;

import android.support.v4.app.Fragment;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.home.api.IHomePageBasic;
import com.xunmeng.pinduoduo.home.base.entity.HomeTopTab;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends Trackable<HomeTopTab> {
    private final int b;
    private int c;

    public void a(Fragment fragment) {
        if (this.t != 0) {
            NewEventTrackerUtils.with(fragment).impr().append(JSONFormatUtils.json2Map(JSONFormatUtils.jsonElementToJSONObject(((HomeTopTab) this.t).getPrec()))).append("has_reddot", IHomePageBasic.b.f16339a.hasRedDot(this.c) ? 1 : 0).track();
            NewEventTrackerUtils.with(fragment).impr().pageElSn(99132).append("p_rec", (Object) ((HomeTopTab) this.t).getPrec()).append("tab_idx", this.b).track();
        }
    }

    public b(HomeTopTab homeTopTab, int i, String str, int i2) {
        super(homeTopTab, str);
        this.b = i2;
        this.c = i;
    }
}
