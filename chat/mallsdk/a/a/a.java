package com.xunmeng.pinduoduo.chat.mallsdk.a.a;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.b;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.b<com.xunmeng.pinduoduo.chat.mallsdk.interfaces.a> f;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.mallsdk.a.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0542a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f11842a = new a();
    }

    public void b(com.xunmeng.pinduoduo.chat.mallsdk.interfaces.a aVar) {
        this.f.a(aVar);
    }

    public void c(com.xunmeng.pinduoduo.chat.mallsdk.interfaces.a aVar) {
        this.f.b(aVar);
    }

    public void d(final Message message, final boolean z) {
        this.f.c(new b.InterfaceC0557b(message, z) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.a.a.b

            /* renamed from: a  reason: collision with root package name */
            private final Message f11843a;
            private final boolean b;

            @Override // com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.b.InterfaceC0557b
            public void onNotify(Object obj) {
                ((com.xunmeng.pinduoduo.chat.mallsdk.interfaces.a) obj).aT(this.f11843a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11843a = message;
                this.b = z;
            }
        });
    }

    private a() {
        this.f = new com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.b<>();
    }

    public static a a() {
        return C0542a.f11842a;
    }
}
