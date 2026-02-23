package com.xunmeng.pinduoduo.faceantispoofing;

import android.app.Application;
import android.content.Context;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.faceantispoofing.b.a;
import com.xunmeng.pinduoduo.faceantispoofing.b.a.b;
import com.xunmeng.pinduoduo.faceantispoofing.b.c;
import com.xunmeng.pinduoduo.faceantispoofing.b.m;
import com.xunmeng.pinduoduo.faceantispoofing.b.o;
import com.xunmeng.pinduoduo.threadpool.PddHandler;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements a.InterfaceC0634a {
    private com.xunmeng.pinduoduo.faceantispoofing.a.a n;
    private com.xunmeng.pinduoduo.faceantispoofing.c.a o;
    private final com.xunmeng.pinduoduo.faceantispoofing.b.a p;
    private final c q;
    private final o r;

    @Override // com.xunmeng.pinduoduo.faceantispoofing.b.a.InterfaceC0634a
    public void a(int i, int i2) {
        com.xunmeng.pinduoduo.faceantispoofing.c.a aVar = this.o;
        if (aVar != null) {
            aVar.onCameraOpened(i, i2);
        }
        this.q.e();
    }

    @Override // com.xunmeng.pinduoduo.faceantispoofing.b.a.InterfaceC0634a
    public void b(int i) {
        com.xunmeng.pinduoduo.faceantispoofing.c.a aVar = this.o;
        if (aVar != null) {
            aVar.onResultFail(i);
        }
    }

    @Override // com.xunmeng.pinduoduo.faceantispoofing.b.a.InterfaceC0634a
    public void c(int i) {
        com.xunmeng.pinduoduo.faceantispoofing.c.a aVar = this.o;
        if (aVar != null) {
            aVar.onCameraOpenFail(i);
        }
    }

    @Override // com.xunmeng.pinduoduo.faceantispoofing.b.a.InterfaceC0634a
    public void d(byte[] bArr, int i, int i2, int i3, int i4) {
        this.q.t(bArr, i, i2, i3, i4);
    }

    public void e() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073n2", "0");
        this.p.b();
    }

    public View f() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073n3", "0");
        return this.p.d();
    }

    public boolean g(com.xunmeng.pinduoduo.faceantispoofing.data.a aVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073n5", "0");
        return this.q.s(aVar);
    }

    public void h() {
        this.q.u();
    }

    public void i() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073n6", "0");
        this.p.e();
    }

    public void j() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073n7", "0");
        this.p.f();
    }

    public void k() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073n8", "0");
        this.p.g();
        l();
    }

    public void l() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073n9", "0");
        this.r.b(3);
        this.q.x();
    }

    public void m() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073na", "0");
        this.p.h();
        this.r.c();
        this.q.y();
        this.n = null;
        this.o = null;
    }

    public a(Application application, PddHandler pddHandler, b bVar, com.xunmeng.pinduoduo.faceantispoofing.a.a aVar) {
        Context applicationContext = application.getApplicationContext();
        this.n = aVar;
        this.o = aVar.d;
        com.xunmeng.pinduoduo.faceantispoofing.b.b.a(bVar);
        com.xunmeng.pinduoduo.faceantispoofing.b.a aVar2 = new com.xunmeng.pinduoduo.faceantispoofing.b.a(applicationContext, this, this.n.c, this.n.g, this.n.h);
        this.p = aVar2;
        o oVar = new o(aVar2.f14877a, aVar);
        this.r = oVar;
        this.q = new c(applicationContext, pddHandler, aVar, oVar);
        s();
    }

    private void s() {
        String b = m.b();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073mt\u0005\u0007%s", "0", b);
        if (m.f(b)) {
            com.xunmeng.pinduoduo.faceantispoofing.a.a aVar = this.n;
            if (aVar != null) {
                aVar.f = b;
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.faceantispoofing.c.a aVar2 = this.o;
        if (aVar2 != null) {
            aVar2.onResultFail(10020);
        }
    }
}
