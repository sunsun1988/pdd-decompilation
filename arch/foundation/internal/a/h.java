package com.xunmeng.pinduoduo.arch.foundation.internal.a;

import com.xunmeng.pinduoduo.arch.foundation.Environment;

/* loaded from: classes.dex */
public final /* synthetic */ class h implements com.xunmeng.pinduoduo.arch.foundation.a.e {
    private final Environment b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.xunmeng.pinduoduo.arch.foundation.a.e a(Environment environment) {
        return new h(environment);
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
    public Object get() {
        return this.b.b();
    }

    private h(Environment environment) {
        this.b = environment;
    }
}
