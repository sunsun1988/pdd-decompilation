package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class dx extends e {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    public boolean a(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.b bVar, Message message) {
        final boolean z;
        JsonObject params = getParams();
        if (params != null && params.has(PayChannel.IconContentVO.TYPE_TEXT)) {
            final boolean z2 = false;
            if (params.has("clear") && params.get("clear").getAsBoolean()) {
                z = true;
            } else {
                z = false;
            }
            if (params.has("addBlank") && params.get("addBlank").getAsBoolean()) {
                z2 = true;
            }
            bVar.j(Event.obtain("input_panel_input_text", params.get(PayChannel.IconContentVO.TYPE_TEXT).getAsString(), new HashMap<String, Object>(z, z2) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.ShowInputBoxClickAction$1
                final /* synthetic */ boolean val$addBlank;
                final /* synthetic */ boolean val$clear;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.val$clear = z;
                    this.val$addBlank = z2;
                    put("clear", Boolean.valueOf(z));
                    put("addBlank", Boolean.valueOf(z2));
                }
            }));
        }
        return true;
    }
}
