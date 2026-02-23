package com.xunmeng.pinduoduo.chat.biz.lego.messageBoxAlert;

import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.biz.lego.c;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.BaseProps;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class h extends com.xunmeng.pinduoduo.chat.foundation.baseComponent.b.a<com.xunmeng.pinduoduo.chat.biz.lego.c, a> {
    private BaseProps f;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.biz.lego.messageBoxAlert.h$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.chat.foundation.baseComponent.b<c.a> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f9502a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ boolean i;

        AnonymousClass1(String str, String str2, String str3, String str4, String str5, boolean z) {
            this.f9502a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
            this.e = str5;
            this.i = z;
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.b
        public void f() {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(h.this.G(), t.f9514a);
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.b
        public void g(final String str, final Object obj) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(h.this.G(), u.f9515a);
            final boolean z = this.i;
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(h.this.G(), new com.xunmeng.pinduoduo.chat.api.foundation.c(str, obj, z) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.messageBoxAlert.v

                /* renamed from: a  reason: collision with root package name */
                private final String f9516a;
                private final Object b;
                private final boolean c;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj2) {
                    ((a) obj2).c(this.f9516a, this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9516a = str;
                    this.b = obj;
                    this.c = z;
                }
            });
            ToastUtil.showCustomToast(ImString.getString((int) R.string.app_chat_like_network_error));
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.b
        /* renamed from: k */
        public void h(final c.a aVar) {
            JsonObject jsonObject = aVar.e;
            final JsonObject jsonObject2 = new JsonObject();
            jsonObject2.add("legoData", (JsonElement) com.xunmeng.pinduoduo.chat.api.foundation.f.a(this.f9502a, JsonObject.class));
            jsonObject2.add("apiData", jsonObject);
            jsonObject2.add("apiParam", (JsonElement) com.xunmeng.pinduoduo.chat.api.foundation.f.a(this.b, JsonObject.class));
            jsonObject2.add("userInfo", (JsonElement) com.xunmeng.pinduoduo.chat.api.foundation.f.a(this.c, JsonObject.class));
            jsonObject2.addProperty("type", aVar.f);
            jsonObject2.add("pageInfo", (JsonElement) com.xunmeng.pinduoduo.chat.api.foundation.f.a(this.d, JsonObject.class));
            a G = h.this.G();
            if (!TextUtils.isEmpty(aVar.h)) {
                final String str = this.e;
                com.xunmeng.pinduoduo.chat.api.foundation.m.a(G, new com.xunmeng.pinduoduo.chat.api.foundation.c(aVar, jsonObject2, str) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.messageBoxAlert.q

                    /* renamed from: a  reason: collision with root package name */
                    private final c.a f9511a;
                    private final JsonObject b;
                    private final String c;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        a aVar2 = (a) obj;
                        aVar2.b(r0.h, this.f9511a.j, this.b, this.c);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f9511a = aVar;
                        this.b = jsonObject2;
                        this.c = str;
                    }
                });
                return;
            }
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(h.this.G(), r.f9512a);
            final boolean z = this.i;
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(h.this.G(), new com.xunmeng.pinduoduo.chat.api.foundation.c(z) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.messageBoxAlert.s

                /* renamed from: a  reason: collision with root package name */
                private final boolean f9513a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((a) obj).c(null, null, this.f9513a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9513a = z;
                }
            });
            ToastUtil.showCustomToast(ImString.getString((int) R.string.app_chat_like_network_error));
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.e
    public boolean handleEvent(final Event event) {
        if (event == null) {
            return false;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("common_load_fail_retry", event.name)) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(G(), i.f9503a);
            g();
            return true;
        }
        return O(new com.xunmeng.pinduoduo.arch.foundation.a.c(event) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.messageBoxAlert.j

            /* renamed from: a  reason: collision with root package name */
            private final Event f9504a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Boolean valueOf;
                valueOf = Boolean.valueOf(((com.xunmeng.pinduoduo.chat.foundation.baseComponent.d) obj).dispatchEvent(this.f9504a));
                return valueOf;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9504a = event;
            }
        }, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject b(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    private void g() {
        JsonObject jsonObject = (JsonObject) m.a.a(this.f).g(k.f9505a).g(l.f9506a).g(m.f9507a).g(n.f9508a).g(o.f9509a).b();
        boolean t = com.xunmeng.pinduoduo.basekit.util.l.t(jsonObject, "close_when_error", true);
        boolean g = com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, "need_white_background"));
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_lego_set_page_white_background_60700", true) && g && G() != null) {
            ((w) G()).j();
        }
        String j = com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, "lego_template_name");
        String j2 = com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, "lego_param");
        String j3 = com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, "lego_data");
        String j4 = com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, "lego_user_info");
        String e = com.xunmeng.pinduoduo.chat.api.foundation.f.e(com.xunmeng.pinduoduo.chat.chatBiz.a.a.b().m());
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("name", j);
        jsonObject2.add("params", (JsonElement) com.xunmeng.pinduoduo.chat.api.foundation.f.a(j2, JsonObject.class));
        H().a(j, com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject2), new AnonymousClass1(j3, j2, j4, e, j, t));
    }

    public h(a aVar, com.xunmeng.pinduoduo.chat.biz.lego.c cVar, BaseProps baseProps) {
        super(aVar, cVar);
        this.f = baseProps;
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.b.e
    public void a() {
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(G(), p.f9510a);
        g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ForwardProps c(Object obj) {
        return (ForwardProps) obj;
    }
}
