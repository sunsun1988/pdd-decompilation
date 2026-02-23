package com.xunmeng.pinduoduo.chat.biz.cardAttach.cardComment;

import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.basekit.util.l;

/* loaded from: classes3.dex */
public final /* synthetic */ class e implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f9091a = new e();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        String j;
        j = l.j((JsonObject) obj, "goodsID");
        return j;
    }

    private e() {
    }
}
