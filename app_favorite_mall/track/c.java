package com.xunmeng.pinduoduo.app_favorite_mall.track;

import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c extends Trackable<FavoriteMallInfo> {

    /* renamed from: a  reason: collision with root package name */
    public int f7452a;

    @Override // com.xunmeng.pinduoduo.util.impr.Trackable
    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("publisher_id=");
        if (this.t != 0) {
            str = ((FavoriteMallInfo) this.t).getPublisherId();
        } else {
            str = null;
        }
        sb.append(str);
        return sb.toString();
    }

    public c(FavoriteMallInfo favoriteMallInfo, int i, String str) {
        super(favoriteMallInfo, str);
        this.f7452a = i;
    }
}
