package com.xunmeng.pinduoduo.search.r;

import android.content.Context;
import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.app_search_common.entity.MidHintEntity;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class q extends com.xunmeng.pinduoduo.app_search_common.f.a<MidHintEntity> {
    private int b;
    private int c;

    public q(MidHintEntity midHintEntity, int i, String str) {
        super(midHintEntity, str);
        this.b = midHintEntity.getPos();
        this.c = i;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.f.a
    public void a(Context context) {
        String str;
        JsonElement jsonElement;
        EventTrackSafetyUtils.Builder append = EventTrackSafetyUtils.with(context).pageElSn(97699).impr().append("idx", this.b).append("search_type", "goods").append("waist_type", this.c);
        JsonElement jsonElement2 = null;
        if (this.t != 0) {
            str = ((MidHintEntity) this.t).getQueryList();
        } else {
            str = null;
        }
        EventTrackSafetyUtils.Builder appendSafely = append.appendSafely("query_list", str);
        if (this.t != 0) {
            jsonElement = ((MidHintEntity) this.t).getpSearch();
        } else {
            jsonElement = null;
        }
        EventTrackSafetyUtils.Builder appendSafely2 = appendSafely.appendSafely("p_search", (Object) jsonElement);
        if (this.t != 0) {
            jsonElement2 = ((MidHintEntity) this.t).getQ_search();
        }
        appendSafely2.appendSafely("q_search", (Object) jsonElement2).track();
    }
}
