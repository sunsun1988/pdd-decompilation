package com.xunmeng.pinduoduo.chat.daren.userinfo;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.subconv.DarenConversation;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static void a(List<Conversation> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            List k = m.b.i(list).o(b.f10780a).k();
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(k) != 0 && com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_refresh_daren_info_on_conversation_5590", true)) {
                final f fVar = new f(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(0));
                final List k2 = m.b.i(k).n(c.f10781a).k();
                PLog.logI("DarenUserInfoHelper", "fill daren user info : " + k2, "0");
                ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "DarenUserInfoHelper#refreshDarenInfo", new Runnable(fVar, k2) { // from class: com.xunmeng.pinduoduo.chat.daren.userinfo.d

                    /* renamed from: a  reason: collision with root package name */
                    private final e f10782a;
                    private final List b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f10782a.a(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10782a = fVar;
                        this.b = k2;
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean c(Conversation conversation) {
        return conversation instanceof DarenConversation;
    }
}
