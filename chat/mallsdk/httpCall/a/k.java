package com.xunmeng.pinduoduo.chat.mallsdk.httpCall.a;

import android.text.TextUtils;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class k {
    private com.xunmeng.pinduoduo.chat.mallsdk.httpCall.networkservice.a c;

    private int d(JSONObject jSONObject, final com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b<com.xunmeng.pinduoduo.chat.mallsdk.httpCall.c.a> bVar) {
        return this.c.a(jSONObject, new com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b<JSONObject>() { // from class: com.xunmeng.pinduoduo.chat.mallsdk.httpCall.a.k.1
            @Override // com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b
            /* renamed from: c */
            public void g(JSONObject jSONObject2) {
                k.this.b(jSONObject2, bVar);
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

    public int a(String str, String str2, int i, LstMessage lstMessage, com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b<com.xunmeng.pinduoduo.chat.mallsdk.httpCall.c.a> bVar) {
        if (!TextUtils.isEmpty(str) && lstMessage != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("cmd", "send_cmd");
                jSONObject.put("method_name", str);
                jSONObject.put("need_save", i);
                if (!TextUtils.isEmpty(str2)) {
                    jSONObject.put("method_param", str2);
                }
                if (!TextUtils.isEmpty(lstMessage.getRefer_page_name())) {
                    jSONObject.put("refer_page_name", lstMessage.getRefer_page_name());
                }
                if (!TextUtils.isEmpty(lstMessage.getJumpFromMall())) {
                    jSONObject.put("jump_from_mall", lstMessage.getJumpFromMall());
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(LiveChatRichSpan.CONTENT_TYPE_CONTENT, lstMessage.getContent());
                jSONObject2.put("type", lstMessage.getType());
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(GroupMemberFTSPO.UID, lstMessage.getTo().getUid());
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put(GroupMemberFTSPO.UID, lstMessage.getFrom().getUid());
                jSONObject2.put("from", jSONObject4);
                jSONObject2.put("to", jSONObject3);
                jSONObject2.put("client_msg_id", lstMessage.getClientMsgId());
                jSONObject.put("message", jSONObject2);
                return d(jSONObject, bVar);
            } catch (Exception unused) {
                if (bVar != null) {
                    bVar.f(1, "response is error");
                    return -1;
                }
                return -1;
            }
        } else if (bVar != null) {
            bVar.f(1, "response is error");
            return -1;
        } else {
            return -1;
        }
    }

    public void b(JSONObject jSONObject, com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b<com.xunmeng.pinduoduo.chat.mallsdk.httpCall.c.a> bVar) {
        int i;
        String optString = jSONObject.optString("result");
        int optInt = jSONObject.optInt("request_id");
        String optString2 = jSONObject.optString("msg_id");
        JSONObject optJSONObject = jSONObject.optJSONObject("server_status");
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("ok", optString)) {
            i = 1;
        } else {
            i = 2;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("ok", optString)) {
            com.xunmeng.pinduoduo.chat.mallsdk.httpCall.c.a aVar = new com.xunmeng.pinduoduo.chat.mallsdk.httpCall.c.a();
            aVar.b = optString2;
            aVar.f11871a = optInt;
            aVar.d = i;
            aVar.f = optJSONObject;
            if (bVar != null) {
                bVar.g(aVar);
            }
        } else if (bVar != null) {
            bVar.f(1, "response is error");
        }
        if (2 == i) {
            ToastUtil.showCustomToast(jSONObject.optString("toast_msg"));
        }
    }

    public k(com.xunmeng.pinduoduo.chat.mallsdk.httpCall.networkservice.a aVar) {
        this.c = aVar;
    }
}
