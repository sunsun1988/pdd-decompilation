package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall;

import com.xunmeng.pinduoduo.chat.base.b.c;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t;
import com.xunmeng.pinduoduo.chat.mallsdk.i;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends t {
    private String x;
    private c.a<Conversation> y = new c.a<Conversation>() { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.1
        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onAdd(List<Conversation> list) {
            a.this.e(list);
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onChange(List<Conversation> list) {
            a.this.g(list);
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onDelete(List<Conversation> list) {
            a.this.f(list);
        }
    };

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.base.b.c
    public String d() {
        return this.x + "_mall_conv_";
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public List<Conversation> k() {
        return i.a(this.x).c().k();
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public Conversation l(String str) {
        return i.a(this.x).c().l(str);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public List<Conversation> m(List<String> list) {
        return new ArrayList();
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public int n() {
        return i.a(this.x).c().n();
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public boolean o(Conversation conversation) {
        return i.a(this.x).c().o(conversation);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public boolean p(List<Conversation> list) {
        return i.a(this.x).c().p(list);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public boolean q(Conversation conversation) {
        r(conversation, new com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean>() { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.2
            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
            /* renamed from: d */
            public void a(Boolean bool) {
            }

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
            public void b(String str, Object obj) {
            }
        });
        return true;
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public void r(Conversation conversation, com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar) {
        i.a(this.x).c().r(conversation, gVar);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public boolean s(Conversation conversation) {
        return i.a(this.x).c().s(conversation);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public boolean t(List<Conversation> list) {
        return i.a(this.x).c().t(list);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public void u(String str) {
        i.a(this.x).c().u(str);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public void w(String str, boolean z, com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar) {
        i.a(this.x).c().w(str, z, gVar);
    }

    public a(String str) {
        this.x = str;
        i.a(str).c().h(this.y);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.base.b.c
    public String c() {
        return "dcenter";
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public void v(String str, boolean z, com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar) {
    }
}
