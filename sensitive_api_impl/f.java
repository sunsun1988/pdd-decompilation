package com.xunmeng.pinduoduo.sensitive_api_impl;

import com.xunmeng.pinduoduo.sensitive_api.g;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class f implements g {
    @Override // com.xunmeng.pinduoduo.sensitive_api.g
    public void e(String str, String str2) {
        if (!c.R()) {
            return;
        }
        com.xunmeng.pinduoduo.apm.crash.core.a.l().B(new RuntimeException(String.format("method %s intercept, msg : %s ", str, str2)));
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.g
    public void a(String str, String str2, String str3) {
        b.b(str, str2, str3);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.g
    public void b(String str, String str2, String str3) {
        b.a(str, str2, str3);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.g
    public void d(String str, String str2, String str3) {
        com.xunmeng.pinduoduo.sa.aop.d.a(str, str2, str3);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.g
    public void c(int i, String str, String str2, String str3) {
        b.e(i, str, str2, str3);
    }
}
