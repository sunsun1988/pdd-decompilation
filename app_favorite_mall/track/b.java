package com.xunmeng.pinduoduo.app_favorite_mall.track;

import android.content.Context;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends Trackable<FavoriteMallInfo> {
    protected Context b;

    public b(FavoriteMallInfo favoriteMallInfo, String str, Context context) {
        super(favoriteMallInfo, str);
        this.b = context;
    }
}
