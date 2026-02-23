package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import com.xunmeng.pinduoduo.timeline.guidance.PXQPageTipMediatorV2;
import com.xunmeng.pinduoduo.timeline.guidance.base.AbstractTipManager;
import com.xunmeng.pinduoduo.timeline.guidance.tipmanager.MomentsUgcLikeEnterTLTipManager;

/* loaded from: classes6.dex */
public final /* synthetic */ class fd implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f24011a = new fd();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        AbstractTipManager tipManager;
        tipManager = ((PXQPageTipMediatorV2) obj).getTipManager(MomentsUgcLikeEnterTLTipManager.class.getCanonicalName());
        return tipManager;
    }

    private fd() {
    }
}
