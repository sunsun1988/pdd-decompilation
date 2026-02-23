package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.newChat.logistics.LogisticsMsgPageProps;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.deprecated.chat.model.LogisticsSessionModel;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class dl extends e {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    public boolean g(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.d dVar, final Message message) {
        MsgPageProps msgPageProps = dVar.n;
        if (msgPageProps instanceof LogisticsMsgPageProps) {
            final LogisticsMsgPageProps logisticsMsgPageProps = (LogisticsMsgPageProps) msgPageProps;
            if (!TextUtils.isEmpty(logisticsMsgPageProps.logisticsId)) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("request_manual", getValue("method"))) {
                    if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_no_msgId_6200", true)) {
                        Bundle bundle = new Bundle();
                        bundle.putString("name", "logistics-question-list-page");
                        bundle.putString("hide_navigation_bar", "true");
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("logistics_id", logisticsMsgPageProps.logisticsId);
                        jsonObject.addProperty("method", "request_manual");
                        if (message != null) {
                            jsonObject.addProperty("msg_id", message.getMsgId());
                        }
                        jsonObject.addProperty("version", "2");
                        bundle.putString("params", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject));
                        com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.b bVar = new com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.b(dVar.e(), bundle);
                        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.ChatLegoFloatLayerDialog");
                        bVar.c(dVar);
                        bVar.f();
                    } else if (message == null) {
                        return true;
                    } else {
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("name", "logistics-question-list-page");
                        bundle2.putString("hide_navigation_bar", "true");
                        JsonObject jsonObject2 = new JsonObject();
                        jsonObject2.addProperty("logistics_id", logisticsMsgPageProps.logisticsId);
                        jsonObject2.addProperty("method", "request_manual");
                        jsonObject2.addProperty("msg_id", message.getMsgId());
                        jsonObject2.addProperty("version", "2");
                        bundle2.putString("params", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject2));
                        com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.b bVar2 = new com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.b(dVar.e(), bundle2);
                        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.ChatLegoFloatLayerDialog");
                        bVar2.c(dVar);
                        bVar2.f();
                    }
                    return true;
                } else if (message != null) {
                    ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "SendLogisticsCommandClickAction#sendLogisticsCmd", new Runnable() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.dl.1
                        @Override // java.lang.Runnable
                        public void run() {
                            String str;
                            LstMessage lstMessage = message.getLstMessage();
                            if (lstMessage != null) {
                                str = lstMessage.getMsg_id();
                            } else {
                                str = com.pushsdk.a.d;
                            }
                            LogisticsSessionModel.instance().sendLogisticsCmd(logisticsMsgPageProps.logisticsId, str, com.pushsdk.a.d, dl.this);
                        }
                    });
                    try {
                        if ("send_receiver_info".equals(com.xunmeng.pinduoduo.basekit.util.l.j(message.getLstMessage().getInfo(), "card_id"))) {
                            EventTrackSafetyUtils.with(dVar.e()).pageElSn(313080).click().track();
                            return true;
                        }
                        return true;
                    } catch (Exception unused) {
                        return true;
                    }
                } else {
                    ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "SendLogisticsCommandClickAction#sendLogisticsCmd", new Runnable(this, logisticsMsgPageProps) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.dm

                        /* renamed from: a  reason: collision with root package name */
                        private final dl f9963a;
                        private final LogisticsMsgPageProps b;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f9963a.j(this.b);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f9963a = this;
                            this.b = logisticsMsgPageProps;
                        }
                    });
                    return true;
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(LogisticsMsgPageProps logisticsMsgPageProps) {
        LogisticsSessionModel.instance().sendLogisticsCmd(logisticsMsgPageProps.logisticsId, com.pushsdk.a.d, com.pushsdk.a.d, this);
    }
}
