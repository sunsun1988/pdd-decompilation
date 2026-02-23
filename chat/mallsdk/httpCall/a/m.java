package com.xunmeng.pinduoduo.chat.mallsdk.httpCall.a;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.entity.chat.RichText;
import com.xunmeng.pinduoduo.chat.base.c.r;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class m {
    private boolean c = true;
    private com.xunmeng.pinduoduo.chat.mallsdk.httpCall.networkservice.a d;

    private int e(LstMessage lstMessage, String str, com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b<com.xunmeng.pinduoduo.chat.mallsdk.httpCall.c.a> bVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cmd", "send_message");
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
        if (lstMessage.getContext() != null) {
            jSONObject2.put("context", JSONFormatUtils.jsonElementToJSONObject(lstMessage.getContext()));
        }
        if (lstMessage.getBizContext() != null && com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_mall_send_biz_context_5780", true)) {
            jSONObject2.put("biz_context", JSONFormatUtils.jsonElementToJSONObject(lstMessage.getBizContext()));
        }
        if (!TextUtils.isEmpty(str)) {
            jSONObject.put("refer_order_sn", str);
        }
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_send_msg_with_raw_msg_5750", true) && lstMessage.getRawMsg() != null) {
            jSONObject2.put("raw_msg", JSONFormatUtils.jsonElementToJSONObject(com.xunmeng.pinduoduo.chat.api.foundation.f.f(lstMessage.getRawMsg())));
        }
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_send_msg_with_quote_msg_6030", true) && lstMessage.getQuoteMsg() != null) {
            jSONObject2.put("quote_msg", JSONFormatUtils.jsonElementToJSONObject(lstMessage.getQuoteMsg()));
        }
        jSONObject.put("message", jSONObject2);
        if (lstMessage.getQuoteMsg() != null && lstMessage.getQuoteMsg().has("msg_id")) {
            jSONObject.put("quote_msg_id", lstMessage.getQuoteMsg().get("msg_id").getAsString());
        }
        jSONObject.put("version", 2);
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r.a(), lstMessage.getMallId())) {
            jSONObject.put("login_app_id", com.xunmeng.pinduoduo.api_login.b.a.a().b().l());
            jSONObject.put("login_pdd_id", com.xunmeng.pinduoduo.basekit.a.b.b().e());
        }
        jSONObject.put("anti_content", g());
        jSONObject.put("user_agent", com.xunmeng.pinduoduo.basekit.a.b.b().b());
        if (!TextUtils.isEmpty(lstMessage.getRefer_page_name())) {
            jSONObject.put("refer_page_name", lstMessage.getRefer_page_name());
        }
        if (!TextUtils.isEmpty(lstMessage.getJumpFromMall())) {
            jSONObject.put("jump_from_mall", lstMessage.getJumpFromMall());
        }
        int type = lstMessage.getType();
        if (type != 0) {
            if (type != 1) {
                if (type != 5) {
                    if (type != 6) {
                        if (type != 14) {
                            if (type != 42) {
                                JsonObject info = lstMessage.getInfo();
                                if (info != null) {
                                    jSONObject2.put("info", com.xunmeng.pinduoduo.aop_defensor.k.a(info.toString()));
                                }
                                return f(jSONObject, bVar);
                            }
                            if (lstMessage.getInfo() != null) {
                                jSONObject2.put("info", com.xunmeng.pinduoduo.aop_defensor.k.a(lstMessage.getInfo().toString()));
                            }
                            return f(jSONObject, bVar);
                        }
                        JsonObject info2 = lstMessage.getInfo();
                        if (info2 != null) {
                            jSONObject2.put("info", com.xunmeng.pinduoduo.aop_defensor.k.a(info2.toString()));
                        }
                        return f(jSONObject, bVar);
                    }
                    RichText rich_text = lstMessage.getRich_text();
                    if (rich_text != null) {
                        jSONObject2.put("rich_text", com.xunmeng.pinduoduo.aop_defensor.k.a(new Gson().toJson(rich_text)));
                    }
                    return f(jSONObject, bVar);
                }
                JsonObject info3 = lstMessage.getInfo();
                if (info3 != null) {
                    jSONObject2.put("info", com.xunmeng.pinduoduo.aop_defensor.k.a(info3.toString()));
                }
                return f(jSONObject, bVar);
            }
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("width", lstMessage.getSize().getWidth());
            jSONObject5.put("height", lstMessage.getSize().getHeight());
            jSONObject5.put("image_size", lstMessage.getSize().getImage_size());
            jSONObject2.put("size", jSONObject5);
            if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_mall_image_origin_param_5680", true)) {
                JsonObject info4 = lstMessage.getInfo();
                if (info4 == null) {
                    info4 = new JsonObject();
                }
                info4.addProperty("original", Boolean.valueOf(lstMessage.isRaw()));
                jSONObject2.put("info", com.xunmeng.pinduoduo.aop_defensor.k.a(info4.toString()));
            }
            return f(jSONObject, bVar);
        }
        JsonObject info5 = lstMessage.getInfo();
        if (info5 != null && lstMessage.getSub_type() != -1) {
            jSONObject2.put("sub_type", lstMessage.getSub_type());
            jSONObject2.put("info", com.xunmeng.pinduoduo.aop_defensor.k.a(info5.toString()));
        }
        return f(jSONObject, bVar);
    }

    private int f(JSONObject jSONObject, final com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b<com.xunmeng.pinduoduo.chat.mallsdk.httpCall.c.a> bVar) {
        return this.d.a(jSONObject, new com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b<JSONObject>() { // from class: com.xunmeng.pinduoduo.chat.mallsdk.httpCall.a.m.1
            @Override // com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b
            /* renamed from: c */
            public void g(JSONObject jSONObject2) {
                m.this.b(jSONObject2, bVar);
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

    private String g() {
        if (this.c) {
            try {
                return com.xunmeng.pinduoduo.secure_interface.d.a().g(NewBaseApplication.getContext(), Long.valueOf(TimeStamp.getRealLocalTimeV2()));
            } catch (Throwable unused) {
                this.c = false;
                return com.pushsdk.a.d;
            }
        }
        return com.pushsdk.a.d;
    }

    public void b(JSONObject jSONObject, com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b<com.xunmeng.pinduoduo.chat.mallsdk.httpCall.c.a> bVar) {
        int i;
        com.xunmeng.pinduoduo.chat.mallsdk.b.a.a("SendMessageModel", "doMessageAck");
        String optString = jSONObject.optString("result");
        int optInt = jSONObject.optInt("request_id");
        String optString2 = jSONObject.optString("msg_id");
        String optString3 = jSONObject.optString("signature");
        long optLong = jSONObject.optLong("ts");
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("ok", optString)) {
            i = 1;
        } else {
            i = 2;
        }
        int optInt2 = jSONObject.optInt("status", 0);
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("ok", optString)) {
            com.xunmeng.pinduoduo.chat.mallsdk.httpCall.c.a aVar = new com.xunmeng.pinduoduo.chat.mallsdk.httpCall.c.a();
            aVar.b = optString2;
            aVar.c = optString3;
            aVar.g = optLong;
            aVar.f11871a = optInt;
            aVar.d = i;
            aVar.e = optInt2;
            if (bVar != null) {
                bVar.g(aVar);
            }
        } else {
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.b("SendMessageModel", "send fail.  %s", jSONObject);
            if (bVar != null) {
                bVar.f(1, "response is error");
            }
        }
        Message0 message0 = new Message0();
        message0.name = BotMessageConstants.SEND_MESSAGE_ACK;
        message0.put("status", Integer.valueOf(i));
        message0.put("request_id", Integer.valueOf(optInt));
        message0.put("msg_id", optString2);
        MessageCenter.getInstance().send(message0);
    }

    public m(com.xunmeng.pinduoduo.chat.mallsdk.httpCall.networkservice.a aVar) {
        this.d = aVar;
    }

    public int a(LstMessage lstMessage, String str, com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b<com.xunmeng.pinduoduo.chat.mallsdk.httpCall.c.a> bVar) {
        try {
            return e(lstMessage, str, bVar);
        } catch (Exception e) {
            if (bVar != null) {
                bVar.f(1, "response is error");
            }
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.c("SendMessageModel", com.xunmeng.pinduoduo.aop_defensor.l.s(e));
            com.xunmeng.pinduoduo.apm.crash.core.a.l().x(e);
            return -1;
        }
    }
}
