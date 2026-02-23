package com.xunmeng.pinduoduo.chat.messagebox.sync;

import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.util.RandomUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.api.foundation.t;
import com.xunmeng.pinduoduo.chat.messagebox.service.model.MsgboxMessage;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements com.xunmeng.pinduoduo.chat.sync.messagesynchandler.serviceinterface.a {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.messagebox.sync.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0545a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f12007a = new a();
    }

    private void k(String str, int i, boolean z) {
        boolean z2;
        String str2;
        String str3;
        String str4;
        PLog.logI("MessageBoxSyncListener", "BoxMessageSync,threadName:" + Thread.currentThread().getName(), "0");
        List g = com.xunmeng.pinduoduo.chat.api.foundation.f.g(str, JsonElement.class);
        if (com.xunmeng.pinduoduo.chat.base.c.b.b(g)) {
            PLog.logW(com.pushsdk.a.d, "\u0005\u000730j", "0");
            return;
        }
        PLog.logW("MessageBoxSyncListener", "BoxMessageSync, syncResult count=" + l.u(g), "0");
        for (int i2 = 0; i2 < l.u(g); i2++) {
            try {
                final JsonObject asJsonObject = ((JsonElement) g.get(i2)).getAsJsonObject().get("custom").getAsJsonObject();
                if (!com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.a.d(i)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                asJsonObject.addProperty("isFirstSyncMsg", Boolean.valueOf(z2));
                Object[] objArr = new Object[4];
                String str5 = "null";
                if (!asJsonObject.has("cid")) {
                    str2 = "null";
                } else {
                    str2 = asJsonObject.get("cid").getAsString();
                }
                objArr[0] = str2;
                if (!asJsonObject.has("title")) {
                    str3 = "null";
                } else {
                    str3 = asJsonObject.get("title").getAsString();
                }
                objArr[1] = str3;
                if (!asJsonObject.has("isFirstSyncMsg")) {
                    str4 = "null";
                } else {
                    str4 = asJsonObject.get("isFirstSyncMsg").getAsString();
                }
                objArr[2] = str4;
                if (asJsonObject.has("is_msg_sync_first_send")) {
                    str5 = asJsonObject.get("is_msg_sync_first_send").getAsString();
                }
                objArr[3] = str5;
                PLog.logI("MessageBoxSyncListener", "BoxMessageSync,cid=%s,tital=%s,isFirstSync=%s,isFirstSend=%s", "0", objArr);
                if (l(asJsonObject)) {
                    if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_messagebox_instruct_message_5580", true)) {
                        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Chat).post("toNotificationBar", new Runnable(this, asJsonObject) { // from class: com.xunmeng.pinduoduo.chat.messagebox.sync.b

                            /* renamed from: a  reason: collision with root package name */
                            private final a f12012a;
                            private final JsonObject b;

                            @Override // java.lang.Runnable
                            public void run() {
                                this.f12012a.j(this.b);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f12012a = this;
                                this.b = asJsonObject;
                            }
                        });
                    }
                } else {
                    try {
                        com.xunmeng.pinduoduo.chat.messagebox.sync.a.e.a(NewBaseApplication.getContext(), asJsonObject.toString(), true, z);
                    } catch (Exception e) {
                        e = e;
                        PLog.logE("MessageBoxSyncListener", "BoxMessageSync," + Log.getStackTraceString(e), "0");
                        com.xunmeng.pinduoduo.apm.crash.core.a.l().x(e);
                        t.a(90466, 7, 1);
                    }
                }
            } catch (Exception e2) {
                e = e2;
            }
            t.a(90466, 7, 1);
        }
    }

    private boolean l(JsonObject jsonObject) {
        return jsonObject.has("command");
    }

    private void m(JsonObject jsonObject) {
        int i;
        if (jsonObject.has("command_op")) {
            i = jsonObject.get("command_op").getAsInt();
        } else {
            i = -1;
        }
        if (i == 0) {
            String str = (String) m.b.a(jsonObject).g(c.f12013a).g(d.f12014a).g(e.f12015a).g(f.f12016a).c(com.pushsdk.a.d);
            String g = com.aimi.android.common.auth.b.g();
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(g)) {
                List<MsgboxMessage> x = com.xunmeng.pinduoduo.chat.messagebox.service.a.b().x(g, 0, 1, str);
                if (x != null && l.u(x) != 0) {
                    final com.google.gson.g gVar = new com.google.gson.g();
                    m.b.i(x).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(gVar) { // from class: com.xunmeng.pinduoduo.chat.messagebox.sync.g

                        /* renamed from: a  reason: collision with root package name */
                        private final com.google.gson.g f12017a;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj) {
                            this.f12017a.c(((MsgboxMessage) obj).getCid());
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f12017a = gVar;
                        }
                    });
                    n(gVar);
                    Iterator V = l.V(x);
                    while (V.hasNext()) {
                        MsgboxMessage msgboxMessage = (MsgboxMessage) V.next();
                        if (msgboxMessage != null) {
                            com.xunmeng.pinduoduo.chat.messagebox.service.g.a(com.aimi.android.common.auth.b.g()).b().n(msgboxMessage, new com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean>() { // from class: com.xunmeng.pinduoduo.chat.messagebox.sync.a.1
                                @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                                /* renamed from: d */
                                public void a(Boolean bool) {
                                }

                                @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                                public void b(String str2, Object obj) {
                                }
                            });
                            MessageCenter.getInstance().send(new Message0(BotMessageConstants.ON_PUSH_NOTIFICATION_STATUS_CHANGED));
                        }
                    }
                    return;
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u000730M", "0");
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u000730C", "0");
        } else if (i == 1) {
            com.google.gson.g gVar2 = (com.google.gson.g) m.b.a(jsonObject).g(h.f12018a).g(i.f12019a).g(j.f12020a).g(k.f12021a).c(new com.google.gson.g());
            n(gVar2);
            for (int i2 = 0; i2 < gVar2.f(); i2++) {
                MsgboxMessage e = com.xunmeng.pinduoduo.chat.messagebox.service.a.b().e(gVar2.g(i2).getAsString());
                if (e != null) {
                    com.xunmeng.pinduoduo.chat.messagebox.service.g.a(com.aimi.android.common.auth.b.g()).b().n(e, new com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean>() { // from class: com.xunmeng.pinduoduo.chat.messagebox.sync.a.2
                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                        /* renamed from: d */
                        public void a(Boolean bool) {
                        }

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                        public void b(String str2, Object obj) {
                        }
                    });
                    MessageCenter.getInstance().send(new Message0(BotMessageConstants.ON_PUSH_NOTIFICATION_STATUS_CHANGED));
                }
            }
        }
    }

    public void b(int i, String str, int i2, boolean z) {
        if (i2 == 100 || i2 == 101) {
            k(str, i2, z);
        }
    }

    public void c(int i, int i2) {
        if (i == 100 && i2 == 1 && !d()) {
            com.xunmeng.pinduoduo.chat.sync.b.b y = com.xunmeng.pinduoduo.chat.sync.b.b.y();
            y.putString("message_box_first_msg_sync_finished_key" + com.aimi.android.common.auth.b.g(), "true").commit();
            PLog.logI("MessageBoxSyncListener", "save onMessageSyncFinish  uid:" + com.aimi.android.common.auth.b.g(), "0");
            com.xunmeng.pinduoduo.chat.messagebox.service.g.a(com.aimi.android.common.auth.b.g()).c().w();
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007318\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Integer.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(JsonObject jsonObject) {
        m(jsonObject.get("command").getAsJsonObject());
        com.xunmeng.pinduoduo.chat.messagebox.sync.a.e.b(NewBaseApplication.getContext(), RandomUtils.getInstance().nextInt(), jsonObject.toString());
    }

    private void n(com.google.gson.g gVar) {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_not_report_delete_cid_list_6050", false)) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("cid_list", gVar);
        HttpCall.Builder builder = HttpCall.get();
        builder.url(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/winnie/user/revoke/command/check").method("POST").params(jsonObject.toString()).callback(new CMTCallback<JsonObject>() { // from class: com.xunmeng.pinduoduo.chat.messagebox.sync.a.3
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, JsonObject jsonObject2) {
                PLog.logI("MessageBoxSyncListener", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject2), "0");
            }
        }).build().execute();
    }

    public boolean d() {
        com.xunmeng.pinduoduo.chat.sync.b.b y = com.xunmeng.pinduoduo.chat.sync.b.b.y();
        return l.R("true", y.b("message_box_first_msg_sync_finished_key" + com.aimi.android.common.auth.b.g()));
    }

    private a() {
    }

    public static final a a() {
        return C0545a.f12007a;
    }
}
