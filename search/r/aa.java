package com.xunmeng.pinduoduo.search.r;

import android.content.Context;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.search.entity.header.SearchDirectMallEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class aa extends com.xunmeng.pinduoduo.app_search_common.f.a<SearchDirectMallEntity> {
    @Override // com.xunmeng.pinduoduo.app_search_common.f.a
    public void a(Context context) {
        if (this.t == 0) {
            return;
        }
        if (this.t instanceof com.xunmeng.pinduoduo.search.entity.header.d) {
            com.xunmeng.pinduoduo.search.entity.header.d dVar = (com.xunmeng.pinduoduo.search.entity.header.d) this.t;
            EventTrackSafetyUtils.with(context).pageElSn(6189855).impr().append("mall_type", dVar.getMallType()).append("mall_id", dVar.getMallId()).appendSafely("room_id", dVar.getRoomId()).appendSafely("anchor_id", dVar.getAnchorId()).appendSafely("live_status", (Object) Integer.valueOf(dVar.getLiveStatus())).track();
            return;
        }
        EventTrackSafetyUtils.with(context).pageElSn(96805).impr().append("mall_type", ((SearchDirectMallEntity) this.t).getMallType()).append("mall_id", ((SearchDirectMallEntity) this.t).getMallId()).track();
    }

    public aa(SearchDirectMallEntity searchDirectMallEntity, String str) {
        super(searchDirectMallEntity, str);
    }
}
