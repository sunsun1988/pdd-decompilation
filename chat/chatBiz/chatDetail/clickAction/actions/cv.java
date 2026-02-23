package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.cv;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.deprecated.chat.entity.UserRedEnvelope;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.IMomentChatEnvelopeService;
import com.xunmeng.router.Router;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class cv extends e {
    public static String j;
    private static long n;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.cv$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 implements IMomentChatEnvelopeService.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.d f9946a;
        final /* synthetic */ Message b;

        @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.IMomentChatEnvelopeService.a
        public void d(boolean z) {
            cv.j = null;
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072V5\u0005\u0007%b", "0", Boolean.valueOf(z));
            if (z) {
                final String str = this.f9946a.k;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                ThreadPool threadPool = ThreadPool.getInstance();
                ThreadBiz threadBiz = ThreadBiz.Chat;
                final Message message = this.b;
                final com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.d dVar = this.f9946a;
                threadPool.ioTask(threadBiz, "RedEnvelopeClickAction#changeToReceived", new Runnable(str, message, dVar) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.db

                    /* renamed from: a  reason: collision with root package name */
                    private final String f9953a;
                    private final Message b;
                    private final com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.d c;

                    @Override // java.lang.Runnable
                    public void run() {
                        cv.AnonymousClass1.e(this.f9953a, this.b, this.c);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f9953a = str;
                        this.b = message;
                        this.c = dVar;
                    }
                });
            }
        }

        AnonymousClass1(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.d dVar, Message message) {
            this.f9946a = dVar;
            this.b = message;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void e(String str, Message message, com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.d dVar) {
            Message m = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(str).m(message.getLstMessage().getMsg_id(), com.pushsdk.a.d);
            if (m != null) {
                LstMessage lstMessage = m.getLstMessage();
                if (lstMessage.getFrom() != null && lstMessage.getInfo() != null) {
                    JsonObject info = lstMessage.getInfo();
                    if (TextUtils.equals(dVar.m, lstMessage.getFrom().getUid())) {
                        info.addProperty("from_status", Integer.valueOf(UserRedEnvelope.STATUS_INVALID));
                    } else {
                        info.addProperty("to_status", Integer.valueOf(UserRedEnvelope.STATUS_INVALID));
                    }
                    lstMessage.setInfo(info);
                    message.setLstMessage(lstMessage);
                    dVar.i(message);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject l(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    public boolean g(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.d dVar, Message message) {
        String str;
        if (message == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072V8", "0");
            return true;
        }
        String str2 = j;
        if (str2 != null && com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_red_envelope_click_defense_5390", true) && TextUtils.equals(message.getLstMessage().getMsg_id(), str2) && System.currentTimeMillis() - n < 3000) {
            return true;
        }
        IMomentChatEnvelopeService iMomentChatEnvelopeService = (IMomentChatEnvelopeService) Router.build("app_timeline_IMomentChatService").getModuleService(IMomentChatEnvelopeService.class);
        if (message.getLstMessage().getType() == 66) {
            str = (String) m.b.a(message).g(cw.f9947a).g(cx.f9948a).g(cy.f9949a).b();
        } else {
            str = (String) m.b.a(com.xunmeng.pinduoduo.basekit.util.l.j(getParams(), "red_envelope_params")).g(cz.f9950a).g(da.f9952a).b();
        }
        String str3 = str;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Vf\u0005\u0007%s", "0", str3);
        FragmentActivity f = dVar.f();
        if (f != null && !TextUtils.isEmpty(str3)) {
            String j2 = com.xunmeng.pinduoduo.basekit.util.l.j(getParams(), "red_envelope_params");
            j = message.getLstMessage().getMsg_id();
            n = System.currentTimeMillis();
            iMomentChatEnvelopeService.showRedPacketPage(f, message.getLstMessage().getMsg_id(), str3, j2, new AnonymousClass1(dVar, message));
        } else {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00072VD", "0");
        }
        return true;
    }
}
