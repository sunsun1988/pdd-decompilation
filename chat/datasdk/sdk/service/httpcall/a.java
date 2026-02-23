package com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall;

import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static f c = new f();
    private String b;

    public void a(String str, String str2, boolean z, final com.xunmeng.pinduoduo.chat.api.foundation.g<String> gVar) {
        JsonObject jsonObject = new JsonObject();
        HashMap<String, String> b = com.xunmeng.pinduoduo.aj.c.b();
        String str3 = "mark_delete";
        if (com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.b).f().isIdentifierMaicai(this.b)) {
            l.K(b, "User-Type", "1");
            jsonObject.addProperty("chatTypeId", Integer.valueOf(com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.b).f().getChatTypeId(this.b)));
            jsonObject.addProperty("msgId", str2);
            jsonObject.addProperty("convUid", str);
            str3 = "conv/mark_delete";
        } else {
            jsonObject.addProperty("cmd", "mark_delete");
            jsonObject.addProperty("keep_conv", Boolean.valueOf(z));
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty(GroupMemberFTSPO.UID, str);
            jsonObject2.addProperty("msg_id", str2);
            jsonObject2.addProperty("chat_type_id", Integer.valueOf(com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.b).f().getChatTypeId(this.b)));
            jsonObject.add("conversation", jsonObject2);
        }
        c.b(jsonObject, e.a(str3, this.b), b, new com.xunmeng.pinduoduo.chat.api.foundation.g<String>() { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.a.1
            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
            public void b(String str4, Object obj) {
                com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("ConvDeleteHttpCall", "error " + str4);
                gVar.b(str4, obj);
            }

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
            /* renamed from: e */
            public void a(String str4) {
                com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.a("ConvDeleteHttpCall", "response " + str4);
                gVar.a(str4);
            }
        });
    }

    public a(String str) {
        this.b = str;
    }
}
