package com.xunmeng.pinduoduo.web.resourceprefetch;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.web.resourceprefetch.l;
import java.lang.ref.WeakReference;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class m implements l.a {
    private volatile boolean d = false;
    private volatile Queue<com.xunmeng.pinduoduo.web.resourceprefetch.a.a> e;
    private String f;
    private WeakReference<l> g;

    public void b() {
        l lVar;
        this.d = true;
        WeakReference<l> weakReference = this.g;
        if (weakReference != null && (lVar = weakReference.get()) != null) {
            lVar.c = true;
        }
    }

    private void h() {
        if (this.e != null && this.e.size() != 0) {
            if (this.d) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u0007676", "0");
                return;
            }
            com.xunmeng.pinduoduo.web.resourceprefetch.a.a poll = this.e.poll();
            if (poll == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u0007677", "0");
                h();
                return;
            }
            l lVar = new l(this, poll, this.f);
            this.g = new WeakReference<>(lVar);
            lVar.e();
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000766m", "0");
    }

    public void c(String str) {
        Queue<com.xunmeng.pinduoduo.web.resourceprefetch.a.a> b = com.xunmeng.pinduoduo.web.resourceprefetch.a.b.a().b(str);
        if (b == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000765t", "0");
            return;
        }
        this.d = false;
        Logger.logI(com.pushsdk.a.d, "\u0005\u000766l", "0");
        this.e = new ConcurrentLinkedQueue(b);
        this.f = str;
        h();
    }

    @Override // com.xunmeng.pinduoduo.web.resourceprefetch.l.a
    public void a() {
        h();
    }
}
