package com.xunmeng.pinduoduo.chat.mallsdk.httpCall.a;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrap;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.mallsdk.httpCall.a.a;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.mallsdk.httpCall.a.a$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1<T> extends NetworkWrap.a<T> {
        final /* synthetic */ InterfaceC0543a e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Class cls, InterfaceC0543a interfaceC0543a) {
            super(cls);
            this.e = interfaceC0543a;
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrap.a
        public void a(final NetworkWrap.b bVar, final T t) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.e, new com.xunmeng.pinduoduo.chat.api.foundation.c(bVar, t) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.httpCall.a.e

                /* renamed from: a  reason: collision with root package name */
                private final NetworkWrap.b f11862a;
                private final Object b;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((a.InterfaceC0543a) obj).a(this.f11862a, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11862a = bVar;
                    this.b = t;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrap.a
        public void c(NetworkWrap.b bVar, JsonElement jsonElement) {
            if ((jsonElement instanceof JsonObject) && TextUtils.equals((String) m.b.a(((JsonObject) jsonElement).get("result")).g(d.f11861a).b(), "fail")) {
                bVar = new NetworkWrap.b(-1L, ImString.getString((int) R.string.app_chat_like_network_error));
            }
            super.c(bVar, jsonElement);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.mallsdk.httpCall.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public interface InterfaceC0543a<T> {
        void a(NetworkWrap.b bVar, T t);
    }

    public static <T> void a(String str, JsonObject jsonObject, Class<T> cls, InterfaceC0543a<T> interfaceC0543a) {
        jsonObject.addProperty("cmd", str);
        NetworkWrap.c("/api/rainbow/chat/" + str, jsonObject, new AnonymousClass1(cls, interfaceC0543a));
    }

    public static <T> void b(JsonObject jsonObject, Class<T> cls, InterfaceC0543a<T> interfaceC0543a) {
        String str = (String) m.b.a(jsonObject.get("cmd")).g(b.f11859a).b();
        if (TextUtils.isEmpty(str)) {
            final NetworkWrap.b bVar = new NetworkWrap.b(-1L, "missing params");
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(interfaceC0543a, new com.xunmeng.pinduoduo.chat.api.foundation.c(bVar) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.httpCall.a.c

                /* renamed from: a  reason: collision with root package name */
                private final NetworkWrap.b f11860a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((a.InterfaceC0543a) obj).a(this.f11860a, null);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11860a = bVar;
                }
            });
            return;
        }
        a(str, jsonObject, cls, interfaceC0543a);
    }
}
