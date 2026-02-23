package com.xunmeng.pinduoduo.search.r;

import android.content.Context;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.SearchFilterProperty;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class u extends com.xunmeng.pinduoduo.app_search_common.f.a<SearchFilterProperty.PropertyItem> {
    private int b;
    private int c;
    private String d;

    @Override // com.xunmeng.pinduoduo.app_search_common.f.a
    public void a(Context context) {
        int i;
        if (this.t == 0) {
            return;
        }
        EventTrackSafetyUtils.Builder append = EventTrackSafetyUtils.with(context).append("prop_idx", this.b).append("prop_id", ((SearchFilterProperty.PropertyItem) this.t).getId()).append("prop_type_idx", this.c).append("prop_type_id", this.d);
        if (((SearchFilterProperty.PropertyItem) this.t).getType() == 1) {
            i = 4421373;
        } else {
            i = 3423665;
        }
        append.pageElSn(i).impr().track();
    }

    public u(SearchFilterProperty.PropertyItem propertyItem, int i, int i2, String str) {
        super(propertyItem);
        this.b = i;
        this.c = i2;
        this.d = str;
    }
}
