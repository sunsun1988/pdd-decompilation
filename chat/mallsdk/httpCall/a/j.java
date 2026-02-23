package com.xunmeng.pinduoduo.chat.mallsdk.httpCall.a;

import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j {
    private com.xunmeng.pinduoduo.chat.mallsdk.httpCall.networkservice.a c;

    public int a(JSONObject jSONObject, final com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b<com.xunmeng.pinduoduo.chat.mallsdk.httpCall.c.a> bVar) {
        return this.c.a(jSONObject, new com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b<JSONObject>() { // from class: com.xunmeng.pinduoduo.chat.mallsdk.httpCall.a.j.1
            @Override // com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b
            /* renamed from: c */
            public void g(JSONObject jSONObject2) {
                if (jSONObject2 != null && jSONObject2.has("response")) {
                    j.this.b(jSONObject2.optString("response"), jSONObject2);
                    return;
                }
                com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.f(1, "response is error");
                }
            }

            @Override // com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b
            public void f(int i, String str) {
                com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.f(i, str);
                }
            }
        });
    }

    public void b(String str, JSONObject jSONObject) {
        Message0 message0 = new Message0();
        message0.name = str;
        message0.payload = jSONObject;
        MessageCenter.getInstance().send(message0);
    }

    public j(com.xunmeng.pinduoduo.chat.mallsdk.httpCall.networkservice.a aVar) {
        this.c = aVar;
    }
}
