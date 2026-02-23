package com.xunmeng.pinduoduo.chat.foundation.legoFunction;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;

/* loaded from: classes4.dex */
public final /* synthetic */ class ez implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f11126a = new ez();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        JsonElement jsonElement;
        jsonElement = ((JsonObject) obj).get(LiveChatRichSpan.CONTENT_TYPE_CONTENT);
        return jsonElement;
    }

    private ez() {
    }
}
