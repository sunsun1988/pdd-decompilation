package com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b.a;

import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.l;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.po.TempMessagePO;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.a.h e;
    private String f;

    public synchronized void a(Message message) {
        this.e.a(l.b(message));
    }

    public synchronized void b(TempMessagePO tempMessagePO) {
        this.e.b(tempMessagePO);
    }

    public synchronized List<Message> c() {
        List<TempMessagePO> d;
        d = this.e.d();
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.a("msg_queue_msg_auto_resend_queue", "init list:  " + com.xunmeng.pinduoduo.aop_defensor.l.u(d));
        return m.b.i(d).n(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b.a.c

            /* renamed from: a  reason: collision with root package name */
            private final b f10859a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f10859a.d((TempMessagePO) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10859a = this;
            }
        }).k();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Message d(TempMessagePO tempMessagePO) {
        return l.a(this.f, tempMessagePO);
    }

    public b(String str) {
        this.f = str;
        this.e = new com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.a.h(str);
    }
}
