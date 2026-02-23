package com.xunmeng.pinduoduo.timeline.momentchat.c;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.chat.api.service.message.ConversationEntity;
import com.xunmeng.pinduoduo.chat.api.service.message.IMsgExternalService;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.momentchat.c.c;
import com.xunmeng.pinduoduo.timeline.momentchat.entity.ChatShareFriendsResp;
import com.xunmeng.router.Router;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f23778a;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.momentchat.c.c$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> {
        public static com.android.efix.a c;
        final /* synthetic */ com.xunmeng.pinduoduo.chat.api.foundation.g d;

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        public void b(final String str, final Object obj) {
            if (com.android.efix.d.c(new Object[]{str, obj}, this, c, false, 16722).f1422a) {
                return;
            }
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.PXQ;
            final com.xunmeng.pinduoduo.chat.api.foundation.g gVar = this.d;
            threadPool.uiTask(threadBiz, "MomentsChatMsgHelper#createGroup#onError", new Runnable(gVar, str, obj) { // from class: com.xunmeng.pinduoduo.timeline.momentchat.c.i

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.chat.api.foundation.g f23785a;
                private final String b;
                private final Object c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f23785a.b(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23785a = gVar;
                    this.b = str;
                    this.c = obj;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        /* renamed from: e */
        public void a(final Boolean bool) {
            if (com.android.efix.d.c(new Object[]{bool}, this, c, false, 16720).f1422a) {
                return;
            }
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.PXQ;
            final com.xunmeng.pinduoduo.chat.api.foundation.g gVar = this.d;
            threadPool.uiTask(threadBiz, "MomentsChatMsgHelper#createGroup#onSuccess", new Runnable(gVar, bool) { // from class: com.xunmeng.pinduoduo.timeline.momentchat.c.h

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.chat.api.foundation.g f23784a;
                private final Boolean b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f23784a.a(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23784a = gVar;
                    this.b = bool;
                }
            });
        }

        AnonymousClass1(com.xunmeng.pinduoduo.chat.api.foundation.g gVar) {
            this.d = gVar;
        }
    }

    public static void b(int i, com.xunmeng.pinduoduo.social.common.interfaces.c<List<ConversationEntity>> cVar) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), cVar}, null, f23778a, true, 16721).f1422a) {
            return;
        }
        c(i, true, cVar);
    }

    public static void c(final int i, final boolean z, final com.xunmeng.pinduoduo.social.common.interfaces.c<List<ConversationEntity>> cVar) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Byte(z ? (byte) 1 : (byte) 0), cVar}, null, f23778a, true, 16723).f1422a) {
            return;
        }
        ThreadPool.getInstance().computeTask(ThreadBiz.PXQ, "MomentsChatMsgHelper#getConversationList", new Runnable(i, z, cVar) { // from class: com.xunmeng.pinduoduo.timeline.momentchat.c.d

            /* renamed from: a  reason: collision with root package name */
            private final int f23780a;
            private final boolean b;
            private final com.xunmeng.pinduoduo.social.common.interfaces.c c;

            @Override // java.lang.Runnable
            public void run() {
                c.m(this.f23780a, this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23780a = i;
                this.b = z;
                this.c = cVar;
            }
        });
    }

    public static void d(List<ConversationEntity> list) {
        String str;
        if (com.android.efix.d.c(new Object[]{list}, null, f23778a, true, 16724).f1422a) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            ConversationEntity conversationEntity = (ConversationEntity) V.next();
            if (conversationEntity == null || TextUtils.isEmpty(conversationEntity.getLogo()) || TextUtils.isEmpty(conversationEntity.getNickName()) || TextUtils.isEmpty(conversationEntity.getUid())) {
                StringBuilder sb = new StringBuilder();
                sb.append("removeInvalidConversation nickname: ");
                if (conversationEntity != null) {
                    str = conversationEntity.getNickName();
                } else {
                    str = com.pushsdk.a.d;
                }
                sb.append(str);
                PLog.logI("Pdd.MomentsChatMsgHelper", sb.toString(), "0");
                V.remove();
            }
        }
    }

    public static void e(List<ConversationEntity> list) {
        if (com.android.efix.d.c(new Object[]{list}, null, f23778a, true, 16725).f1422a) {
            return;
        }
        Collections.sort(list, e.f23781a);
    }

    public static void f(List<String> list, com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar) {
        if (com.android.efix.d.c(new Object[]{list, gVar}, null, f23778a, true, 16726).f1422a) {
            return;
        }
        g(list, com.pushsdk.a.d, com.pushsdk.a.d, gVar);
    }

    public static void g(List<String> list, String str, String str2, com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar) {
        if (com.android.efix.d.c(new Object[]{list, str, str2, gVar}, null, f23778a, true, 16727).f1422a) {
            return;
        }
        h(list, str, str2, com.pushsdk.a.d, gVar);
    }

    public static void h(final List<String> list, final String str, final String str2, final String str3, final com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar) {
        if (com.android.efix.d.c(new Object[]{list, str, str2, str3, gVar}, null, f23778a, true, 16728).f1422a) {
            return;
        }
        ThreadPool.getInstance().computeTask(ThreadBiz.PXQ, "MomentsChatMsgHelper#createGroup", new Runnable(list, str, str2, str3, gVar) { // from class: com.xunmeng.pinduoduo.timeline.momentchat.c.f

            /* renamed from: a  reason: collision with root package name */
            private final List f23782a;
            private final String b;
            private final String c;
            private final String d;
            private final com.xunmeng.pinduoduo.chat.api.foundation.g e;

            @Override // java.lang.Runnable
            public void run() {
                ((IMsgExternalService) Router.build("route_app_chat_message_service").getModuleService(IMsgExternalService.class)).createGroup(this.f23782a, this.b, "chat_list.html", this.c, this.d, new c.AnonymousClass1(this.e));
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23782a = list;
                this.b = str;
                this.c = str2;
                this.d = str3;
                this.e = gVar;
            }
        });
    }

    public static void i(final com.xunmeng.pinduoduo.social.common.interfaces.c<List<User>> cVar) {
        if (com.android.efix.d.c(new Object[]{cVar}, null, f23778a, true, 16731).f1422a) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("share_scene", (Number) 1);
        HttpCall.get().url(com.xunmeng.pinduoduo.timeline.momentchat.b.a.d()).method("post").params(jsonObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<ChatShareFriendsResp>() { // from class: com.xunmeng.pinduoduo.timeline.momentchat.c.c.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f23779a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, ChatShareFriendsResp chatShareFriendsResp) {
                if (!com.android.efix.d.c(new Object[]{new Integer(i), chatShareFriendsResp}, this, f23779a, false, 16730).f1422a && chatShareFriendsResp != null) {
                    com.xunmeng.pinduoduo.social.common.interfaces.c.this.a(chatShareFriendsResp.getFriendList());
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                if (com.android.efix.d.c(new Object[0], this, f23779a, false, 16732).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.social.common.interfaces.c.this.b();
            }
        }).build().execute();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ int l(ConversationEntity conversationEntity, ConversationEntity conversationEntity2) {
        if (conversationEntity == null && conversationEntity2 == null) {
            return 0;
        }
        if (conversationEntity == null) {
            return -1;
        }
        if (conversationEntity2 == null) {
            return 1;
        }
        if (conversationEntity.isTop() ^ conversationEntity2.isTop()) {
            if (conversationEntity.isTop()) {
                return -1;
            }
            return 1;
        }
        long mills = DateUtil.getMills(conversationEntity2.getUpdateTime()) - DateUtil.getMills(conversationEntity.getUpdateTime());
        if (mills == 0) {
            return 0;
        }
        if (mills <= 0) {
            return -1;
        }
        return 1;
    }

    private static <T> void n(final com.xunmeng.pinduoduo.social.common.interfaces.c<T> cVar, final T t) {
        if (!com.android.efix.d.c(new Object[]{cVar, t}, null, f23778a, true, 16729).f1422a && cVar != null) {
            ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "MomentsChatMsgHelper#postToMainThread", new Runnable(cVar, t) { // from class: com.xunmeng.pinduoduo.timeline.momentchat.c.g

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.social.common.interfaces.c f23783a;
                private final Object b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f23783a.a(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23783a = cVar;
                    this.b = t;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void m(int i, boolean z, com.xunmeng.pinduoduo.social.common.interfaces.c cVar) {
        List<ConversationEntity> conversationList = ((IMsgExternalService) Router.build("route_app_chat_message_service").getModuleService(IMsgExternalService.class)).getConversationList(i);
        if (z) {
            n(cVar, conversationList);
        } else if (cVar != null && conversationList != null) {
            cVar.a(conversationList);
        }
    }
}
