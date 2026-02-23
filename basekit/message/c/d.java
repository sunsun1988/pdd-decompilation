package com.xunmeng.pinduoduo.basekit.message.c;

import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public final class d {
    private static final com.xunmeng.pinduoduo.basekit.message.b.a<d> f = new com.xunmeng.pinduoduo.basekit.message.b.a<d>() { // from class: com.xunmeng.pinduoduo.basekit.message.c.d.1
        @Override // com.xunmeng.pinduoduo.basekit.message.b.a
        /* renamed from: f */
        public void d(d dVar) {
            dVar.f8795a = null;
            dVar.b = null;
            dVar.c = null;
        }

        @Override // com.xunmeng.pinduoduo.basekit.message.b.a
        /* renamed from: e */
        public d c() {
            return new d();
        }
    };

    /* renamed from: a  reason: collision with root package name */
    Message0 f8795a;
    MessageReceiver b;
    d c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static d d(MessageReceiver messageReceiver, Message0 message0) {
        d a2 = f.a();
        a2.f8795a = message0;
        a2.b = messageReceiver;
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void e(d dVar) {
        f.b(dVar);
    }

    d() {
    }
}
