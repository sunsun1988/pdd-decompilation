package com.xunmeng.pinduoduo.image_search.entity;

import com.xunmeng.pinduoduo.basekit.util.q;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {
    private final long b;
    private final String c;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return this.b == eVar.b && q.a(this.c, eVar.c);
    }

    public int hashCode() {
        return q.c(Long.valueOf(this.b), this.c);
    }

    public String a() {
        return this.c;
    }
}
