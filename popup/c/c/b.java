package com.xunmeng.pinduoduo.popup.c.c;

import android.os.SystemClock;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.popup.e.a;
import com.xunmeng.pinduoduo.popup.network.PopupResponse;
import com.xunmeng.pinduoduo.popup.network.WhereCondition;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ac;
import java.util.Collections;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b implements a {
    private long d = SystemClock.uptimeMillis();
    private boolean e = false;
    private boolean f = false;
    private com.xunmeng.pinduoduo.popup.network.b g;
    private com.xunmeng.pinduoduo.popup.c.a.e h;

    @Override // com.xunmeng.pinduoduo.popup.c.c.a
    public void a() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074qU\u0005\u0007%s", "0", Integer.valueOf(l.q(this)));
        if (c()) {
            return;
        }
        if (this.f) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074qV", "0");
            b();
        } else if (SystemClock.uptimeMillis() - this.d > com.xunmeng.pinduoduo.popup.d.a.b.a().e()) {
            b();
        } else {
            this.f = true;
            com.xunmeng.pinduoduo.popup.c.a.e a2 = com.xunmeng.pinduoduo.popup.c.a.h().j("pdd_clipboard_cipher").a();
            if (a2 != null && !ac.c(a2.d())) {
                if (com.xunmeng.pinduoduo.popup.u.d.e((String) l.h(a2.e(), "clipboard_raw_text"))) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074rl", "0");
                    b();
                    return;
                }
                this.h = a2;
                ThreadPool.getInstance().computeTask(ThreadBiz.Popup, "ClipboardChangeTask#start", this);
                return;
            }
            b();
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.c.c.a
    public void b() {
        this.e = true;
        com.xunmeng.pinduoduo.popup.network.b bVar = this.g;
        if (bVar != null) {
            bVar.h();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xunmeng.pinduoduo.popup.c.a.e eVar;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074rz\u0005\u0007%s", "0", Integer.valueOf(l.q(this)));
        if (!c() && (eVar = this.h) != null && l.M(eVar.d()) != 0) {
            com.xunmeng.pinduoduo.popup.network.b m = com.xunmeng.pinduoduo.popup.c.a.h().m(this.h.d(), 1, new WhereCondition.a().c(Collections.singletonList("pdd_clipboard_cipher")).a(0).d(), new a.AbstractC0786a() { // from class: com.xunmeng.pinduoduo.popup.c.c.b.1
                @Override // com.xunmeng.pinduoduo.popup.e.a.AbstractC0786a
                public void b(com.xunmeng.pinduoduo.popup.network.b bVar, PopupResponse popupResponse) {
                    if (b.this.c()) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074qT", "0");
                        return;
                    }
                    com.xunmeng.pinduoduo.popup.s.e.a(com.xunmeng.pinduoduo.popup.c.a.h(), bVar, popupResponse);
                    com.xunmeng.pinduoduo.popup.c.a.h().refreshWaitingPool(com.xunmeng.pinduoduo.popup.s.e.b(com.xunmeng.pinduoduo.popup.c.a.h(), bVar, popupResponse));
                    com.xunmeng.pinduoduo.popup.c.a.h().n();
                }

                @Override // com.xunmeng.pinduoduo.popup.e.a.AbstractC0786a
                public void c(com.xunmeng.pinduoduo.popup.network.b bVar, String str) {
                }
            });
            m.z().putAll(this.h.e());
            this.g = m;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074rX\u0005\u0007%s", "0", Integer.valueOf(l.q(this)));
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074rA", "0");
    }

    public boolean c() {
        return this.e;
    }
}
