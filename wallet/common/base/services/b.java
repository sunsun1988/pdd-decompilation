package com.xunmeng.pinduoduo.wallet.common.base.services;

import android.os.Message;
import android.os.SystemClock;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b implements PddHandler.b {
    private final WeakReference<com.xunmeng.pinduoduo.wallet.common.base.c> c;
    private final PddHandler d = ThreadPool.getInstance().newMainHandler(ThreadBiz.Wallet, this);

    public void a() {
        this.d.removeMessages(1);
    }

    public void b(String str) {
        this.d.removeMessages(1);
        this.d.sendMessageAtTime("DDPay.LoadingHandler#loadingWithDelay", Message.obtain(null, 1, str), SystemClock.uptimeMillis() + 500);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
    public void handleMessage(Message message) {
        com.xunmeng.pinduoduo.wallet.common.base.c cVar;
        if (1 == message.what && (cVar = this.c.get()) != null && cVar.isLegallyLoading()) {
            String str = null;
            Object obj = message.obj;
            if (obj instanceof String) {
                str = (String) obj;
            }
            cVar.showLoading(str, new String[0]);
        }
    }

    public b(com.xunmeng.pinduoduo.wallet.common.base.c cVar) {
        this.c = new WeakReference<>(cVar);
    }
}
