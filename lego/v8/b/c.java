package com.xunmeng.pinduoduo.lego.v8.b;

import com.xunmeng.pinduoduo.aop_defensor.p;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static final Integer f16766a = 1;
    public static final Integer b = 2;
    private f i;
    private f j;
    private b k;

    public boolean c(Long l) {
        b bVar = this.k;
        if (bVar != null && p.g(bVar.e(l))) {
            return true;
        }
        return false;
    }

    public boolean d(Long l) {
        f fVar = this.i;
        if (fVar != null && p.g(fVar.c(l))) {
            return true;
        }
        return false;
    }

    public boolean e(Long l) {
        f fVar = this.j;
        if (fVar != null && p.g(fVar.c(l))) {
            return true;
        }
        return false;
    }

    public void f(f fVar) {
        this.i = fVar;
    }

    public void g(f fVar) {
        this.j = fVar;
    }

    public void h(b bVar) {
        this.k = bVar;
    }
}
