package com.xunmeng.pinduoduo.image_search.new_version;

import android.content.Context;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class bk extends com.xunmeng.pinduoduo.app_search_common.f.a<Integer> {
    private final int b;
    private final int c;

    public bk(int i, int i2, int i3) {
        super(Integer.valueOf(i3));
        this.b = i;
        this.c = i2;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.f.a
    public void a(Context context) {
        EventTrackSafetyUtils.with(context).append("b_box_id", this.b).append("box_type", this.c).append("img_idx", this.t).pageElSn(2480469).impr().track();
    }
}
