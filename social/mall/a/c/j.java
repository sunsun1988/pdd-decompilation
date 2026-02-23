package com.xunmeng.pinduoduo.social.mall.a.c;

import com.xunmeng.pinduoduo.social.common.entity.Moment;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j extends com.xunmeng.pinduoduo.social.mall.base.a.b.b {
    private final List<Moment.Goods> b;

    public j(List<Moment.Goods> list) {
        this.b = list;
    }

    public List<Moment.Goods> a() {
        return this.b;
    }

    @Override // com.xunmeng.pinduoduo.social.mall.base.a.b.a
    public int c() {
        return 1000010;
    }
}
