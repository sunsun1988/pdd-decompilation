package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.ChatLegoFloatLayerFragment;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class as extends e {
    private boolean j(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar, Message message) {
        JsonObject jsonObject;
        JsonObject params = getParams();
        if (params == null || (jsonObject = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.basekit.util.l.j(params, "layer_params"), JsonObject.class)) == null) {
            return true;
        }
        ChatLegoFloatLayerFragment chatLegoFloatLayerFragment = new ChatLegoFloatLayerFragment();
        Bundle bundle = new Bundle();
        String j = com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, "name");
        bundle.putString("name", j);
        JsonObject jsonObject2 = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, EditAndPublishJsService.LEGO_REQUEST_NAME_DATA), JsonObject.class);
        if (jsonObject2 == null) {
            return true;
        }
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_mall_evaluation_wrap_height_5830", true) && TextUtils.equals(j, "mall-evaluation-detail-page")) {
            bundle.putString("layout_height", "wrap_content");
        }
        JsonObject g = com.xunmeng.pinduoduo.basekit.util.l.g(params, "layer_uinfos");
        if (g != null) {
            bundle.putString("userInfo", com.xunmeng.pinduoduo.chat.api.foundation.f.e(g));
        }
        if (aVar.e() instanceof com.aimi.android.common.interfaces.c) {
            com.aimi.android.common.interfaces.c cVar = (com.aimi.android.common.interfaces.c) aVar.e();
            if (cVar.getPageContext() != null) {
                jsonObject2.addProperty("page_sn", (String) com.xunmeng.pinduoduo.aop_defensor.l.h(cVar.getPageContext(), "page_sn"));
            }
        }
        bundle.putString("params", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject2));
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_pull_layer_close_keyboard_other_5970", true)) {
            Message0 message0 = new Message0();
            message0.name = "hide_keyboard_and_panel_event";
            MessageCenter.getInstance().send(message0);
        }
        chatLegoFloatLayerFragment.setArguments(bundle);
        chatLegoFloatLayerFragment.g(aVar);
        chatLegoFloatLayerFragment.o(aVar.e(), aVar.g(), "legoHalfLayerFragment");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    public boolean a(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.b bVar, Message message) {
        if (!com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_lego_layer_click_action_5620", true)) {
            return false;
        }
        return j(bVar, message);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    public boolean g(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.d dVar, Message message) {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_sdk_lego_half_layer_click_action_5820", true) && j(dVar, message)) {
            return true;
        }
        return false;
    }
}
