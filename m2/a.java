package com.xunmeng.pinduoduo.m2;

import com.xunmeng.el.v8.core.f;
import com.xunmeng.pinduoduo.lego.log.d;
import com.xunmeng.pinduoduo.m2.core.ah;
import com.xunmeng.pinduoduo.m2.core.ar;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private String[] d = new String[1024];
    private int f = 0;
    private int e = 0;

    public void a(f fVar, String str) {
        d.f("M2Log", str);
        if (fVar.ab()) {
            String[] strArr = this.d;
            int i = this.f;
            strArr[i] = str;
            this.f = (i + 1) % 1024;
            int i2 = this.e;
            if (i2 < 1024) {
                this.e = i2 + 1;
            }
        }
    }

    public void b(f fVar) {
        ah bf = ah.bf(this.e, fVar);
        for (int i = this.f; i < this.e; i++) {
            bf.bN(new ah(this.d[i]));
        }
        for (int i2 = 0; i2 < this.f; i2++) {
            bf.bN(new ah(this.d[i2]));
        }
        ar.h(bf, fVar);
    }

    public void c(f fVar) {
        this.d = new String[1024];
        this.f = 0;
        this.e = 0;
        ar.k(fVar);
    }
}
