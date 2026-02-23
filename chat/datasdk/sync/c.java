package com.xunmeng.pinduoduo.chat.datasdk.sync;

import android.util.Pair;
import com.xunmeng.pinduoduo.aop_defensor.p;

/* loaded from: classes4.dex */
public final /* synthetic */ class c implements com.xunmeng.pinduoduo.chat.api.foundation.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.chat.api.foundation.c f11015a = new c();

    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
    public void accept(Object obj) {
        com.xunmeng.pinduoduo.chat.sync.messagesynchandler.a.b().h(p.b((Integer) r1.first), (com.xunmeng.pinduoduo.chat.sync.messagesynchandler.serviceinterface.a) ((Pair) obj).second);
    }

    private c() {
    }
}
