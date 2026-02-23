package com.xunmeng.pinduoduo.classification.h;

import com.xunmeng.pinduoduo.classification.entity.BackSearchEntity;
import com.xunmeng.pinduoduo.classification.f.d;
import com.xunmeng.pinduoduo.classification.f.e;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements e {
    private int k = -1;
    private int l = -1;
    private boolean m = false;
    private int n = 0;

    public void e() {
        this.l = -1;
        this.k = -1;
    }

    public boolean i(int i, int i2, d dVar) {
        if (i2 > 0 && d(i)) {
            dVar.n(i);
            this.m = false;
            return true;
        }
        this.m = true;
        return false;
    }

    @Override // com.xunmeng.pinduoduo.classification.f.e
    public boolean a(int i) {
        if (this.k < i) {
            this.k = i;
            return true;
        }
        return false;
    }

    public void c(int i) {
        this.l = Math.max(i, this.l);
    }

    public boolean d(int i) {
        if (i > this.l) {
            return true;
        }
        return false;
    }

    public void j(BackSearchEntity backSearchEntity, boolean z) {
        if (!z && this.m) {
            backSearchEntity.setDiscardFlag(true);
        }
        this.m = false;
    }

    @Override // com.xunmeng.pinduoduo.classification.f.e
    public void b(int i) {
        c(i);
    }

    public void g(int i) {
        this.n = i;
    }

    public int f() {
        return this.l;
    }

    public int h() {
        return this.n;
    }
}
