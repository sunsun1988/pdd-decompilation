package com.xunmeng.pinduoduo.basekit.message.c;

import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public final class e {
    private d d;
    private d e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(d dVar) {
        if (dVar == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072LP", "0");
            return;
        }
        d dVar2 = this.e;
        if (dVar2 != null) {
            dVar2.c = dVar;
            this.e = dVar;
        } else if (this.d == null) {
            this.e = dVar;
            this.d = dVar;
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072LQ", "0");
            return;
        }
        notifyAll();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized d b() {
        d dVar;
        dVar = this.d;
        if (dVar != null) {
            d dVar2 = dVar.c;
            this.d = dVar2;
            if (dVar2 == null) {
                this.e = null;
            }
        }
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized d c(int i) throws InterruptedException {
        if (this.d == null) {
            wait(i);
        }
        return b();
    }
}
