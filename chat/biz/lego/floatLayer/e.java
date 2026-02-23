package com.xunmeng.pinduoduo.chat.biz.lego.floatLayer;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.biz.lego.c;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.BaseProps;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e extends com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.item.a<com.xunmeng.pinduoduo.chat.biz.lego.c, a> {
    com.xunmeng.pinduoduo.chat.biz.lego.a b;
    private BaseProps k;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.e$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.chat.foundation.baseComponent.b<c.a> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ JsonObject f9423a;
        final /* synthetic */ JsonObject b;
        final /* synthetic */ JsonObject c;
        final /* synthetic */ String d;

        AnonymousClass1(JsonObject jsonObject, JsonObject jsonObject2, JsonObject jsonObject3, String str) {
            this.f9423a = jsonObject;
            this.b = jsonObject2;
            this.c = jsonObject3;
            this.d = str;
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.b
        public void f() {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(e.this.b, aa.f9371a);
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.b
        public void g(final String str, final Object obj) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(e.this.b, ab.f9372a);
            com.xunmeng.pinduoduo.chat.api.foundation.m.a((a) e.this.G(), new com.xunmeng.pinduoduo.chat.api.foundation.c(str, obj) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.ac

                /* renamed from: a  reason: collision with root package name */
                private final String f9373a;
                private final Object b;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj2) {
                    ((a) obj2).c(this.f9373a, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9373a = str;
                    this.b = obj;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.b
        /* renamed from: i */
        public void h(final c.a aVar) {
            try {
                final JsonObject jsonObject = new JsonObject();
                jsonObject.add("apiData", aVar.e);
                jsonObject.add("apiParam", this.f9423a);
                jsonObject.add("userInfo", this.b);
                jsonObject.add("legoData", this.c);
                jsonObject.addProperty("title", aVar.f9254a);
                if (!TextUtils.isEmpty(aVar.h)) {
                    jsonObject.addProperty("title_template", aVar.i);
                    final String str = this.d;
                    com.xunmeng.pinduoduo.chat.api.foundation.m.a((a) e.this.G(), new com.xunmeng.pinduoduo.chat.api.foundation.c(aVar, jsonObject, str) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.x

                        /* renamed from: a  reason: collision with root package name */
                        private final c.a f9441a;
                        private final JsonObject b;
                        private final String c;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj) {
                            a aVar2 = (a) obj;
                            aVar2.b(r0.h, this.f9441a.j, this.b, this.c);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f9441a = aVar;
                            this.b = jsonObject;
                            this.c = str;
                        }
                    });
                } else {
                    com.xunmeng.pinduoduo.chat.api.foundation.m.a(e.this.b, y.f9442a);
                    com.xunmeng.pinduoduo.chat.api.foundation.m.a((a) e.this.G(), z.f9443a);
                }
            } catch (Exception e) {
                PLog.logE("LegoPresenter", com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.e
    public boolean handleEvent(final Event event) {
        if (event == null) {
            return false;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("common_load_fail_retry", event.name)) {
            if (G() != 0) {
                ((a) G()).h();
            }
            l();
            return true;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("popup_container_back_press", event.name)) {
            C();
        }
        return O(new com.xunmeng.pinduoduo.arch.foundation.a.c(event) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.f

            /* renamed from: a  reason: collision with root package name */
            private final Event f9424a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Boolean valueOf;
                valueOf = Boolean.valueOf(((com.xunmeng.pinduoduo.chat.foundation.baseComponent.d) obj).dispatchEvent(this.f9424a));
                return valueOf;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9424a = event;
            }
        }, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject d(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    private void l() {
        String str = (String) m.a.a(this.k).g(g.f9425a).g(p.f9433a).g(q.f9434a).b();
        JsonObject jsonObject = new JsonObject();
        JsonObject jsonObject2 = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a((String) m.a.a(this.k).g(r.f9435a).g(s.f9436a).g(t.f9437a).b(), JsonObject.class);
        JsonObject jsonObject3 = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a((String) m.a.a(this.k).g(u.f9438a).g(v.f9439a).g(w.f9440a).b(), JsonObject.class);
        JsonObject jsonObject4 = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a((String) m.a.a(this.k).g(h.f9426a).g(i.f9427a).g(j.f9428a).b(), JsonObject.class);
        jsonObject.addProperty("name", str);
        jsonObject.add("params", jsonObject2);
        ((com.xunmeng.pinduoduo.chat.biz.lego.c) H()).a(str, jsonObject.toString(), new AnonymousClass1(jsonObject2, jsonObject3, jsonObject4, str));
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.b.e
    public void a() {
        boolean z = false;
        try {
            JsonObject jsonObject = (JsonObject) m.a.a(this.k).g(k.f9429a).g(l.f9430a).g(m.f9431a).g(n.f9432a).b();
            if (jsonObject != null && jsonObject.has("hide_lego_loading")) {
                z = jsonObject.get("hide_lego_loading").getAsBoolean();
            }
        } catch (Exception e) {
            PLog.logE("LegoPresenter", com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
        }
        if (!z) {
            N(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.o
                private final e b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.c((a) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }
        l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(a aVar) {
        com.xunmeng.pinduoduo.chat.biz.lego.a aVar2 = new com.xunmeng.pinduoduo.chat.biz.lego.a(aVar);
        this.b = aVar2;
        aVar2.c();
    }

    public e(a aVar, com.xunmeng.pinduoduo.chat.biz.lego.c cVar, BaseProps baseProps) {
        super(aVar, cVar);
        this.k = baseProps;
    }
}
