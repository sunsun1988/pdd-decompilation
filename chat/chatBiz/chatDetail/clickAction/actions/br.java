package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import android.os.Bundle;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ClickAction;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.ChatLegoFloatLayerFragment;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.deprecated.chat.dialog.a;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
@Deprecated
/* loaded from: classes3.dex */
public class br extends e {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject j(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject o(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ClickAction p(JsonElement jsonElement) {
        return (ClickAction) com.xunmeng.pinduoduo.chat.api.foundation.f.d(jsonElement, ClickAction.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject r(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject s(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    public boolean a(final com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.b bVar, final Message message) {
        String str = (String) m.b.a(getParams().get("layer_name")).g(bs.f9924a).c(com.pushsdk.a.d);
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("invoice", str)) {
            ChatLegoFloatLayerFragment chatLegoFloatLayerFragment = new ChatLegoFloatLayerFragment();
            Bundle bundle = new Bundle();
            String m = bVar.m();
            bundle.putString("mallId", m);
            JsonObject jsonObject = new JsonObject();
            try {
                jsonObject.addProperty("mallId", m);
            } catch (Exception e) {
                PLog.logE("PopFloatLayerClickAction", com.pushsdk.a.d + com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
            }
            jsonObject.addProperty("onlyUnapply", (Boolean) false);
            bundle.putString("name", "apply-invoice-list-page");
            bundle.putString("params", jsonObject.toString());
            chatLegoFloatLayerFragment.setArguments(bundle);
            chatLegoFloatLayerFragment.g(bVar);
            chatLegoFloatLayerFragment.o(bVar.e(), bVar.g(), "LegoInvoiceDialogFragment");
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("change_address", str)) {
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_change_address_switch_5920", false)) {
                JsonObject jsonObject2 = (JsonObject) m.b.a(getParams().get("layer_params")).g(bt.f9925a).g(cc.f9933a).c(new JsonObject());
                Bundle bundle2 = new Bundle();
                JsonObject jsonObject3 = new JsonObject();
                JsonObject jsonObject4 = new JsonObject();
                bundle2.putString("name", "update-address-list-page");
                jsonObject3.addProperty("order_sn", (String) m.b.a(jsonObject2.get("order_sn")).g(cd.f9934a).c(com.pushsdk.a.d));
                jsonObject4.addProperty("mall_id", bVar.m());
                jsonObject4.add("params", jsonObject2);
                bundle2.putString("params", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject3));
                bundle2.putString("userInfo", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject4));
                com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.b bVar2 = new com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.b(bVar.e(), bundle2);
                com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.ChatLegoFloatLayerDialog");
                bVar2.c(bVar);
                bVar2.f();
                return true;
            }
            ChatLegoFloatLayerFragment chatLegoFloatLayerFragment2 = new ChatLegoFloatLayerFragment();
            Bundle bundle3 = new Bundle();
            String m2 = bVar.m();
            bundle3.putString("mallId", m2);
            bundle3.putString("name", "address-list-page");
            JsonObject jsonObject5 = new JsonObject();
            try {
                jsonObject5.addProperty("mall_id", m2);
            } catch (Exception e2) {
                PLog.logE("PopFloatLayerClickAction", com.xunmeng.pinduoduo.aop_defensor.l.s(e2), "0");
            }
            bundle3.putString("params", jsonObject5.toString());
            JsonObject jsonObject6 = new JsonObject();
            try {
                jsonObject6.addProperty("click_action", com.xunmeng.pinduoduo.chat.api.foundation.f.e(this));
            } catch (Exception e3) {
                PLog.logE("PopFloatLayerClickAction", com.xunmeng.pinduoduo.aop_defensor.l.s(e3), "0");
            }
            bundle3.putString("userInfo", jsonObject6.toString());
            chatLegoFloatLayerFragment2.setArguments(bundle3);
            chatLegoFloatLayerFragment2.g(bVar);
            chatLegoFloatLayerFragment2.o(bVar.e(), bVar.g(), "LegoAddressDialogFragment");
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("mall_coupon", str)) {
            m.b.a(getParams().get("layer_params")).g(ce.f9935a).g(cf.f9936a).g(cg.f9937a).g(ch.f9938a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, bVar, message) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.ci

                /* renamed from: a  reason: collision with root package name */
                private final br f9939a;
                private final com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.b b;
                private final Message c;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f9939a.l(this.b, this.c, (ClickAction) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9939a = this;
                    this.b = bVar;
                    this.c = message;
                }
            });
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("set_body_size", str)) {
            try {
                JsonObject jsonObject7 = (JsonObject) m.b.a(getParams()).g(cj.f9940a).g(bu.f9926a).g(bv.f9927a).b();
                jsonObject7.addProperty("msg_id", (String) m.b.a(message).g(bw.f9928a).b());
                jsonObject7.addProperty("mall_id", bVar.m());
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("activity_style_", 1);
                jSONObject.put("lego_template_name", "user-size-setting");
                jSONObject.put("lego_data", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject7));
                new com.xunmeng.pinduoduo.api_router.interfaces.d(bVar.e(), "message_box_menu_alert.html").s(jSONObject).r();
            } catch (JSONException e4) {
                PLog.e("PopFloatLayerClickAction", "set body size error, ", e4);
            }
        } else {
            PLog.logW(com.pushsdk.a.d, "\u0005\u00072Va\u0005\u0007%s", "0", str);
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(final com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.b bVar, final Message message, final ClickAction clickAction) {
        com.xunmeng.pinduoduo.deprecated.chat.dialog.a aVar = new com.xunmeng.pinduoduo.deprecated.chat.dialog.a(bVar.e(), null, new a.InterfaceC0611a(bVar, clickAction, message) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.cb
            private final com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.b b;
            private final ClickAction c;
            private final Message d;

            @Override // com.xunmeng.pinduoduo.deprecated.chat.dialog.a.InterfaceC0611a
            public void a() {
                this.b.d(this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = bVar;
                this.c = clickAction;
                this.d = message;
            }
        });
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.deprecated.chat.dialog.CouponObtainConfirmDialog");
        aVar.d = com.xunmeng.pinduoduo.aop_defensor.p.c((Long) m.b.a(getParams().get("layer_params")).g(bx.f9929a).g(by.f9930a).g(bz.f9931a).g(ca.f9932a).b());
        aVar.show();
    }
}
