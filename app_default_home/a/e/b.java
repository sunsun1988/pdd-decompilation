package com.xunmeng.pinduoduo.app_default_home.a.e;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_default_home.a.b.d;
import com.xunmeng.pinduoduo.app_default_home.i;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private com.xunmeng.pinduoduo.app_default_home.a.b.b c;

    private void d(i iVar, d dVar) {
        this.c = new com.xunmeng.pinduoduo.app_default_home.a.d.b(iVar, dVar);
    }

    public void a(i iVar, d dVar) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000721f", "0");
        d(iVar, dVar);
        com.xunmeng.pinduoduo.app_default_home.a.b.b bVar = this.c;
        if (bVar != null) {
            bVar.b();
        }
    }

    public void b() {
        com.xunmeng.pinduoduo.app_default_home.a.b.b bVar = this.c;
        if (bVar != null) {
            bVar.c();
        }
        this.c = null;
    }
}
