package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg;

import com.aimi.android.common.util.RandomUtils;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.resourceGif.ResourceGifManager;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ResourceGifMessage extends DefaultMessage {
    private void prepare(String str, Message message, com.xunmeng.pinduoduo.chat.api.foundation.g<Message> gVar) {
        JsonObject jsonObject = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(message.getMessageBody(), JsonObject.class);
        if (jsonObject.get("info") != null) {
            JsonObject asJsonObject = jsonObject.get("info").getAsJsonObject();
            if (asJsonObject.get("id") != null) {
                int nextInt = RandomUtils.getInstance().nextInt(ResourceGifManager.a().b(asJsonObject.get("id").getAsString()).getIndexListSize());
                if (asJsonObject.has("index")) {
                    asJsonObject.remove("index");
                }
                asJsonObject.addProperty("index", Integer.valueOf(nextInt));
                if (jsonObject.has("info")) {
                    jsonObject.remove("info");
                }
                jsonObject.add("info", asJsonObject);
                message.setMessageBody(com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject));
                gVar.a(message);
                return;
            }
        }
        gVar.b("message error : " + com.xunmeng.pinduoduo.chat.api.foundation.f.e(message), null);
    }

    @Override // com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.DefaultMessage, com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message
    public void prepare(String str, com.xunmeng.pinduoduo.chat.api.foundation.g<Message> gVar) {
        prepare(str, this, gVar);
    }
}
