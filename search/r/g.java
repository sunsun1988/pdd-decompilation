package com.xunmeng.pinduoduo.search.r;

import android.content.Context;
import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g extends com.xunmeng.pinduoduo.app_search_common.f.a<com.xunmeng.pinduoduo.search.viewmodel.a> {
    private String b() {
        if (this.t == 0) {
            return null;
        }
        return JSONFormatUtils.toJson(((com.xunmeng.pinduoduo.search.viewmodel.a) this.t).ab());
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.f.a
    public void a(Context context) {
        JsonElement jsonElement;
        EventTrackSafetyUtils.Builder append = EventTrackSafetyUtils.with(context).pageElSn(1173119).append("query_list", b());
        if (this.t != 0) {
            jsonElement = ((com.xunmeng.pinduoduo.search.viewmodel.a) this.t).aJ();
        } else {
            jsonElement = null;
        }
        append.appendSafely("p_search", (Object) jsonElement).impr().track();
    }

    public g(com.xunmeng.pinduoduo.search.viewmodel.a aVar, String str) {
        super(aVar, str);
    }
}
