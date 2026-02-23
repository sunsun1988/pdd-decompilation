package com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel;

import com.google.gson.JsonObject;

/* loaded from: classes4.dex */
public final /* synthetic */ class ay implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f11576a = new ay();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        String j;
        j = com.xunmeng.pinduoduo.basekit.util.l.j(com.xunmeng.pinduoduo.basekit.util.l.g((JsonObject) obj, "params"), "intention");
        return j;
    }

    private ay() {
    }
}
