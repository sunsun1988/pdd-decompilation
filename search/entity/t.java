package com.xunmeng.pinduoduo.search.entity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class t {
    private String b;

    public int hashCode() {
        return com.xunmeng.pinduoduo.basekit.util.q.c(this.b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return com.xunmeng.pinduoduo.basekit.util.q.a(this.b, ((t) obj).b);
        }
        return false;
    }

    public t(String str) {
        this.b = str;
    }

    public String a() {
        return this.b;
    }
}
