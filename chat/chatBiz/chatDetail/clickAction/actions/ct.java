package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ClickAction;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ct extends e {
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    protected void b(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar, Message message) {
        j(aVar, this, true);
    }

    public static void j(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar, ClickAction clickAction, boolean z) {
        int q = com.xunmeng.pinduoduo.basekit.util.l.q(clickAction.getParams(), "is_history_group");
        String j = com.xunmeng.pinduoduo.basekit.util.l.j(clickAction.getParams(), "group_order_id");
        String j2 = com.xunmeng.pinduoduo.basekit.util.l.j(clickAction.getParams(), "oak_stage");
        JsonObject g = com.xunmeng.pinduoduo.basekit.util.l.g(clickAction.getParams(), "refer_context");
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "is_history_group", String.valueOf(q));
        if (!TextUtils.isEmpty(j)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "group_order_id", j);
        }
        if (!TextUtils.isEmpty(j2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "oak_stage", j2);
        }
        if (g != null) {
            for (Map.Entry<String, JsonElement> entry : g.entrySet()) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, entry.getKey(), com.xunmeng.pinduoduo.basekit.util.l.b(entry.getValue()));
            }
        }
        HashMap hashMap2 = new HashMap();
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_pop_sku_oc_map_6100", true) && clickAction.getParams() != null) {
            for (Map.Entry<String, JsonElement> entry2 : clickAction.getParams().entrySet()) {
                if (entry2 != null && !TextUtils.isEmpty(entry2.getKey()) && entry2.getKey().startsWith("_oc_")) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, entry2.getKey(), com.xunmeng.pinduoduo.basekit.util.l.j(clickAction.getParams(), entry2.getKey()));
                }
            }
        }
        com.xunmeng.pinduoduo.chat.biz.e.a aVar2 = new com.xunmeng.pinduoduo.chat.biz.e.a(aVar.e(), aVar.f9893a, hashMap, clickAction.getValue("goods_id"));
        if (z) {
            aVar2.e(clickAction.getValue("source_channel"), clickAction.getValue("sku_id"), hashMap2);
        } else {
            aVar2.d();
        }
    }
}
