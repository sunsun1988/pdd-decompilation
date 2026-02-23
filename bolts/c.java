package com.xunmeng.pinduoduo.bolts;

import java.util.Locale;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    private final e b;

    public boolean a() {
        return this.b.a();
    }

    public String toString() {
        return com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "%s@%s[cancellationRequested=%s]", getClass().getName(), Integer.toHexString(com.xunmeng.pinduoduo.aop_defensor.l.q(this)), Boolean.toString(this.b.a()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(e eVar) {
        this.b = eVar;
    }
}
