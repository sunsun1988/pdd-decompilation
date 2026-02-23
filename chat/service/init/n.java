package com.xunmeng.pinduoduo.chat.service.init;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.service.init.oninit.ResetUnreadCountUtil;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class n extends com.xunmeng.pinduoduo.chat.api.foundation.a {
    public static n a() {
        return (n) com.xunmeng.pinduoduo.chat.api.foundation.o.a(n.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void b() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000732I", "0");
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mallsdk_enter_background_5730", true)) {
            com.xunmeng.pinduoduo.chat.mallsdk.g.a().g();
        }
        ResetUnreadCountUtil.a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.api.foundation.a
    public void p() {
        if (!com.aimi.android.common.auth.b.K()) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000732h", "0");
        } else {
            ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "SDKService#onEnterBackground", o.f12838a);
        }
    }

    private n() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.api.foundation.a
    public void l() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.api.foundation.a
    public void o() {
    }
}
