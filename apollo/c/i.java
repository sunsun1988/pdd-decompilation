package com.xunmeng.pinduoduo.apollo.c;

import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class i implements com.xunmeng.pinduoduo.arch.config.e {
    public com.xunmeng.core.config.d b;

    @Override // com.xunmeng.pinduoduo.arch.config.e
    public void a(String str, String str2, String str3) {
        this.b.onConfigChanged(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        return this.b.equals(((i) obj).b);
    }

    public int hashCode() {
        return l.q(this.b);
    }

    public i(com.xunmeng.core.config.d dVar) {
        this.b = dVar;
    }
}
