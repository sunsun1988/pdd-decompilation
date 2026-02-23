package com.xunmeng.pinduoduo.chat.service.init.oninit;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrapV2;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.service.init.oninit.ResetUnreadCountUtil;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ResetUnreadCountUtil {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.service.init.oninit.ResetUnreadCountUtil$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.chat.api.foundation.g<Response> {
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        AnonymousClass1(String str, String str2) {
            this.c = str;
            this.d = str2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void f(String str, String str2, UnreadCountInfo unreadCountInfo) {
            String str3;
            String str4;
            Conversation l;
            if (unreadCountInfo.chatTypeId == com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(2).e()) {
                str4 = com.xunmeng.pinduoduo.chat.datasdk.sdk.model.g.a(com.aimi.android.common.auth.b.g(), unreadCountInfo.convUid);
                str2 = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(2);
            } else {
                if (unreadCountInfo.chatTypeId == com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(1).e()) {
                    str3 = unreadCountInfo.convUid;
                } else if (unreadCountInfo.chatTypeId == com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(6).e()) {
                    str4 = unreadCountInfo.convUid;
                } else {
                    str = com.pushsdk.a.d;
                    str3 = str;
                }
                l = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(str).l(str3);
                if (l == null && l.getUnreadCount() < unreadCountInfo.unreadCount) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000732L\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(unreadCountInfo.chatTypeId), unreadCountInfo.convUid, Integer.valueOf(unreadCountInfo.unreadCount), Integer.valueOf(l.getUnreadCount()));
                    String lastReadMsgId = l.getLastReadMsgId();
                    if (TextUtils.isEmpty(lastReadMsgId)) {
                        return;
                    }
                    com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.b.a(unreadCountInfo.convUid, com.pushsdk.a.d, lastReadMsgId, str, new com.xunmeng.pinduoduo.chat.api.foundation.g<String>() { // from class: com.xunmeng.pinduoduo.chat.service.init.oninit.ResetUnreadCountUtil.1.1
                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                        /* renamed from: d */
                        public void a(String str5) {
                        }

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                        public void b(String str5, Object obj) {
                        }
                    });
                    return;
                }
            }
            String str5 = str2;
            str3 = str4;
            str = str5;
            l = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(str).l(str3);
            if (l == null) {
            }
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        /* renamed from: e */
        public void a(Response response) {
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_print_response_to_log_5830", true)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000732f\u0005\u0007%s", "0", com.xunmeng.pinduoduo.chat.api.foundation.f.e(response));
            }
            m.b i = m.b.i(response.unreadCountInfos);
            final String str = this.c;
            final String str2 = this.d;
            i.m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, str, str2) { // from class: com.xunmeng.pinduoduo.chat.service.init.oninit.k

                /* renamed from: a  reason: collision with root package name */
                private final ResetUnreadCountUtil.AnonymousClass1 f12846a;
                private final String b;
                private final String c;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f12846a.f(this.b, this.c, (ResetUnreadCountUtil.UnreadCountInfo) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12846a = this;
                    this.b = str;
                    this.c = str2;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        public void b(String str, Object obj) {
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.service.init.oninit.ResetUnreadCountUtil$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass2 extends NetworkWrapV2.a<Response> {
        final /* synthetic */ com.xunmeng.pinduoduo.chat.api.foundation.g e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Class cls, com.xunmeng.pinduoduo.chat.api.foundation.g gVar) {
            super(cls);
            this.e = gVar;
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrapV2.a
        /* renamed from: f */
        public void a(NetworkWrapV2.b bVar, final Response response) {
            if (bVar == null && response != null) {
                if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_use_new_background_thread_5800", true)) {
                    ThreadPool threadPool = ThreadPool.getInstance();
                    ThreadBiz threadBiz = ThreadBiz.Chat;
                    final com.xunmeng.pinduoduo.chat.api.foundation.g gVar = this.e;
                    threadPool.ioTask(threadBiz, "ResetUnreadCountUtil#requestRemote", new Runnable(gVar, response) { // from class: com.xunmeng.pinduoduo.chat.service.init.oninit.l

                        /* renamed from: a  reason: collision with root package name */
                        private final com.xunmeng.pinduoduo.chat.api.foundation.g f12847a;
                        private final ResetUnreadCountUtil.Response b;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f12847a.a(this.b);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f12847a = gVar;
                            this.b = response;
                        }
                    });
                    return;
                }
                this.e.a(response);
                return;
            }
            com.xunmeng.pinduoduo.chat.api.foundation.g gVar2 = this.e;
            gVar2.b(com.pushsdk.a.d + bVar.f8959a, bVar.b);
            PLog.logE("ResetUnreadCountUtil", com.pushsdk.a.d + com.xunmeng.pinduoduo.chat.api.foundation.f.e(bVar), "0");
        }
    }

    private static void c(com.xunmeng.pinduoduo.chat.api.foundation.g<Response> gVar) {
        Request request = new Request(null);
        request.size = 10;
        ArrayList arrayList = new ArrayList();
        int e = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(1).e();
        int e2 = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(6).e();
        int e3 = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(2).e();
        arrayList.add(Integer.valueOf(e));
        arrayList.add(Integer.valueOf(e2));
        arrayList.add(Integer.valueOf(e3));
        request.chatTypeIds = arrayList;
        NetworkWrapV2.c("/api/prairie/chat/conv/get_unread_count_list", com.xunmeng.pinduoduo.chat.api.foundation.f.e(request), com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.group.f.a(), new AnonymousClass2(Response.class, gVar));
    }

    public static void a() {
        String h = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(1);
        String h2 = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(6);
        if (com.aimi.android.common.auth.b.K() && com.xunmeng.pinduoduo.chat.datasdk.sync.b.b(h) && com.xunmeng.pinduoduo.chat.datasdk.sync.b.b(h2) && com.xunmeng.pinduoduo.chat.mallsdk.g.a().c()) {
            com.xunmeng.pinduoduo.chat.newChat.init.g.a();
            if (b(com.xunmeng.pinduoduo.chat.sync.b.b.y().b("last_reset_unread_time"))) {
                return;
            }
            com.xunmeng.pinduoduo.chat.sync.b.b y = com.xunmeng.pinduoduo.chat.sync.b.b.y();
            y.putString("last_reset_unread_time", com.pushsdk.a.d + TimeStamp.getRealLocalTimeV2());
            c(new AnonymousClass1(h, h2));
        }
    }

    private static boolean b(String str) {
        if (TimeStamp.getRealLocalTimeV2() - com.xunmeng.pinduoduo.basekit.commonutil.b.b(str) < 86400000) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class Request {
        public List<Integer> chatTypeIds;
        public int size;

        /* synthetic */ Request(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Request() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class Response {
        public List<UnreadCountInfo> unreadCountInfos;

        private Response() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class UnreadCountInfo {
        public int chatTypeId;
        public String convUid;
        public int unreadCount;

        private UnreadCountInfo() {
        }
    }
}
