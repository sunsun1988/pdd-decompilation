package com.xunmeng.pinduoduo.app_favorite_mall.track;

import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class q extends Trackable<Goods> {
    private final int b;

    public q(Goods goods, int i, String str) {
        super(goods, str);
        this.b = i;
    }

    public int a() {
        return this.b;
    }
}
