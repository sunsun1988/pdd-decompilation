package com.xunmeng.pinduoduo.search.r;

import android.content.Context;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.search.entity.a;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e extends com.xunmeng.pinduoduo.app_search_common.f.a<a.C0825a> {
    @Override // com.xunmeng.pinduoduo.app_search_common.f.a
    public void a(Context context) {
        String str;
        EventTrackSafetyUtils.Builder pageElSn = EventTrackSafetyUtils.with(context).impr().pageElSn(3077469);
        if (((a.C0825a) this.t).e()) {
            if (((a.C0825a) this.t).f()) {
                str = "1";
            } else {
                str = "2";
            }
        } else {
            str = "0";
        }
        pageElSn.append("select_origin", str).track();
    }

    public e(a.C0825a c0825a, String str) {
        super(c0825a, str);
    }
}
