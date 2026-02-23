package com.xunmeng.pinduoduo.chat.newChat.liaoliao;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public final /* synthetic */ class u implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f12783a = new u();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        String optString;
        optString = ((JSONObject) obj).optString("toToast");
        return optString;
    }

    private u() {
    }
}
