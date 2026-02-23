package com.xunmeng.pinduoduo.search.entity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private int f20126a;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f20126a == ((h) obj).f20126a;
    }

    public int hashCode() {
        return com.xunmeng.pinduoduo.basekit.util.q.c(Integer.valueOf(this.f20126a));
    }

    public h(int i) {
        this.f20126a = i;
    }
}
