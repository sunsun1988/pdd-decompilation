package com.xunmeng.pinduoduo.chat.biz.cardAttach.cardComment;

import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.basekit.util.l;

/* loaded from: classes3.dex */
public final /* synthetic */ class f implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f9092a = new f();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        JsonObject g;
        g = l.g((JsonObject) obj, "extra_info");
        return g;
    }

    private f() {
    }
}
