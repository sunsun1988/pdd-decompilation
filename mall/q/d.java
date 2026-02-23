package com.xunmeng.pinduoduo.mall.q;

import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends Trackable<Integer> {
    private int c;
    private int d;

    public d(Integer num, int i) {
        super(num);
        this.c = p.b(num);
        this.d = i;
    }

    public int a() {
        return this.c;
    }

    public int b() {
        return this.d;
    }
}
