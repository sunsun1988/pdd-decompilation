package com.xunmeng.pinduoduo.arch.vita.a;

import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    protected String f8422a;
    protected String b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (!l.R(this.f8422a, aVar.f8422a)) {
            return false;
        }
        return l.R(this.b, aVar.b);
    }

    public int hashCode() {
        return (l.i(this.f8422a) * 31) + l.i(this.b);
    }

    public a(String str, String str2) {
        this.f8422a = str;
        this.b = str2;
    }

    public String c() {
        return this.f8422a;
    }

    public String d() {
        return this.b;
    }
}
