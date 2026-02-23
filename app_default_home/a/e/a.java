package com.xunmeng.pinduoduo.app_default_home.a.e;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_default_home.a.b.d;
import com.xunmeng.pinduoduo.app_default_home.g;
import com.xunmeng.pinduoduo.app_default_home.i;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private com.xunmeng.pinduoduo.app_default_home.a.b.b e;
    private com.xunmeng.pinduoduo.app_default_home.a.b.b f;

    public void a(String str, i iVar, g gVar, d dVar) {
        PLog.logI("PddHome.AlmightyManager", "start(). org = " + str, "0");
        g(str, iVar, gVar, dVar);
        com.xunmeng.pinduoduo.app_default_home.a.b.b bVar = this.e;
        if (bVar != null) {
            bVar.b();
        }
        com.xunmeng.pinduoduo.app_default_home.a.b.b bVar2 = this.f;
        if (bVar2 != null) {
            bVar2.b();
        }
    }

    public void b(String str, i iVar, g gVar, d dVar) {
        PLog.logI("PddHome.AlmightyManager", "startOnlyCommon(). org = " + str, "0");
        if (this.f == null) {
            this.f = new com.xunmeng.pinduoduo.app_default_home.a.c.d(iVar, dVar);
        }
        this.f.b();
    }

    public void c() {
        com.xunmeng.pinduoduo.app_default_home.a.b.b bVar = this.e;
        if (bVar != null) {
            bVar.c();
        }
        com.xunmeng.pinduoduo.app_default_home.a.b.b bVar2 = this.f;
        if (bVar2 != null) {
            bVar2.c();
            this.f = null;
        }
        this.e = null;
    }

    public void d() {
        com.xunmeng.pinduoduo.app_default_home.a.b.b bVar = this.e;
        if (bVar != null) {
            bVar.e();
        }
        com.xunmeng.pinduoduo.app_default_home.a.b.b bVar2 = this.f;
        if (bVar2 != null) {
            bVar2.e();
        }
    }

    private void g(String str, i iVar, g gVar, d dVar) {
        if (com.xunmeng.pinduoduo.app_default_home.util.i.h(str)) {
            this.e = new com.xunmeng.pinduoduo.app_default_home.a.g.a(iVar, gVar, dVar);
        } else if (com.xunmeng.pinduoduo.app_default_home.util.i.i(str)) {
            this.e = new com.xunmeng.pinduoduo.app_default_home.a.a.a(iVar, gVar, dVar);
        } else if (com.xunmeng.pinduoduo.app_default_home.util.i.j(str)) {
            this.e = new com.xunmeng.pinduoduo.app_default_home.a.a.a(iVar, gVar, dVar);
        }
        this.f = new com.xunmeng.pinduoduo.app_default_home.a.c.d(iVar, dVar);
    }
}
