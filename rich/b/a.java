package com.xunmeng.pinduoduo.rich.b;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.q;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public int f19931a;
    public int b;
    public int c;
    public Object d;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f19931a == aVar.f19931a && this.b == aVar.b && this.c == aVar.c && q.a(this.d, aVar.d);
    }

    public int hashCode() {
        int i;
        int i2 = ((((this.f19931a * 31) + this.b) * 31) + this.c) * 31;
        Object obj = this.d;
        if (obj != null) {
            i = l.q(obj);
        } else {
            i = 0;
        }
        return i2 + i;
    }

    public a(int i, int i2, int i3, Object obj) {
        this.f19931a = i;
        this.b = i2;
        this.c = i3;
        this.d = obj;
    }

    public a() {
    }
}
