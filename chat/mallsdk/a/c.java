package com.xunmeng.pinduoduo.chat.mallsdk.a;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    private volatile Boolean c;
    private com.xunmeng.pinduoduo.chat.mallsdk.a.b.b d;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final c f11849a = new c();
    }

    public void b(Message message) {
        this.d.a();
        this.d.b(message);
    }

    private c() {
        this.c = null;
        this.d = new com.xunmeng.pinduoduo.chat.mallsdk.a.b.b();
    }

    public static c a() {
        return a.f11849a;
    }
}
