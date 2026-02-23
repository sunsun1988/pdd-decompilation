package com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b.b;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.b;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.b<com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b.b.a> f;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final b f10868a = new b();
    }

    public void b(com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b.b.a aVar) {
        this.f.a(aVar);
    }

    public void c(com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b.b.a aVar) {
        this.f.b(aVar);
    }

    public void d(final Message message, final boolean z) {
        this.f.c(new b.InterfaceC0557b(message, z) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b.b.c

            /* renamed from: a  reason: collision with root package name */
            private final Message f10869a;
            private final boolean b;

            @Override // com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.b.InterfaceC0557b
            public void onNotify(Object obj) {
                ((a) obj).b(this.f10869a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10869a = message;
                this.b = z;
            }
        });
    }

    private b() {
        this.f = new com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.b<>();
    }

    public static b a() {
        return a.f10868a;
    }
}
