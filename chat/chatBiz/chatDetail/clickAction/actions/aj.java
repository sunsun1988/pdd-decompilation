package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.ChatLegoFloatLayerFragment;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class aj extends e {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    public boolean a(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.b bVar, Message message) {
        JsonElement jsonElement;
        String str = (String) m.b.a(getParams()).g(ak.f9906a).g(al.f9907a).c(com.pushsdk.a.d);
        if (TextUtils.equals(str, "all")) {
            ChatLegoFloatLayerFragment chatLegoFloatLayerFragment = new ChatLegoFloatLayerFragment();
            Bundle bundle = new Bundle();
            bundle.putString("name", "mall-logistics-list-page");
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("mall_id", bVar.m());
            bundle.putString("params", jsonObject.toString());
            chatLegoFloatLayerFragment.setArguments(bundle);
            chatLegoFloatLayerFragment.g(bVar);
            chatLegoFloatLayerFragment.o(bVar.e(), bVar.g(), "LegoRefundDialogFragment");
            return true;
        } else if (TextUtils.equals(str, "refund")) {
            ChatLegoFloatLayerFragment chatLegoFloatLayerFragment2 = new ChatLegoFloatLayerFragment();
            Bundle bundle2 = new Bundle();
            String m = bVar.m();
            bundle2.putString("mallId", m);
            bundle2.putString("name", "refund-list-page");
            JsonObject jsonObject2 = new JsonObject();
            try {
                jsonObject2.addProperty("mall_id", m);
                jsonObject2.addProperty("type", "refund");
            } catch (Exception e) {
                PLog.logE("CommonOrderListClickAction", "paramJson " + com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
            }
            bundle2.putString("params", jsonObject2.toString());
            JsonObject jsonObject3 = new JsonObject();
            try {
                if (getParams() != null && (jsonElement = getParams().get("item_rules")) != null) {
                    jsonObject3.add("item_rules", jsonElement);
                }
            } catch (Exception e2) {
                PLog.logE("CommonOrderListClickAction", "execute " + com.xunmeng.pinduoduo.aop_defensor.l.s(e2), "0");
            }
            bundle2.putString("userInfo", jsonObject3.toString());
            chatLegoFloatLayerFragment2.setArguments(bundle2);
            chatLegoFloatLayerFragment2.g(bVar);
            chatLegoFloatLayerFragment2.o(bVar.e(), bVar.g(), "LegoRefundDialogFragment");
            return true;
        } else {
            com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.c.g(bVar, com.xunmeng.pinduoduo.chat.foundation.utils.n.e() + "?mall_id=" + getValue("mall_id"), getName(), null, getParams().toString(), null);
            return true;
        }
    }
}
