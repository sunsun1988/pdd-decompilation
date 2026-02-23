package com.xunmeng.pinduoduo.app_favorite_mall.track;

import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class r extends Trackable<FavoriteMallInfo> {

    /* renamed from: a  reason: collision with root package name */
    public int f7462a;

    @Override // com.xunmeng.pinduoduo.util.impr.Trackable
    public String toString() {
        return "publisher_id=" + ((FavoriteMallInfo) this.t).getPublisherId();
    }

    public r(FavoriteMallInfo favoriteMallInfo, int i, String str) {
        super(favoriteMallInfo, str);
        this.f7462a = i;
    }
}
