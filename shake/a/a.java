package com.xunmeng.pinduoduo.shake.a;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.shake.algorithm.h;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private h c;
    private List<Long> d = new ArrayList();
    private int e;

    public boolean a() {
        int u = l.u(this.d);
        int i = this.e;
        if (u < i || i <= 1 || p.c((Long) l.y(this.d, i - 1)) - p.c((Long) l.y(this.d, 0)) > VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT) {
            return false;
        }
        return true;
    }

    public void b(long j) {
        if (this.e <= 1) {
            return;
        }
        if (l.u(this.d) >= this.e) {
            this.d.remove(0);
        }
        this.d.add(Long.valueOf(j));
    }

    public a(h hVar) {
        this.e = -1;
        this.c = hVar;
        this.e = (10000 / hVar.k()) - 2;
    }
}
