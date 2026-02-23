package com.xunmeng.pinduoduo.app_favorite_mall.adapter;

import android.support.v7.widget.RecyclerView;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class i extends RecyclerView.Adapter implements ITrack {
    public abstract void a(FavoriteMallInfo favoriteMallInfo, String str);

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
