package com.xunmeng.pinduoduo.apollo.g;

import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g implements com.xunmeng.pinduoduo.arch.config.e {
    public f b;

    @Override // com.xunmeng.pinduoduo.arch.config.e
    public void a(String str, String str2, String str3) {
        this.b.onConfigChanged(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        return this.b.equals(((g) obj).b);
    }

    public int hashCode() {
        return l.q(this.b);
    }

    public g(f fVar) {
        this.b = fVar;
    }
}
