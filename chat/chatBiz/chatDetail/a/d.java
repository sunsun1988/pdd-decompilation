package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a;

import android.text.TextUtils;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.chat.api.foundation.d;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.api.service.mallchat.MallSendMessageBean;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a.d;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Size;
import com.xunmeng.pinduoduo.chat.mallsdk.model.MMessage;
import com.xunmeng.pinduoduo.deprecated.chat.entity.ChatOrderInfo;
import com.xunmeng.pinduoduo.deprecated.chat.entity.ChatTransformLogisticsDetailInfo;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a.d$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> {
        final /* synthetic */ com.xunmeng.pinduoduo.chat.api.foundation.c c;

        AnonymousClass1(com.xunmeng.pinduoduo.chat.api.foundation.c cVar) {
            this.c = cVar;
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        /* renamed from: d */
        public void a(Boolean bool) {
            m.b(this.c, f.f9878a);
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        public void b(String str, Object obj) {
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_send_sku_card_error_msg_5990", true)) {
                ToastUtil.showCustomToast(str);
            }
            m.a(this.c, g.f9879a);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a extends d.a {
        void a(LstMessage lstMessage);
    }

    public static void b(LstMessage lstMessage, long j, String str, String str2) {
        Message e = e(lstMessage, 0);
        e.setId(Long.valueOf(j));
        MMessage mMessage = (MMessage) e;
        mMessage.getMessageExt().orderSn = str;
        mMessage.getMessageExt().identifier = str2;
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(str2).x(e);
    }

    public static void c(Message message, String str, String str2) {
        MMessage mMessage = (MMessage) message;
        mMessage.getMessageExt().orderSn = str;
        mMessage.getMessageExt().identifier = str2;
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(str2).x(message);
    }

    public static void f(ChatOrderInfo chatOrderInfo, String str, JsonElement jsonElement, String str2, String str3) {
        String str4;
        String format = ImString.format(R.string.chat_order_card_content, str2);
        JsonObject jsonObject = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(new Gson().toJson(chatOrderInfo), JsonObject.class);
        if (jsonElement != null) {
            jsonObject.add("order_param", jsonElement);
        }
        if (!TextUtils.isEmpty(format)) {
            str4 = com.xunmeng.pinduoduo.aop_defensor.l.l(format);
        } else {
            str4 = com.pushsdk.a.d;
        }
        LstMessage b = com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.g.b(0, str4, str);
        b.setInfo(jsonObject);
        b.setSub_type(1);
        b(b, -1L, str2, str3);
    }

    public static void g(ChatTransformLogisticsDetailInfo chatTransformLogisticsDetailInfo, String str, String str2, String str3) {
        LstMessage b = com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.g.b(42, ImString.format(R.string.app_chat_logistics_detail_transformed_content, new Object[0]), str);
        JsonObject jsonObject = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.chat.api.foundation.f.e(chatTransformLogisticsDetailInfo), JsonObject.class);
        if (jsonObject != null) {
            b.setInfo(jsonObject);
        }
        b(b, -1L, str2, str3);
    }

    public static void i(int i, int i2, String str, JsonObject jsonObject, String str2, LstMessage lstMessage, String str3) {
        h(i, i2, str, jsonObject, null, str2, lstMessage, str3);
    }

    public static void a(final LstMessage lstMessage, long j, String str, String str2) {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_handle_message_before_send_5630", true)) {
            com.xunmeng.pinduoduo.chat.api.foundation.d.d(a.class, new com.xunmeng.pinduoduo.chat.api.foundation.c(lstMessage) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a.e

                /* renamed from: a  reason: collision with root package name */
                private final LstMessage f9877a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((d.a) obj).a(this.f9877a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9877a = lstMessage;
                }
            });
        }
        b(lstMessage, j, str, str2);
    }

    public static void d(LstMessage lstMessage, int i) {
        Message e = e(lstMessage, i);
        e.getLstMessage().setSendStatus(i);
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(2).i()).y(null, e);
    }

    public static Message e(LstMessage lstMessage, int i) {
        return com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.f.a(com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.g.c(lstMessage, i));
    }

    public static void h(int i, int i2, String str, JsonObject jsonObject, Size size, String str2, LstMessage lstMessage, String str3) {
        LstMessage b = com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.g.b(i, str, str2);
        if (i2 != -1) {
            b.setSub_type(i2);
        }
        if (jsonObject != null) {
            b.setInfo(jsonObject);
        }
        if (size != null) {
            b.setSize(size);
        }
        if (lstMessage != null) {
            b.setRawMsg(lstMessage);
        }
        b(b, -1L, com.pushsdk.a.d, str3);
    }

    public static void k(String str, String str2, String str3, String str4, com.xunmeng.pinduoduo.chat.api.foundation.c<Boolean> cVar) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            String i = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(2).i();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("goods_id", Long.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.b(str2)));
            jsonObject.addProperty("sku_id", Long.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.b(str3)));
            jsonObject.addProperty("oc_store_id", str4);
            com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.a.d(i, MallSendMessageBean.a.f8972a, str, jsonObject, new AnonymousClass1(cVar));
        }
    }

    public static void j(String str, String str2, String str3, String str4, com.xunmeng.pinduoduo.chat.api.foundation.c<Boolean> cVar) {
        k(str, str2, str3, str4, cVar);
    }
}
