package com.xunmeng.pinduoduo.chat.service.init;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.foundation.t;
import com.xunmeng.pinduoduo.chat.api.service.IChatService;
import com.xunmeng.pinduoduo.chat.api.service.IMallChatReceiverInterface;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.mallsdk.entity.CommonCardText;
import com.xunmeng.pinduoduo.chat.mallsdk.httpCall.networkservice.response.SuccessResponse;
import com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.MallRecordInfo;
import com.xunmeng.pinduoduo.chat.messagebox.service.model.MsgboxMessage;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.deprecated.chat.entity.CommonCardButton;
import com.xunmeng.pinduoduo.deprecated.chat.entity.ConfirmOrderMessage;
import com.xunmeng.pinduoduo.deprecated.chat.entity.DoubleColumnItem;
import com.xunmeng.pinduoduo.deprecated.commonChat.common.entity.DynamicCommonCardMessage;
import com.xunmeng.pinduoduo.entity.GlobalEntity;
import com.xunmeng.pinduoduo.entity.SimpleMallInfo;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MallMessageReceiver implements MessageReceiver, IMallChatReceiverInterface {
    public static com.android.efix.a efixTag;
    private HashMap<String, Boolean> mActiveMallMap = new HashMap<>();

    private boolean isChattingMallId(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, efixTag, false, 21673);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (TextUtils.isEmpty(str) || !this.mActiveMallMap.containsKey(str)) {
            return false;
        }
        return p.g((Boolean) com.xunmeng.pinduoduo.aop_defensor.l.L(this.mActiveMallMap, str));
    }

    private void markPushConversationStatus(String str, String str2) {
        final int i;
        if (com.android.efix.d.c(new Object[]{str, str2}, this, efixTag, false, 21671).f1422a) {
            return;
        }
        PLog.logI("PDD.MallMessageReceiver", "connect_command: msg_group:" + str + ", op" + str2, "0");
        if (TextUtils.equals(str2, "4")) {
            i = 0;
        } else if (TextUtils.equals(str2, GalerieService.APPID_C)) {
            i = 1;
        } else {
            return;
        }
        String g = com.aimi.android.common.auth.b.g();
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(g)) {
            final List<MsgboxMessage> x = com.xunmeng.pinduoduo.chat.messagebox.service.a.b().x(g, 0, 1, str);
            if (x != null && com.xunmeng.pinduoduo.aop_defensor.l.u(x) != 0) {
                ThreadPool.getInstance().ioTask(ThreadBiz.Chat, com.pushsdk.a.d, new Runnable() { // from class: com.xunmeng.pinduoduo.chat.service.init.MallMessageReceiver.2
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(x);
                        while (V.hasNext()) {
                            MsgboxMessage msgboxMessage = (MsgboxMessage) V.next();
                            if (msgboxMessage != null) {
                                com.xunmeng.pinduoduo.chat.messagebox.service.a.b().C(msgboxMessage.getNotificationId(), i);
                                MessageCenter.getInstance().send(new Message0(BotMessageConstants.ON_PUSH_NOTIFICATION_STATUS_CHANGED));
                            }
                        }
                    }
                });
                return;
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000733W", "0");
                return;
            }
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000733H", "0");
    }

    private void onReceiveSystemMsg(Message0 message0) {
        JSONObject optJSONObject;
        if (!com.android.efix.d.c(new Object[]{message0}, this, efixTag, false, 21674).f1422a && (optJSONObject = message0.payload.optJSONObject("message")) != null) {
            final int optInt = optJSONObject.optInt("type");
            final JSONObject optJSONObject2 = optJSONObject.optJSONObject(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
            if (optJSONObject2 != null) {
                if (optInt != 80 && optInt != 90 && optInt != 82 && optInt != 91) {
                    if (optInt == 26) {
                        t.a(90465, 85, 1);
                        final String optString = optJSONObject2.optString("mall_id");
                        if (!TextUtils.isEmpty(optString) && !isChattingMallId(optString)) {
                            ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "sendShowGlobalNotificationMsg", new Runnable() { // from class: com.xunmeng.pinduoduo.chat.service.init.MallMessageReceiver.3
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (com.aimi.android.common.auth.b.K()) {
                                        GlobalEntity globalEntity = new GlobalEntity();
                                        MallRecordInfo f = com.xunmeng.pinduoduo.chat.mallsdk.i.a(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(2).i()).e().f(optString);
                                        if (f == null) {
                                            f = MallMessageReceiver.this.getRemoteMallInfo(optString);
                                        }
                                        if (f != null) {
                                            globalEntity.setName(f.getMallName());
                                            globalEntity.setLogo(f.getMallAvatar());
                                        }
                                        globalEntity.setType(1);
                                        globalEntity.setUid(optString);
                                        globalEntity.setMsg(optJSONObject2.optString(PayChannel.IconContentVO.TYPE_TEXT));
                                        globalEntity.setSendTime(TimeStamp.getRealLocalTimeV2());
                                        com.xunmeng.pinduoduo.chat.service.a.a.d(1, globalEntity);
                                        com.xunmeng.pinduoduo.chat.api.a.a.f(globalEntity, com.xunmeng.pinduoduo.chat.datasdk.b.a.c(1));
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    }
                    return;
                }
                t.a(90465, 84, 1);
                final String optString2 = optJSONObject2.optString("msg_id");
                if (!TextUtils.isEmpty(optString2)) {
                    com.xunmeng.pinduoduo.chat.sync.a.a.b().c(new Runnable(this, optInt, optString2, optJSONObject2) { // from class: com.xunmeng.pinduoduo.chat.service.init.m

                        /* renamed from: a  reason: collision with root package name */
                        private final MallMessageReceiver f12837a;
                        private final int b;
                        private final String c;
                        private final JSONObject d;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f12837a.lambda$onReceiveSystemMsg$3$MallMessageReceiver(this.b, this.c, this.d);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f12837a = this;
                            this.b = optInt;
                            this.c = optString2;
                            this.d = optJSONObject2;
                        }
                    });
                }
            }
        }
    }

    private void reInitMallDatabase(Message0 message0) {
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{message0}, this, efixTag, false, 21668).f1422a) {
            return;
        }
        int optInt = message0.payload.optInt("type");
        if (optInt != 0 && optInt != 1) {
            return;
        }
        if (optInt == 0) {
            z = true;
        }
        PLog.logI("PDD.MallMessageReceiver", "message login_status_changed, login = " + z, "0");
        if (com.aimi.android.common.auth.b.K()) {
            com.orm.a.a().c(com.xunmeng.pinduoduo.chat.mallsdk.b.b.c(), new com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.f());
            com.orm.c.a().c(NewBaseApplication.getContext(), com.xunmeng.pinduoduo.chat.mallsdk.b.b.c());
            ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "MallMessageReceiver#markMessageFailed", k.f12835a);
        }
        if (z && com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_migrate_login_method_5920", true)) {
            ((IChatService) Router.build("route_app_chat_service").getModuleService(IChatService.class)).computeMallUnreadCount();
        }
    }

    public static void registerMallMessages() {
        if (!com.android.efix.d.c(new Object[0], null, efixTag, true, 21665).f1422a && com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_delay_mall_message_receiver_register_6470", false)) {
            IMallChatReceiverInterface iMallChatReceiverInterface = (IMallChatReceiverInterface) Router.build("IMallChatReceiverInterface").getGlobalService(IMallChatReceiverInterface.class);
            if (iMallChatReceiverInterface instanceof MessageReceiver) {
                MessageCenter.getInstance().register((MessageReceiver) iMallChatReceiverInterface, iMallChatReceiverInterface.getMessages());
            }
        }
    }

    private void sync() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 21669).f1422a) {
            return;
        }
        PLog.logI("PDD.MallMessageReceiver", BotMessageConstants.SYNC, "0");
    }

    private void updateOneRecord(int i, String str, JSONObject jSONObject) {
        LstMessage lstMessage;
        JSONObject optJSONObject;
        JsonObject jsonObject;
        JsonObject jsonObject2;
        if (com.android.efix.d.c(new Object[]{new Integer(i), str, jSONObject}, this, efixTag, false, 21675).f1422a) {
            return;
        }
        String i2 = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(2).i();
        JsonObject jsonObject3 = null;
        Message m = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(i2).m(str, null);
        if (m != null && (lstMessage = m.getLstMessage()) != null) {
            if (i != 80) {
                if (i != 82) {
                    if (i != 90) {
                        if (i == 91 && (jsonObject3 = lstMessage.getInfo()) != null) {
                            JSONObject optJSONObject2 = jSONObject.optJSONObject("button");
                            if (optJSONObject2 != null && (jsonObject2 = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.c(optJSONObject2, JsonObject.class)) != null) {
                                jsonObject3.add("button", jsonObject2);
                            }
                            if (jSONObject.has("sync_title") && (optJSONObject = jSONObject.optJSONObject("sync_title")) != null && (jsonObject = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.c(optJSONObject, JsonObject.class)) != null) {
                                jsonObject3.add("sync_title", jsonObject);
                            }
                        }
                    } else {
                        DynamicCommonCardMessage dynamicCommonCardMessage = (DynamicCommonCardMessage) com.xunmeng.pinduoduo.chat.api.foundation.f.d(lstMessage.getInfo(), DynamicCommonCardMessage.class);
                        if (dynamicCommonCardMessage != null) {
                            dynamicCommonCardMessage.getState().setStatus(jSONObject.optInt("status"));
                            dynamicCommonCardMessage.getState().setText(jSONObject.optString(PayChannel.IconContentVO.TYPE_TEXT));
                            List<List<CommonCardText>> list = (List) new Gson().fromJson(jSONObject.optString("text_list"), new TypeToken<List<List<CommonCardText>>>() { // from class: com.xunmeng.pinduoduo.chat.service.init.MallMessageReceiver.4
                            }.getType());
                            if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                                dynamicCommonCardMessage.setTextList(list);
                            }
                            List<DoubleColumnItem> g = com.xunmeng.pinduoduo.chat.api.foundation.f.g(jSONObject.optString("item_list"), DoubleColumnItem.class);
                            if (g != null && com.xunmeng.pinduoduo.aop_defensor.l.u(g) > 0) {
                                dynamicCommonCardMessage.setItemList(g);
                            }
                            List<CommonCardButton> g2 = com.xunmeng.pinduoduo.chat.api.foundation.f.g(jSONObject.optString("btn_list"), CommonCardButton.class);
                            if (g2 != null && com.xunmeng.pinduoduo.aop_defensor.l.u(g2) > 0) {
                                dynamicCommonCardMessage.setBtnList(g2);
                            }
                            jsonObject3 = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.chat.api.foundation.f.e(dynamicCommonCardMessage), JsonObject.class);
                        }
                    }
                } else {
                    jsonObject3 = lstMessage.getInfo();
                    jsonObject3.addProperty("title", jSONObject.optString("title"));
                    jsonObject3.addProperty("imageUrl", jSONObject.optString("image_url"));
                    jsonObject3.addProperty("color", jSONObject.optString("color"));
                    jsonObject3.addProperty("orderSequenceNo", jSONObject.optString("order_sequence_no"));
                    JsonObject asJsonObject = jsonObject3.getAsJsonObject("state");
                    if (asJsonObject != null) {
                        asJsonObject.addProperty("status", Integer.valueOf(jSONObject.optInt("status")));
                    }
                }
            } else {
                ConfirmOrderMessage confirmOrderMessage = (ConfirmOrderMessage) com.xunmeng.pinduoduo.chat.api.foundation.f.d(lstMessage.getInfo(), ConfirmOrderMessage.class);
                if (confirmOrderMessage != null) {
                    confirmOrderMessage.getState().setStatus(jSONObject.optInt("status"));
                    confirmOrderMessage.getState().setText(jSONObject.optString(PayChannel.IconContentVO.TYPE_TEXT));
                    List<DoubleColumnItem> g3 = com.xunmeng.pinduoduo.chat.api.foundation.f.g(jSONObject.optString("item_list"), DoubleColumnItem.class);
                    if (g3 != null && com.xunmeng.pinduoduo.aop_defensor.l.u(g3) > 0) {
                        confirmOrderMessage.setItemList(g3);
                    }
                    jsonObject3 = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.chat.api.foundation.f.e(confirmOrderMessage), JsonObject.class);
                }
            }
            if (jsonObject3 != null) {
                lstMessage.setInfo(jsonObject3);
                m.setLstMessage(lstMessage);
                com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(i2).t(m);
            }
        }
    }

    private void uploadUnreadCount() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 21670).f1422a) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "MallMessageReceiver#uploadUnreadCount", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.service.init.l

            /* renamed from: a  reason: collision with root package name */
            private final MallMessageReceiver f12836a;

            @Override // java.lang.Runnable
            public void run() {
                this.f12836a.lambda$uploadUnreadCount$2$MallMessageReceiver();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12836a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.IMallChatReceiverInterface
    public List<String> getMessages() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 21666);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList(12);
        if (!com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_delay_mall_message_receiver_register_6470", false)) {
            arrayList.add(BotMessageConstants.CHATTING_MALL_ID);
            arrayList.add("system_msg");
            arrayList.add("MESSAGE_TITAN_COMMEND_CONTROL");
            arrayList.add("event_pddid_push_message_received");
            arrayList.add("chat_event_home_stepend_notify");
            arrayList.add(BotMessageConstants.LOGIN_STATUS_CHANGED);
            arrayList.add(BotMessageConstants.ON_PUSH_NOTIFICATION_STATUS_CHANGED);
        }
        return arrayList;
    }

    public MallRecordInfo getRemoteMallInfo(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, efixTag, false, 21672);
        if (c.f1422a) {
            return (MallRecordInfo) c.b;
        }
        PLog.logD("PDD.MallMessageReceiver", "no local mall info " + str, "0");
        String call = HttpCall.get().url(com.xunmeng.pinduoduo.t.a.w(str)).method("get").header(com.xunmeng.pinduoduo.t.a.c()).build().call();
        PLog.logD("PDD.MallMessageReceiver", "response " + call, "0");
        if (!TextUtils.isEmpty(call)) {
            List g = com.xunmeng.pinduoduo.chat.api.foundation.f.g(call, SimpleMallInfo.class);
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(g) > 0) {
                SimpleMallInfo simpleMallInfo = (SimpleMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(g, 0);
                MallRecordInfo mallRecordInfo = new MallRecordInfo();
                mallRecordInfo.setMallId(simpleMallInfo.getMallId());
                mallRecordInfo.setMallName(simpleMallInfo.getMallName());
                mallRecordInfo.setMallAvatar(simpleMallInfo.getLogo());
                com.xunmeng.pinduoduo.chat.mallsdk.i.a(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(2).i()).e().h(mallRecordInfo);
                return mallRecordInfo;
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0046, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r1, com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants.CHATTING_MALL_ID) != false) goto L10;
     */
    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onReceive(final com.xunmeng.pinduoduo.basekit.message.Message0 r7) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.chat.service.init.MallMessageReceiver.onReceive(com.xunmeng.pinduoduo.basekit.message.Message0):void");
    }

    public MallMessageReceiver() {
        if (!com.xunmeng.pinduoduo.e.e.c("app_chat_delay_sync_6330", false)) {
            com.xunmeng.pinduoduo.chat.sync.messagesynchandler.a.b();
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000732o", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onReceive$0$MallMessageReceiver(Message0 message0) {
        reInitMallDatabase(message0);
        APPChatInitTask.a();
        if (com.aimi.android.common.auth.b.K()) {
            com.xunmeng.pinduoduo.chat.mallsdk.i.a(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(2).i()).f();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onReceiveSystemMsg$3$MallMessageReceiver(int i, String str, JSONObject jSONObject) {
        try {
            updateOneRecord(i, str, jSONObject);
        } catch (Exception e) {
            com.xunmeng.pinduoduo.chat.api.a.d.b().j(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$uploadUnreadCount$2$MallMessageReceiver() {
        int B = com.xunmeng.pinduoduo.p.a.b.z().B();
        PLog.logI("PDD.MallMessageReceiver", "uploadMsgBoxUnreadCount unreadCount:" + B, "0");
        if (!com.xunmeng.pinduoduo.chat.sync.b.c.a("key_chat_message_box", "upload_unread_msg_num")) {
            com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.p.b(B, new CMTCallback<SuccessResponse>() { // from class: com.xunmeng.pinduoduo.chat.service.init.MallMessageReceiver.1
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: b */
                public void onResponseSuccess(int i, SuccessResponse successResponse) {
                    if (successResponse != null && successResponse.isSuccess()) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u000732k", "0");
                    }
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.IMallChatReceiverInterface
    public void setMsgGlobalReceiver(com.xunmeng.pinduoduo.chat.api.service.d dVar) {
    }
}
