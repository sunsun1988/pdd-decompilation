package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.cmt.CMTCallback;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.dialog.DialogHelper;
import com.xunmeng.android_ui.dialog.IDialog;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrap;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.mallsdk.httpCall.a.a;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.newChat.logistics.LogisticsMsgPageProps;
import com.xunmeng.pinduoduo.deprecated.chat.entity.ChatSopRunnableResponse;
import com.xunmeng.pinduoduo.deprecated.chat.model.MallSessionModel;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class dc extends e {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void l(com.xunmeng.pinduoduo.chat.api.foundation.c cVar, NetworkWrap.b bVar, final JsonObject jsonObject) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Vy", "0", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject));
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(cVar, new com.xunmeng.pinduoduo.chat.api.foundation.c(jsonObject) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.di

            /* renamed from: a  reason: collision with root package name */
            private final JsonObject f9961a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((com.xunmeng.pinduoduo.chat.api.foundation.c) obj).accept(this.f9961a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9961a = jsonObject;
            }
        });
    }

    private void p(String str, JsonObject jsonObject, final com.xunmeng.pinduoduo.chat.api.foundation.c<JsonObject> cVar) {
        String value = getValue("method_name");
        String value2 = getValue("method_param");
        int intValue = getIntValue("need_save");
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("logistics_id", str);
        jsonObject2.addProperty("method_name", value);
        jsonObject2.addProperty("need_save", Integer.valueOf(intValue));
        if (!TextUtils.isEmpty(value2)) {
            jsonObject2.addProperty("method_param", value2);
        }
        if (jsonObject != null) {
            jsonObject2.add("message", jsonObject);
        }
        com.xunmeng.pinduoduo.chat.mallsdk.httpCall.a.a.a("send_cmd", jsonObject2, JsonObject.class, new a.InterfaceC0543a(cVar) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.df
            private final com.xunmeng.pinduoduo.chat.api.foundation.c b;

            @Override // com.xunmeng.pinduoduo.chat.mallsdk.httpCall.a.a.InterfaceC0543a
            public void a(NetworkWrap.b bVar, Object obj) {
                dc.l(this.b, bVar, (JsonObject) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = cVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    public boolean a(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.b bVar, Message message) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072V2", "0");
        if (!TextUtils.isEmpty(getValue(LiveChatRichSpan.CONTENT_TYPE_CONTENT))) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072V3", "0");
            if (getIntValue("need_sync") == 1) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072Vk", "0");
                j(bVar, message);
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072Vl", "0");
                com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a.a.a(bVar.e(), this, bVar.l);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    public boolean g(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.d dVar, Message message) {
        String value = getValue(LiveChatRichSpan.CONTENT_TYPE_CONTENT);
        if (TextUtils.isEmpty(value)) {
            p(null, null, dd.f9957a);
            return true;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(LiveChatRichSpan.CONTENT_TYPE_CONTENT, value);
        jsonObject.addProperty("type", (Number) 0);
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty(GroupMemberFTSPO.UID, dVar.l);
        JsonObject jsonObject3 = new JsonObject();
        jsonObject3.addProperty(GroupMemberFTSPO.UID, dVar.m);
        jsonObject.add("from", jsonObject3);
        jsonObject.add("to", jsonObject2);
        MsgPageProps msgPageProps = dVar.n;
        if (msgPageProps instanceof LogisticsMsgPageProps) {
            LogisticsMsgPageProps logisticsMsgPageProps = (LogisticsMsgPageProps) msgPageProps;
            if (!TextUtils.isEmpty(logisticsMsgPageProps.logisticsId)) {
                p(logisticsMsgPageProps.logisticsId, jsonObject, de.f9958a);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(final com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.b bVar, final Message message) {
        if (getParams() != null && getParams().get("method_param") != null) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("mall_id", bVar.m());
            jsonObject.addProperty("parse_content", (String) m.b.a(getParams()).g(dg.f9959a).g(dh.f9960a).b());
            MallSessionModel.getInstance().checkSopContinueRequest(null, jsonObject.toString(), new CMTCallback<ChatSopRunnableResponse>() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.dc.1
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: d */
                public void onResponseSuccess(int i, ChatSopRunnableResponse chatSopRunnableResponse) {
                    ChatSopRunnableResponse.AlertEntity alert;
                    final ChatSopRunnableResponse.Item item;
                    if (chatSopRunnableResponse != null && chatSopRunnableResponse.isSuccess() && chatSopRunnableResponse.getResult() != null) {
                        ChatSopRunnableResponse.SopResult result = chatSopRunnableResponse.getResult();
                        if (result.isRunnable()) {
                            com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a.a.c(dc.this, bVar.l);
                        } else {
                            PLog.logI("SendCmdClickAction", "sop-continue result.isRunnable:" + result.isRunnable(), "0");
                        }
                        PLog.logI("SendCmdClickAction", "sop-continue result.show_type:" + result.getShow_type(), "0");
                        int show_type = result.getShow_type();
                        if (show_type != 1) {
                            if (show_type != 2 || (alert = result.getAlert()) == null || (item = alert.getItem()) == null) {
                                return;
                            }
                            DialogHelper.showContentWithBottomTwoBtn(bVar.f(), alert.getText(), "取消", new IDialog.OnClickListener() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.dc.1.1
                                @Override // com.xunmeng.android_ui.dialog.IDialog.OnClickListener
                                public void onClick(IDialog iDialog, View view) {
                                    iDialog.dismiss();
                                }
                            }, item.getText(), new IDialog.OnClickListener() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.dc.1.2
                                @Override // com.xunmeng.android_ui.dialog.IDialog.OnClickListener
                                public void onClick(IDialog iDialog, View view) {
                                    bVar.d(item.getClick_action(), message);
                                }
                            }, null, null);
                            return;
                        } else if (!TextUtils.isEmpty(dc.this.getValue(LiveChatRichSpan.CONTENT_TYPE_CONTENT))) {
                            LstMessage lstMessage = LstMessage.getInstance(bVar.m());
                            lstMessage.setRefer_page_name(bVar.k);
                            lstMessage.setJumpFromMall(bVar.m());
                            lstMessage.setType(0);
                            lstMessage.setSub_type(-1);
                            lstMessage.setContent(dc.this.getValue(LiveChatRichSpan.CONTENT_TYPE_CONTENT));
                            com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a.d.d(lstMessage, 1);
                            return;
                        } else {
                            return;
                        }
                    }
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072UZ", "0");
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    super.onResponseError(i, httpError);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    super.onFailure(exc);
                }
            });
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Vx", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void n(JsonObject jsonObject) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void o(JsonObject jsonObject) {
    }
}
