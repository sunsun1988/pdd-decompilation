package com.xunmeng.pinduoduo.index.a.d;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.index.a.b.b;
import com.xunmeng.pinduoduo.index.a.b.c;
import com.xunmeng.pinduoduo.index.a.b.d;
import com.xunmeng.pinduoduo.index.a.b.e;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private b c;

    public void a(String str, d dVar, e eVar, c cVar) {
        PLog.logI("PddHome.Index_AlmightyManager", "start(). org = " + str, "0");
        d(str, dVar, eVar, cVar);
        b bVar = this.c;
        if (bVar != null) {
            bVar.c();
        }
    }

    public void b() {
        b bVar = this.c;
        if (bVar != null) {
            bVar.d();
        }
        this.c = null;
    }

    private void d(String str, d dVar, e eVar, c cVar) {
        if (com.xunmeng.pinduoduo.index.a.b.a.a(str)) {
            this.c = new com.xunmeng.pinduoduo.index.a.e.e(dVar, eVar, cVar);
        } else if (com.xunmeng.pinduoduo.index.a.b.a.b(str)) {
            this.c = new com.xunmeng.pinduoduo.index.a.a.a(dVar, eVar, cVar);
        } else if (com.xunmeng.pinduoduo.index.a.b.a.c(str)) {
            this.c = new com.xunmeng.pinduoduo.index.a.a.a(dVar, eVar, cVar);
        }
    }
}
