package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class dj extends dc {
    private void p(JsonObject jsonObject, String str) {
        String value = getValue("method_name");
        String value2 = getValue("method_param");
        int intValue = getIntValue("need_save");
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("method_name", value);
        jsonObject2.addProperty("need_save", Integer.valueOf(intValue));
        if (!TextUtils.isEmpty(value2)) {
            jsonObject2.addProperty("method_param", value2);
        }
        if (!TextUtils.isEmpty(str)) {
            jsonObject2.addProperty("logistics_id", str);
        }
        if (jsonObject != null) {
            jsonObject2.add("message", jsonObject);
        }
        com.xunmeng.pinduoduo.chat.mallsdk.httpCall.a.a.a("send_cmd_hide", jsonObject2, JsonObject.class, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.dc, com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    public boolean a(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.b bVar, Message message) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072UY", "0");
        if (getIntValue("need_sync") == 1) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Vo", "0");
            j(bVar, message);
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Vu", "0");
            com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a.a.c(this, bVar.l);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.dc, com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    public boolean g(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.d dVar, Message message) {
        String value = getValue(LiveChatRichSpan.CONTENT_TYPE_CONTENT);
        if (TextUtils.isEmpty(value)) {
            p(null, null);
            return true;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(LiveChatRichSpan.CONTENT_TYPE_CONTENT, value);
        jsonObject.addProperty("type", (Number) 0);
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty(GroupMemberFTSPO.UID, dVar.l);
        JsonObject jsonObject3 = new JsonObject();
        jsonObject3.addProperty(GroupMemberFTSPO.UID, dVar.m);
        jsonObject.add("from", jsonObject3);
        jsonObject.add("to", jsonObject2);
        p(jsonObject, null);
        return true;
    }
}
