package com.xunmeng.pinduoduo.deprecated.chat.holder.message;

import com.google.gson.JsonObject;

/* loaded from: classes4.dex */
public final /* synthetic */ class ai implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f13998a = new ai();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        String j;
        j = com.xunmeng.pinduoduo.basekit.util.l.j((JsonObject) obj, "cmd");
        return j;
    }

    private ai() {
    }
}
