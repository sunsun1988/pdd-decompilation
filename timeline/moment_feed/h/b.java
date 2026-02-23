package com.xunmeng.pinduoduo.timeline.moment_feed.h;

import com.xunmeng.pinduoduo.social.common.entity.CommonGoodsEntity;
import com.xunmeng.pinduoduo.social.new_moments.a.ab;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b extends com.xunmeng.pinduoduo.social.new_moments.b.a {
    public CommonGoodsEntity p;

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public List<ab> h() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new com.xunmeng.pinduoduo.timeline.moment_feed.b.a(this.p));
        return arrayList;
    }

    public b(CommonGoodsEntity commonGoodsEntity) {
        this.p = commonGoodsEntity;
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public int i() {
        return 113010;
    }
}
