package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a;

import com.google.gson.JsonObject;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;

/* loaded from: classes4.dex */
public final /* synthetic */ class p implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f13141a = new p();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        Integer valueOf;
        valueOf = Integer.valueOf(com.xunmeng.pinduoduo.basekit.util.l.q((JsonObject) obj, Consts.DURATION));
        return valueOf;
    }

    private p() {
    }
}
