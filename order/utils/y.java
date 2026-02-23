package com.xunmeng.pinduoduo.order.utils;

import android.support.v4.util.j$$ExternalSynthetic0;
import android.support.v7.d.c;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.order.a.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class y extends c.a {
    public Map<Integer, Boolean> f = new HashMap();
    private ArrayList<a.C0763a> i;
    private ArrayList<a.C0763a> j;

    @Override // android.support.v7.d.c.a
    public int a() {
        Logger.logI("OrderDiffCallBack", "getOldListSize: " + com.xunmeng.pinduoduo.aop_defensor.l.v(this.i), "0");
        return com.xunmeng.pinduoduo.aop_defensor.l.v(this.i);
    }

    @Override // android.support.v7.d.c.a
    public int b() {
        if (this.j != null) {
            Logger.logI("OrderDiffCallBack", "getNewListSize: " + com.xunmeng.pinduoduo.aop_defensor.l.v(this.j), "0");
            return com.xunmeng.pinduoduo.aop_defensor.l.v(this.j);
        }
        return 0;
    }

    @Override // android.support.v7.d.c.a
    public boolean c(int i, int i2) {
        if (((a.C0763a) com.xunmeng.pinduoduo.aop_defensor.l.z(this.i, i)).f18671a == ((a.C0763a) com.xunmeng.pinduoduo.aop_defensor.l.z(this.j, i2)).f18671a) {
            if (1 != ((a.C0763a) com.xunmeng.pinduoduo.aop_defensor.l.z(this.j, i2)).f18671a) {
                return true;
            }
            return j$$ExternalSynthetic0.m0(((a.C0763a) com.xunmeng.pinduoduo.aop_defensor.l.z(this.i, i)).b, ((a.C0763a) com.xunmeng.pinduoduo.aop_defensor.l.z(this.j, i2)).b);
        }
        return false;
    }

    @Override // android.support.v7.d.c.a
    public boolean d(int i, int i2) {
        int i3 = ((a.C0763a) com.xunmeng.pinduoduo.aop_defensor.l.z(this.j, i2)).f18671a;
        if (i3 == 1) {
            return !((a.C0763a) com.xunmeng.pinduoduo.aop_defensor.l.z(this.j, i2)).c;
        }
        if (!this.f.containsKey(Integer.valueOf(i3)) || !Boolean.TRUE.equals(com.xunmeng.pinduoduo.aop_defensor.l.h(this.f, Integer.valueOf(i3)))) {
            return true;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.f, Integer.valueOf(i3), false);
        return false;
    }

    public void g(int i) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.f, Integer.valueOf(i), true);
    }

    public void h(com.xunmeng.pinduoduo.order.a.a aVar, ArrayList<a.C0763a> arrayList) {
        this.j = arrayList;
        android.support.v7.d.c.a(this).a(aVar);
        this.i = arrayList;
    }

    public y(ArrayList<a.C0763a> arrayList) {
        this.i = arrayList;
    }
}
