package com.xunmeng.pinduoduo.mall.b;

import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class bo extends BaseLoadingListAdapter implements ITrack {
    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
