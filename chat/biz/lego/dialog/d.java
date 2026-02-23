package com.xunmeng.pinduoduo.chat.biz.lego.dialog;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.biz.lego.c;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.BaseProps;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d extends com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.item.a<com.xunmeng.pinduoduo.chat.biz.lego.c, a> {
    private BaseProps P;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.biz.lego.dialog.d$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.chat.foundation.baseComponent.b<c.a> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f9346a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        AnonymousClass1(String str, String str2, String str3) {
            this.f9346a = str;
            this.b = str2;
            this.c = str3;
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.b
        /* renamed from: e */
        public void h(final c.a aVar) {
            JsonObject jsonObject = aVar.e;
            final JsonObject jsonObject2 = new JsonObject();
            jsonObject2.add("apiData", jsonObject);
            jsonObject2.add("apiParam", (JsonElement) com.xunmeng.pinduoduo.chat.api.foundation.f.a(this.f9346a, JsonObject.class));
            jsonObject2.add("userInfo", (JsonElement) com.xunmeng.pinduoduo.chat.api.foundation.f.a(this.b, JsonObject.class));
            a aVar2 = (a) d.this.G();
            if (!TextUtils.isEmpty(aVar.h)) {
                final String str = this.c;
                com.xunmeng.pinduoduo.chat.api.foundation.m.a(aVar2, new com.xunmeng.pinduoduo.chat.api.foundation.c(aVar, jsonObject2, str) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.dialog.ap

                    /* renamed from: a  reason: collision with root package name */
                    private final c.a f9328a;
                    private final JsonObject b;
                    private final String c;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        a aVar3 = (a) obj;
                        aVar3.b(r0.h, this.f9328a.j, this.b, this.c);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f9328a = aVar;
                        this.b = jsonObject2;
                        this.c = str;
                    }
                });
                return;
            }
            com.xunmeng.pinduoduo.chat.api.foundation.m.a((a) d.this.G(), aq.f9329a);
            com.xunmeng.pinduoduo.chat.api.foundation.m.a((a) d.this.G(), ar.f9330a);
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.b
        public void f() {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a((a) d.this.G(), as.f9331a);
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.b
        public void g(final String str, final Object obj) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a((a) d.this.G(), at.f9332a);
            com.xunmeng.pinduoduo.chat.api.foundation.m.a((a) d.this.G(), new com.xunmeng.pinduoduo.chat.api.foundation.c(str, obj) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.dialog.au

                /* renamed from: a  reason: collision with root package name */
                private final String f9333a;
                private final Object b;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj2) {
                    ((a) obj2).c(this.f9333a, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9333a = str;
                    this.b = obj;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.e
    public boolean handleEvent(final Event event) {
        if (event == null) {
            return false;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("common_load_fail_retry", event.name)) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a((a) G(), e.f9347a);
            Q();
            return true;
        }
        return O(new com.xunmeng.pinduoduo.arch.foundation.a.c(event) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.dialog.f

            /* renamed from: a  reason: collision with root package name */
            private final Event f9348a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Boolean valueOf;
                valueOf = Boolean.valueOf(((com.xunmeng.pinduoduo.chat.foundation.baseComponent.d) obj).dispatchEvent(this.f9348a));
                return valueOf;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9348a = event;
            }
        }, false);
    }

    private void Q() {
        String str = (String) m.a.a(this.P).g(q.f9359a).g(ab.f9314a).g(aj.f9322a).c(com.pushsdk.a.d);
        String str2 = (String) m.a.a(this.P).g(ak.f9323a).g(al.f9324a).g(am.f9325a).c(com.pushsdk.a.d);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("name", str);
        jsonObject.add("params", (JsonElement) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str2, JsonObject.class));
        ((com.xunmeng.pinduoduo.chat.biz.lego.c) H()).a(str, com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject), new AnonymousClass1(str2, (String) m.a.a(this.P).g(an.f9326a).g(ao.f9327a).g(g.f9349a).c(com.pushsdk.a.d), str));
    }

    private void R() {
        final String str = (String) m.a.a(this.P).g(h.f9350a).g(i.f9351a).g(j.f9352a).c(com.pushsdk.a.d);
        String str2 = (String) m.a.a(this.P).g(k.f9353a).g(l.f9354a).g(m.f9355a).c(com.pushsdk.a.d);
        final String str3 = (String) m.a.a(this.P).g(n.f9356a).g(o.f9357a).g(p.f9358a).c(com.pushsdk.a.d);
        final String str4 = (String) m.a.a(this.P).g(r.f9360a).g(s.f9361a).g(t.f9362a).c(com.pushsdk.a.d);
        final JsonObject jsonObject = new JsonObject();
        jsonObject.add("apiData", (JsonElement) com.xunmeng.pinduoduo.chat.api.foundation.f.a((String) m.a.a(this.P).g(u.f9363a).g(v.f9364a).g(w.f9365a).c(com.pushsdk.a.d), JsonObject.class));
        jsonObject.add("apiParam", (JsonElement) com.xunmeng.pinduoduo.chat.api.foundation.f.a((String) m.a.a(this.P).g(aa.f9313a).g(ac.f9315a).g(ad.f9316a).c(com.pushsdk.a.d), JsonObject.class));
        jsonObject.add("userInfo", (JsonElement) com.xunmeng.pinduoduo.chat.api.foundation.f.a((String) m.a.a(this.P).g(x.f9366a).g(y.f9367a).g(z.f9368a).c(com.pushsdk.a.d), JsonObject.class));
        com.xunmeng.pinduoduo.chat.api.foundation.m.a((a) G(), new com.xunmeng.pinduoduo.chat.api.foundation.c(str3, str4, jsonObject, str) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.dialog.ae

            /* renamed from: a  reason: collision with root package name */
            private final String f9317a;
            private final String b;
            private final JsonObject c;
            private final String d;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((a) obj).b(this.f9317a, this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9317a = str3;
                this.b = str4;
                this.c = jsonObject;
                this.d = str;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.b.e
    public void a() {
        if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.a.a(this.P).g(af.f9318a).g(ag.f9319a).g(ah.f9320a).c(false))) {
            R();
            return;
        }
        com.xunmeng.pinduoduo.chat.api.foundation.m.a((a) G(), ai.f9321a);
        Q();
    }

    public d(a aVar, com.xunmeng.pinduoduo.chat.biz.lego.c cVar, BaseProps baseProps) {
        super(aVar, cVar);
        this.P = baseProps;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Boolean b(Object obj) {
        return (Boolean) obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String e(Object obj) {
        return (String) obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String g(Object obj) {
        return (String) obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String i(Object obj) {
        return (String) obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String k(Object obj) {
        return (String) obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String m(Object obj) {
        return (String) obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String o(Object obj) {
        return (String) obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String q(Object obj) {
        return (String) obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String s(Object obj) {
        return (String) obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String u(Object obj) {
        return (String) obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String w(Object obj) {
        return (String) obj;
    }
}
