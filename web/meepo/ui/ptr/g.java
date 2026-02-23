package com.xunmeng.pinduoduo.web.meepo.ui.ptr;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class g implements f {
    private f i;
    private g j;

    @Override // com.xunmeng.pinduoduo.web.meepo.ui.ptr.f
    public void c(UPtrFrameLayout uPtrFrameLayout) {
        g gVar = this;
        do {
            f l = gVar.l();
            if (l != null) {
                l.c(uPtrFrameLayout);
            }
            gVar = gVar.j;
        } while (gVar != null);
    }

    @Override // com.xunmeng.pinduoduo.web.meepo.ui.ptr.f
    public void e(UPtrFrameLayout uPtrFrameLayout) {
        g gVar = this;
        do {
            f l = gVar.l();
            if (l != null) {
                l.e(uPtrFrameLayout);
            }
            gVar = gVar.j;
        } while (gVar != null);
    }

    @Override // com.xunmeng.pinduoduo.web.meepo.ui.ptr.f
    public void f(UPtrFrameLayout uPtrFrameLayout) {
        g gVar = this;
        do {
            f l = gVar.l();
            if (l != null) {
                l.f(uPtrFrameLayout);
            }
            gVar = gVar.j;
        } while (gVar != null);
    }

    @Override // com.xunmeng.pinduoduo.web.meepo.ui.ptr.f
    public void g(UPtrFrameLayout uPtrFrameLayout, boolean z, byte b, com.xunmeng.pinduoduo.web.meepo.ui.ptr.a.a aVar) {
        g gVar = this;
        do {
            f l = gVar.l();
            if (l != null) {
                l.g(uPtrFrameLayout, z, b, aVar);
            }
            gVar = gVar.j;
        } while (gVar != null);
    }

    public static void b(g gVar, f fVar) {
        if (fVar == null || gVar == null) {
            return;
        }
        if (gVar.i == null) {
            gVar.i = fVar;
            return;
        }
        while (!gVar.k(fVar)) {
            g gVar2 = gVar.j;
            if (gVar2 == null) {
                g gVar3 = new g();
                gVar3.i = fVar;
                gVar.j = gVar3;
                return;
            }
            gVar = gVar2;
        }
    }

    public static g h() {
        return new g();
    }

    private boolean k(f fVar) {
        f fVar2 = this.i;
        if (fVar2 != null && fVar2 == fVar) {
            return true;
        }
        return false;
    }

    public boolean a() {
        if (this.i != null) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.web.meepo.ui.ptr.f
    public void d(UPtrFrameLayout uPtrFrameLayout) {
        if (!a()) {
            return;
        }
        g gVar = this;
        do {
            f l = gVar.l();
            if (l != null) {
                l.d(uPtrFrameLayout);
            }
            gVar = gVar.j;
        } while (gVar != null);
    }

    private g() {
    }

    private f l() {
        return this.i;
    }
}
