package com.xunmeng.pinduoduo.timeline.moment_detail.cell;

import com.xunmeng.pinduoduo.social.common.entity.CommonGoodsEntity;

/* loaded from: classes6.dex */
public final /* synthetic */ class j implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f23656a = new j();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return Boolean.valueOf(((CommonGoodsEntity.TagInfo) obj).isCanFollowBuy());
    }

    private j() {
    }
}
