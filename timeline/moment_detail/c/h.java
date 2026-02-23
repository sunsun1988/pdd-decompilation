package com.xunmeng.pinduoduo.timeline.moment_detail.c;

import com.xunmeng.pinduoduo.social.common.entity.CommonGoodsEntity;
import com.xunmeng.pinduoduo.social.new_moments.a.ab;
import com.xunmeng.pinduoduo.timeline.entity.BottomRecModel;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class h extends com.xunmeng.pinduoduo.social.new_moments.b.a {
    public final CommonGoodsEntity p;
    private final BottomRecModel q;

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public List<ab> h() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new com.xunmeng.pinduoduo.timeline.moment_detail.b.b(this.q, this.p));
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public int i() {
        if (this.q.isShowAllGoodsStyle()) {
            return 31;
        }
        return 32;
    }

    public h(BottomRecModel bottomRecModel, CommonGoodsEntity commonGoodsEntity) {
        this.q = bottomRecModel;
        this.p = commonGoodsEntity;
    }
}
