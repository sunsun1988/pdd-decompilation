package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.ChatLegoFloatLayerFragment;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class at extends e {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    public boolean a(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.b bVar, Message message) {
        JsonObject params = getParams();
        if (params == null) {
            return true;
        }
        JsonObject g = com.xunmeng.pinduoduo.basekit.util.l.g(params, "lego_params");
        if (g == null) {
            g = new JsonObject();
        }
        String j = com.xunmeng.pinduoduo.basekit.util.l.j(params, "lego_name");
        if (TextUtils.isEmpty(j)) {
            return true;
        }
        ChatLegoFloatLayerFragment chatLegoFloatLayerFragment = new ChatLegoFloatLayerFragment();
        Bundle bundle = new Bundle();
        bundle.putString("name", j);
        JsonObject g2 = com.xunmeng.pinduoduo.basekit.util.l.g(params, "lego_user_info");
        if (g2 != null) {
            bundle.putString("userInfo", com.xunmeng.pinduoduo.chat.api.foundation.f.e(g2));
        }
        if (bVar.e() instanceof com.aimi.android.common.interfaces.c) {
            com.aimi.android.common.interfaces.c cVar = (com.aimi.android.common.interfaces.c) bVar.e();
            if (cVar.getPageContext() != null) {
                g.addProperty("page_sn", (String) com.xunmeng.pinduoduo.aop_defensor.l.h(cVar.getPageContext(), "page_sn"));
            }
        }
        bundle.putString("params", com.xunmeng.pinduoduo.chat.api.foundation.f.e(g));
        bundle.putString("identifier", com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(2));
        bundle.putString("self_uid", com.aimi.android.common.auth.b.g());
        bundle.putString(GroupMemberFTSPO.UID, bVar.m());
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_pull_layer_close_keyboard_other_5970", true)) {
            Message0 message0 = new Message0();
            message0.name = "hide_keyboard_and_panel_event";
            MessageCenter.getInstance().send(message0);
        }
        chatLegoFloatLayerFragment.setArguments(bundle);
        chatLegoFloatLayerFragment.g(bVar);
        chatLegoFloatLayerFragment.o(bVar.e(), bVar.g(), "legoHalfLayerFragment");
        return true;
    }
}
