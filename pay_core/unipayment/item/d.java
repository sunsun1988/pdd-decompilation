package com.xunmeng.pinduoduo.pay_core.unipayment.item;

import com.android.efix.e;
import com.xunmeng.pinduoduo.entity.StyleTextEntity;
import com.xunmeng.pinduoduo.pay_core.common.PayMethod;
import com.xunmeng.pinduoduo.pay_core.common.PayParam;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f18916a;
    public int b;
    public int c;
    public String d;
    public String e;
    public String f;
    public String g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public String l;
    public String m;
    public int n;
    public int o;
    public String p;
    public List<StyleTextEntity> q;
    public int r;
    public int s;
    public List<com.xunmeng.pinduoduo.pay_core.entity.pay.a> t;

    public boolean equals(Object obj) {
        e c = com.android.efix.d.c(new Object[]{obj}, this, f18916a, false, 22550);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return z(dVar.b) && this.c == dVar.c;
    }

    public String toString() {
        e c = com.android.efix.d.c(new Object[0], this, f18916a, false, 22551);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.d + "(" + this.e + ")" + this.b;
    }

    public void v(PayParam payParam) {
        if (com.android.efix.d.c(new Object[]{payParam}, this, f18916a, false, 22548).f1422a) {
            return;
        }
        payParam.setPaymentType(this.b);
    }

    public boolean z(int i) {
        e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f18916a, false, 22549);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return PayMethod.isAlternativeType(this.b, i);
    }

    public int hashCode() {
        return (this.b * 31) + this.c;
    }

    public d(int i, String str) {
        this.b = i;
        this.d = str;
    }

    public void y(d dVar) {
    }

    public b u() {
        return null;
    }

    public boolean w() {
        return true;
    }

    public boolean x() {
        return false;
    }
}
