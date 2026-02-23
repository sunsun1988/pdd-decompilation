package com.xunmeng.pinduoduo.lego.v8.b;

import com.xunmeng.pinduoduo.aop_defensor.p;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private int f = 100;
    private String g;
    private Integer h;
    private Integer i;

    public Boolean e(Long l) {
        return Boolean.valueOf(a.b(l, p.b(Integer.valueOf(a.a(this.f, l, this.g, p.g(Boolean.TRUE)))), p.b(this.h), p.b(this.i)));
    }

    public String toString() {
        return "CPRatioRule{key='" + this.g + "', start=" + this.h + ", end=" + this.i + '}';
    }

    public void d(Integer num) {
        this.f = p.b(num);
    }

    public void a(String str) {
        this.g = str;
    }

    public void b(Integer num) {
        this.h = num;
    }

    public void c(Integer num) {
        this.i = num;
    }
}
