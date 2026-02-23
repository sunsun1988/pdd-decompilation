package com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.group.search;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.group.search.SearchTask;

/* loaded from: classes3.dex */
public final /* synthetic */ class j implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f10930a = new j();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return SearchTask.MatchResult.entityToMatchResult((SearchTask.CursorEntity) obj);
    }

    private j() {
    }
}
