package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail;

import com.google.gson.JsonObject;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.PushEventService;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.MConversation;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class PushEventService extends com.xunmeng.pinduoduo.chat.api.foundation.a {
    private com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.a d;

    public static PushEventService a() {
        return (PushEventService) com.xunmeng.pinduoduo.chat.api.foundation.o.a(PushEventService.class);
    }

    private void f(JsonObject jsonObject) {
        final LogisticsUpdateConvInfo logisticsUpdateConvInfo = (LogisticsUpdateConvInfo) com.xunmeng.pinduoduo.chat.api.foundation.f.d(jsonObject, LogisticsUpdateConvInfo.class);
        if (logisticsUpdateConvInfo == null) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "PushEventService#updateConversation", new Runnable(logisticsUpdateConvInfo) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.n

            /* renamed from: a  reason: collision with root package name */
            private final PushEventService.LogisticsUpdateConvInfo f10048a;

            @Override // java.lang.Runnable
            public void run() {
                PushEventService.b(this.f10048a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10048a = logisticsUpdateConvInfo;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void b(LogisticsUpdateConvInfo logisticsUpdateConvInfo) {
        String i = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(2).i();
        Conversation l = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(i).l(com.xunmeng.pinduoduo.chat.datasdk.sdk.model.g.a(logisticsUpdateConvInfo.mall_id, com.aimi.android.common.auth.b.g()));
        if (l instanceof MConversation) {
            MConversation mConversation = (MConversation) l;
            if (logisticsUpdateConvInfo.event_type == 1) {
                mConversation.setTempAvatar(logisticsUpdateConvInfo.group_avatar);
                mConversation.setTempName(logisticsUpdateConvInfo.group_name);
            } else {
                mConversation.setTempAvatar(com.pushsdk.a.d);
                mConversation.setTempName(com.pushsdk.a.d);
            }
            com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(i).s(mConversation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void c(JsonObject jsonObject) {
        if (com.aimi.android.common.auth.b.K() && jsonObject != null && jsonObject.get(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA) != null && jsonObject.has("type")) {
            int q = com.xunmeng.pinduoduo.basekit.util.l.q(jsonObject, "type");
            JsonObject g = com.xunmeng.pinduoduo.basekit.util.l.g(jsonObject, EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
            if (q == 95) {
                f(g);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.api.foundation.a
    public void l() {
        super.l();
        this.d = new com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.a(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.m
            private final PushEventService b;

            @Override // com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.a
            public void a(JsonObject jsonObject) {
                this.b.c(jsonObject);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        };
        com.xunmeng.pinduoduo.chat.sync.messagesynchandler.a.b().j(3, this.d);
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class LogisticsUpdateConvInfo {
        private int chat_type_id;
        private int event_type;
        private String group_avatar;
        private String group_name;
        private String logistics_id;
        private String mall_id;
        private String uid;
    }

    private PushEventService() {
    }
}
