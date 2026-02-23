package com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a;

import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.utils.aw;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.a;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.DefaultMessage;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private com.xunmeng.pinduoduo.chat.newChat.base.msglist.bubble.a.b i = new com.xunmeng.pinduoduo.chat.newChat.base.msglist.bubble.a.b();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public interface InterfaceC0547a {
        void a();
    }

    public static void c(JsonObject jsonObject, MsgPageProps msgPageProps) {
        if (jsonObject != null && msgPageProps != null) {
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) m.b.a(jsonObject).g(j.f12198a).g(k.f12199a).c(-1));
            if (b < 0) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000731B", "0");
                return;
            } else {
                DefaultMessage.sendMessage(msgPageProps.identifier, b, msgPageProps.selfUserId, msgPageProps.uid, jsonObject);
                return;
            }
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000731m", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void f(JsonObject jsonObject, MsgPageProps msgPageProps) {
        Message b = com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.i.b((LstMessage) com.xunmeng.pinduoduo.chat.api.foundation.f.d(jsonObject, LstMessage.class));
        if (b != null) {
            com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(msgPageProps.identifier).y(null, b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void e(com.xunmeng.pinduoduo.chat.chatBiz.a.c cVar, InterfaceC0547a interfaceC0547a, final MsgPageProps msgPageProps, final JsonObject jsonObject) {
        cVar.d();
        if (jsonObject == null) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.b(interfaceC0547a, l.f12200a);
        } else if (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) m.b.a(jsonObject).g(m.f12201a).g(d.f12192a).c(-1)) == 64 && !com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_url_msg_transform_switch_600", false)) {
            ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "HandleMsgBeforeSend#insert message", new Runnable(jsonObject, msgPageProps) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.e

                /* renamed from: a  reason: collision with root package name */
                private final JsonObject f12193a;
                private final MsgPageProps b;

                @Override // java.lang.Runnable
                public void run() {
                    a.f(this.f12193a, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12193a = jsonObject;
                    this.b = msgPageProps;
                }
            });
        } else {
            c(jsonObject, msgPageProps);
        }
    }

    public void a(String str, MsgPageProps msgPageProps, final com.xunmeng.pinduoduo.chat.api.foundation.c<String> cVar) {
        if (com.xunmeng.pinduoduo.chat.foundation.utils.z.t()) {
            final com.xunmeng.pinduoduo.chat.chatBiz.a.c cVar2 = new com.xunmeng.pinduoduo.chat.chatBiz.a.c(msgPageProps.fragment);
            cVar2.c();
            com.xunmeng.pinduoduo.chat.foundation.utils.aw.a(str, new aw.a() { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.a.1
                public static com.android.efix.a c;

                @Override // com.xunmeng.pinduoduo.chat.foundation.utils.aw.a
                public void a(String str2, boolean z) {
                    if (com.android.efix.d.c(new Object[]{str2, new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 5556).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.chat.api.foundation.m.b(cVar2, n.f12202a);
                    cVar.accept(str2);
                }

                @Override // com.xunmeng.pinduoduo.chat.foundation.utils.aw.a
                public void b(String str2, String str3) {
                    if (com.android.efix.d.c(new Object[]{str2, str3}, this, c, false, 5557).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.chat.api.foundation.m.b(cVar2, o.f12203a);
                    ToastUtil.showCustomToast(ImString.getString((int) R.string.app_chat_like_network_error));
                }
            });
            return;
        }
        cVar.accept(str);
    }

    public void b(String str, final MsgPageProps msgPageProps, final InterfaceC0547a interfaceC0547a) {
        boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(msgPageProps).g(b.f12164a).g(c.f12188a).g(f.f12194a).c(false));
        PLog.logI("PDD.AOPBeforSendMsg", "InputPanelPlugin surpport url 2 card hasUrl2Card:" + g, "0");
        if (!g) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.b(interfaceC0547a, g.f12195a);
        } else if (!str.matches(".*(mall_page\\.html\\?.*?mall_id=\\d+|goods\\d?\\.html\\?.*?goods_id=\\d+|shop_brand_station\\.html\\?.*?brand_id=\\d+).*")) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.b(interfaceC0547a, h.f12196a);
        } else {
            int chatTypeId = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.e(msgPageProps.identifier).getChatTypeId(msgPageProps.identifier);
            final com.xunmeng.pinduoduo.chat.chatBiz.a.c cVar = new com.xunmeng.pinduoduo.chat.chatBiz.a.c(msgPageProps.fragment);
            this.i.a(str, chatTypeId, msgPageProps.uid, new com.xunmeng.pinduoduo.chat.api.foundation.c(cVar, interfaceC0547a, msgPageProps) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.i

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.chat.chatBiz.a.c f12197a;
                private final a.InterfaceC0547a b;
                private final MsgPageProps c;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    a.e(this.f12197a, this.b, this.c, (JsonObject) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12197a = cVar;
                    this.b = interfaceC0547a;
                    this.c = msgPageProps;
                }
            });
        }
    }
}
