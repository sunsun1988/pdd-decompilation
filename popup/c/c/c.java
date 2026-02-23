package com.xunmeng.pinduoduo.popup.c.c;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.popup.e.a;
import com.xunmeng.pinduoduo.popup.network.PopupResponse;
import com.xunmeng.pinduoduo.popup.network.WhereCondition;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c implements a {
    private com.xunmeng.pinduoduo.popup.network.b f;
    private volatile boolean e = false;
    public com.xunmeng.pinduoduo.popup.c.a c = com.xunmeng.pinduoduo.popup.c.a.h();
    private WhereCondition g = new WhereCondition.a().a(2).d();

    @Override // com.xunmeng.pinduoduo.popup.c.c.a
    public void b() {
        this.e = true;
        com.xunmeng.pinduoduo.popup.network.b bVar = this.f;
        if (bVar != null) {
            bVar.h();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074qO\u0005\u0007%s", "0", Integer.valueOf(l.q(this)));
        com.xunmeng.pinduoduo.popup.c.a.e eVar = new com.xunmeng.pinduoduo.popup.c.a.e();
        eVar.f(this.c.k());
        if (com.xunmeng.pinduoduo.popup.g.b.b()) {
            h(eVar);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074rs\u0005\u0007%s", "0", Integer.valueOf(l.q(this)));
    }

    private void h(com.xunmeng.pinduoduo.popup.c.a.e eVar) {
        if (d()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074ru", "0");
            return;
        }
        com.xunmeng.pinduoduo.popup.network.b m = this.c.m(eVar.d(), 2, this.g, new a.AbstractC0786a() { // from class: com.xunmeng.pinduoduo.popup.c.c.c.1
            @Override // com.xunmeng.pinduoduo.popup.e.a.AbstractC0786a
            public void c(com.xunmeng.pinduoduo.popup.network.b bVar, String str) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074rx\u0005\u0007%s", "0", str);
            }

            @Override // com.xunmeng.pinduoduo.popup.e.a.AbstractC0786a
            public void b(com.xunmeng.pinduoduo.popup.network.b bVar, PopupResponse popupResponse) {
                if (c.this.d()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074rn", "0");
                    return;
                }
                com.xunmeng.pinduoduo.popup.s.e.a(c.this.c, bVar, popupResponse);
                c.this.c.refreshWaitingPool(com.xunmeng.pinduoduo.popup.s.e.b(c.this.c, bVar, popupResponse));
                c.this.c.n();
            }
        });
        m.z().putAll(eVar.e());
        this.f = m;
    }

    @Override // com.xunmeng.pinduoduo.popup.c.c.a
    public void a() {
        ThreadPool.getInstance().computeTask(ThreadBiz.Popup, "FloatPopupTask#start", this);
    }

    public boolean d() {
        return this.e;
    }
}
