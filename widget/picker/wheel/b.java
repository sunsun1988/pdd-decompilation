package com.xunmeng.pinduoduo.widget.picker.wheel;

import com.xunmeng.pinduoduo.basekit.util.q;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b implements a {
    private final String b;

    public int hashCode() {
        return q.c(this.b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        return q.a(this.b, ((b) obj).b);
    }

    public b(String str) {
        this.b = str;
    }

    @Override // com.xunmeng.pinduoduo.widget.picker.wheel.a
    public String a() {
        return this.b;
    }
}
