package com.xunmeng.pinduoduo.m2.core;

import com.xunmeng.pinduoduo.m2.core.ak;
import com.xunmeng.pinduoduo.m2.m2function.M2Error;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ag implements an {

    /* renamed from: a  reason: collision with root package name */
    public ah f17255a = null;
    public ah b = null;
    public ah c = null;
    public ah d = null;
    public ah e = null;
    public ah f = null;
    public ah g = null;
    public ah h = null;
    public ah[] i = new ah[8];
    public ah[] j = new ah[8];
    public ah k = new ah();
    public ah l = null;
    public ah m = null;

    private void D() {
        for (int i = 0; i < 8; i++) {
            ah ahVar = new ah();
            ahVar.aF = 8;
            ahVar.az = new ak.a();
            ak.a aVar = new ak.a();
            aVar.c = true;
            aVar.d = 7;
            ahVar.az = aVar;
            ahVar.f().f = 3;
            ah g = ah.g((ak.a) ahVar.az, this.h);
            g.N("name", new ah(M2Error.f17268a[i]));
            g.al("name", 2);
            ahVar.bB(g);
            ahVar.am(10, 7);
            this.i[i] = ahVar;
            ahVar.f17245a = this.g;
            this.j[i] = g;
            g.ar = 16;
        }
    }

    public ag() {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            B();
        } catch (Exception unused) {
            com.xunmeng.pinduoduo.lego.log.d.h("initGlobalBuiltin", "init error");
        }
        long currentTimeMillis2 = System.currentTimeMillis();
        com.xunmeng.pinduoduo.lego.log.d.h("initGlobalBuiltin", "initGlobalBuiltin " + (currentTimeMillis2 - currentTimeMillis) + "ms");
    }

    private static void C(ah ahVar, String str, ah ahVar2) {
        ahVar.U(str, ah.bi("Symbol." + str, ahVar2), 7);
    }

    public void B() {
        ah ahVar = new ah();
        ahVar.aF = 6;
        ahVar.f17245a = null;
        this.e = ahVar;
        ah ahVar2 = new ah();
        this.d = ahVar2;
        ahVar2.aF = 8;
        ak.a aVar = new ak.a();
        aVar.c = true;
        aVar.d = 2;
        aVar.j(ah.bn());
        this.d.az = aVar;
        ah g = ah.g((ak.a) this.d.az, this.e);
        this.f = g;
        g.aF = 8;
        ak.a aVar2 = new ak.a();
        aVar2.c = true;
        this.f.az = aVar2;
        this.d.bB(this.f);
        this.d.am(10, 7);
        this.d.f17245a = this.f;
        ah ahVar3 = new ah();
        this.c = ahVar3;
        ahVar3.aF = 8;
        ak.a aVar3 = new ak.a();
        aVar3.c = true;
        aVar3.d = 0;
        this.c.az = aVar3;
        this.c.f17245a = this.f;
        this.c.bB(this.e);
        this.c.am(10, 7);
        ah ahVar4 = new ah();
        this.f17255a = ahVar4;
        ahVar4.aF = 8;
        ak.a aVar4 = new ak.a();
        aVar4.c = true;
        aVar4.d = 1;
        this.f17255a.az = aVar4;
        this.f17255a.f17245a = this.f;
        ah g2 = ah.g((ak.a) this.f17255a.az, this.e);
        this.b = g2;
        this.f17255a.bB(g2);
        this.f17255a.am(10, 7);
        this.b.aF = 5;
        this.b.bI();
        this.b.e(false);
        this.k.aF = 8;
        this.k.f17245a = this.f;
        ak.a aVar5 = new ak.a();
        aVar5.c = true;
        aVar5.d = 8;
        this.k.az = aVar5;
        ah g3 = ah.g((ak.a) this.k.az, this.e);
        this.l = g3;
        g3.W(8, "valueOf", 4, this.f, 0);
        this.k.bB(this.l);
        C(this.k, "iterator", this.l);
        C(this.k, "replace", this.l);
        C(this.k, "search", this.l);
        C(this.k, "split", this.l);
        C(this.k, "toPrimitive", this.l);
        C(this.k, "isRegExp", this.l);
        C(this.k, "toStringTag", this.l);
        C(this.k, "species", this.l);
        C(this.k, "hasInstance", this.l);
        C(this.k, "isConcatSpreadable", this.l);
        C(this.k, "match", this.l);
        C(this.k, "unscopables", this.l);
        C(this.k, "matchAll", this.l);
        C(this.k, "asyncIterator", this.l);
        ah ahVar5 = new ah();
        this.g = ahVar5;
        ahVar5.aF = 8;
        ak.a aVar6 = new ak.a();
        aVar6.c = true;
        aVar6.d = 7;
        this.g.az = aVar6;
        this.g.f17245a = this.f;
        ah g4 = ah.g((ak.a) this.g.az, this.e);
        g4.U("name", new ah("Error"), 2);
        this.g.bB(g4);
        this.g.am(10, 7);
        this.h = g4;
        g4.ar = 16;
        D();
    }

    @Override // com.xunmeng.pinduoduo.m2.core.an
    public void A(ah ahVar) {
        this.m = ahVar;
    }

    @Override // com.xunmeng.pinduoduo.m2.core.an
    public ah n() {
        return this.f17255a;
    }

    @Override // com.xunmeng.pinduoduo.m2.core.an
    public ah o() {
        return this.b;
    }

    @Override // com.xunmeng.pinduoduo.m2.core.an
    public ah p() {
        return this.c;
    }

    @Override // com.xunmeng.pinduoduo.m2.core.an
    public ah q() {
        return this.d;
    }

    @Override // com.xunmeng.pinduoduo.m2.core.an
    public ah r() {
        return this.e;
    }

    @Override // com.xunmeng.pinduoduo.m2.core.an
    public ah s() {
        return this.f;
    }

    @Override // com.xunmeng.pinduoduo.m2.core.an
    public ah t() {
        return this.g;
    }

    @Override // com.xunmeng.pinduoduo.m2.core.an
    public ah u() {
        return this.h;
    }

    @Override // com.xunmeng.pinduoduo.m2.core.an
    public ah[] v() {
        return this.i;
    }

    @Override // com.xunmeng.pinduoduo.m2.core.an
    public ah[] w() {
        return this.j;
    }

    @Override // com.xunmeng.pinduoduo.m2.core.an
    public ah x() {
        return this.k;
    }

    @Override // com.xunmeng.pinduoduo.m2.core.an
    public ah y() {
        return this.l;
    }

    @Override // com.xunmeng.pinduoduo.m2.core.an
    public ah z() {
        return this.m;
    }
}
