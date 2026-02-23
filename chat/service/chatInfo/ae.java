package com.xunmeng.pinduoduo.chat.service.chatInfo;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public final /* synthetic */ class ae implements com.xunmeng.pinduoduo.arch.foundation.a.c {
    private final ConcurrentHashMap b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.xunmeng.pinduoduo.arch.foundation.a.c a(ConcurrentHashMap concurrentHashMap) {
        return new ae(concurrentHashMap);
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return com.xunmeng.pinduoduo.aop_defensor.l.g(this.b, (String) obj);
    }

    private ae(ConcurrentHashMap concurrentHashMap) {
        this.b = concurrentHashMap;
    }
}
