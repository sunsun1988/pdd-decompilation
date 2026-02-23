package com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.v2;

import com.google.gson.JsonElement;

/* loaded from: classes3.dex */
public final /* synthetic */ class c implements com.xunmeng.pinduoduo.arch.foundation.a.d {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.d f10412a = new c();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
    public boolean test(Object obj) {
        return ((JsonElement) obj).isJsonPrimitive();
    }

    private c() {
    }
}
