package com.xunmeng.pinduoduo.lego.v8.b;

import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public static final Long f16767a = 0L;
    public static final Long b = -1L;
    private Set<Long> d;

    public Boolean c(Long l) {
        boolean z;
        if (f16767a.equals(l) || !this.d.contains(l)) {
            Long l2 = b;
            if (l2.equals(l) || !this.d.contains(l2)) {
                z = false;
                return Boolean.valueOf(z);
            }
        }
        z = true;
        return Boolean.valueOf(z);
    }

    public f(Set<Long> set) {
        this.d = set;
    }

    public f() {
    }
}
