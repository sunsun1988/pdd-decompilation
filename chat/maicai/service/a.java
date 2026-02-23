package com.xunmeng.pinduoduo.chat.maicai.service;

import com.google.gson.g;
import com.xunmeng.pinduoduo.chat.api.foundation.c;

/* loaded from: classes4.dex */
public final /* synthetic */ class a implements c {
    private final g b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static c a(g gVar) {
        return new a(gVar);
    }

    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
    public void accept(Object obj) {
        this.b.c((String) obj);
    }

    private a(g gVar) {
        this.b = gVar;
    }
}
