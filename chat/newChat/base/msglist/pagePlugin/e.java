package com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin;

/* loaded from: classes4.dex */
public final /* synthetic */ class e implements com.xunmeng.pinduoduo.chat.api.foundation.c {
    private final com.google.gson.g b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.xunmeng.pinduoduo.chat.api.foundation.c a(com.google.gson.g gVar) {
        return new e(gVar);
    }

    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
    public void accept(Object obj) {
        this.b.c((String) obj);
    }

    private e(com.google.gson.g gVar) {
        this.b = gVar;
    }
}
