package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class cu extends e {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    public boolean g(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.d dVar, Message message) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("lego_template_name", "question-alert");
            jSONObject.put("lego_data", com.xunmeng.pinduoduo.chat.api.foundation.f.e(getParams()));
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("conv_id", dVar.n.uid);
            jsonObject.addProperty("chat_type_id", Integer.valueOf(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().e(dVar.k).e()));
            jSONObject.put("lego_user_info", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject));
            jSONObject.put("activity_style_", 1);
            new com.xunmeng.pinduoduo.api_router.interfaces.d(dVar.e(), "message_box_menu_alert.html").s(jSONObject).r();
        } catch (Exception e) {
            PLog.e("QuestionsOptionsClickAction", "question options click action error: ", e);
        }
        return true;
    }
}
