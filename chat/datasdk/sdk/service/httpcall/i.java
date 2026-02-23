package com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall;

import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class i {
    private static boolean b = true;
    private static f c = new f();

    public static void a(Message message, String str, final com.xunmeng.pinduoduo.chat.api.foundation.g<JsonObject> gVar) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("cmd", "send_message");
        JsonObject jsonObject2 = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(message.getMessageBody(), JsonObject.class);
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_use_new_forward_6110", true)) {
            jsonObject2.remove("msg_id");
        }
        jsonObject2.addProperty("type", Integer.valueOf(message.getType()));
        JsonObject jsonObject3 = new JsonObject();
        if (com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(str).f().isIdentifierMaicai(str)) {
            jsonObject3.addProperty("host_id", message.getTo());
        } else {
            jsonObject3.addProperty(GroupMemberFTSPO.UID, message.getTo());
        }
        JsonObject jsonObject4 = new JsonObject();
        jsonObject4.addProperty(GroupMemberFTSPO.UID, message.getFrom());
        jsonObject2.add("from", jsonObject4);
        jsonObject2.add("to", jsonObject3);
        jsonObject2.addProperty("client_msg_id", message.getClientMsgId());
        jsonObject2.addProperty("chat_type_id", Integer.valueOf(com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(str).f().getChatTypeId(str)));
        jsonObject.add("message", jsonObject2);
        jsonObject.addProperty("chatTypeId", Integer.valueOf(com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(str).f().getChatTypeId(str)));
        jsonObject.addProperty("clientMsgId", message.getClientMsgId());
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_add_quote_msg_6030", false) && jsonObject2.has("quote_msg")) {
            jsonObject.add("quote_msg", jsonObject2.get("quote_msg").getAsJsonObject());
        }
        jsonObject.addProperty("version", (Number) 2);
        jsonObject.addProperty("anti_content", d());
        jsonObject.addProperty("user_agent", com.xunmeng.pinduoduo.basekit.a.b.b().b());
        HashMap<String, String> b2 = com.xunmeng.pinduoduo.aj.c.b();
        if (com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(str).f().isIdentifierMaicai(str)) {
            l.K(b2, "User-Type", "1");
        }
        f fVar = c;
        fVar.b(jsonObject, com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/prairie/chat/message/send_message", com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.group.f.a(), new com.xunmeng.pinduoduo.chat.api.foundation.g<String>() { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.i.1
            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
            public void b(String str2, Object obj) {
                com.xunmeng.pinduoduo.chat.api.foundation.g.this.b(str2, obj);
            }

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
            /* renamed from: d */
            public void a(String str2) {
                JsonObject jsonObject5 = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str2, JsonObject.class);
                if (jsonObject5 != null && jsonObject5.get("result") != null) {
                    if (!jsonObject5.get("success").getAsBoolean()) {
                        com.xunmeng.pinduoduo.chat.api.foundation.g.this.b("success false", jsonObject5);
                        return;
                    }
                    com.xunmeng.pinduoduo.chat.api.foundation.g.this.a(jsonObject5.get("result").getAsJsonObject());
                    return;
                }
                com.xunmeng.pinduoduo.chat.api.foundation.g.this.b("object or result empty", jsonObject5);
            }
        });
    }

    private static String d() {
        if (b) {
            try {
                return com.xunmeng.pinduoduo.secure_interface.d.a().g(NewBaseApplication.getContext(), Long.valueOf(TimeStamp.getRealLocalTimeV2()));
            } catch (Throwable unused) {
                b = false;
                return com.pushsdk.a.d;
            }
        }
        return com.pushsdk.a.d;
    }
}
