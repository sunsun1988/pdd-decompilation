package com.xunmeng.pinduoduo.chat.newChat.base.msglist.bubble.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrap;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.newChat.base.msglist.bubble.a.b$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 extends NetworkWrap.a<JsonObject> {
        final /* synthetic */ com.xunmeng.pinduoduo.chat.api.foundation.c e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Class cls, com.xunmeng.pinduoduo.chat.api.foundation.c cVar) {
            super(cls);
            this.e = cVar;
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrap.a
        /* renamed from: g */
        public void a(NetworkWrap.b bVar, JsonObject jsonObject) {
            if (bVar != null) {
                PLog.logI("PDD.BubbleModel", "error: %s", "0", bVar);
                m.b(this.e, c.f12036a);
                return;
            }
            final JsonObject jsonObject2 = (JsonObject) m.b.a(jsonObject).g(d.f12037a).g(e.f12038a).b();
            m.b(this.e, new com.xunmeng.pinduoduo.chat.api.foundation.c(jsonObject2) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.bubble.a.f

                /* renamed from: a  reason: collision with root package name */
                private final JsonObject f12039a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((com.xunmeng.pinduoduo.chat.api.foundation.c) obj).accept(this.f12039a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12039a = jsonObject2;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ JsonObject i(JsonElement jsonElement) {
            if (jsonElement.isJsonObject()) {
                return jsonElement.getAsJsonObject();
            }
            return null;
        }
    }

    public void a(String str, int i, String str2, com.xunmeng.pinduoduo.chat.api.foundation.c<JsonObject> cVar) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("chat_type_id", Integer.valueOf(i));
        jsonObject.addProperty(PayChannel.IconContentVO.TYPE_TEXT, str);
        jsonObject.addProperty("conv_uid", str2);
        NetworkWrap.c("/api/fission/functions/app-chat/url-msg-transform", jsonObject, new AnonymousClass1(JsonObject.class, cVar));
    }
}
