package com.xunmeng.pinduoduo.arch.config.internal.d;

import com.xunmeng.pinduoduo.arch.config.j;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.arch.foundation.a.e;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    private final e<j> g = m.d().s("exp_common_data", true);

    public void a(String str, String str2) {
        this.g.get().e(str, str2);
    }

    public String b(String str, String str2) {
        return this.g.get().f(str, str2);
    }

    public void c(String str, long j) {
        this.g.get().i(str, j);
    }

    public long d(String str, long j) {
        return this.g.get().j(str, j);
    }

    public void e(String str, boolean z) {
        this.g.get().g(str, z);
    }

    public boolean f(String str, boolean z) {
        return this.g.get().h(str, z);
    }
}
