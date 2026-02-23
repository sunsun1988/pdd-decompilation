package com.xunmeng.pinduoduo.sensitive_api_impl.g;

import com.xunmeng.pinduoduo.sa.f.d;
import com.xunmeng.pinduoduo.sensitive_api.g;
import com.xunmeng.pinduoduo.sensitive_api.h;
import com.xunmeng.pinduoduo.sensitive_api.i;
import com.xunmeng.pinduoduo.sensitive_api_impl.c;
import com.xunmeng.pinduoduo.sensitive_api_impl.e;
import com.xunmeng.pinduoduo.sensitive_api_impl.f;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements com.xunmeng.pinduoduo.sensitive_api.e.a {
    private static Class<? extends com.xunmeng.pinduoduo.sa.f.a> i;

    private static void j() {
        i = com.xunmeng.android_ui.d.a.class;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.e.a
    public Class<? extends com.xunmeng.pinduoduo.sa.f.a> b() {
        if (i != null && c.S()) {
            return i;
        }
        if (c.G()) {
            return d.class;
        }
        return com.xunmeng.pinduoduo.sa.f.c.class;
    }

    public a() {
        k();
    }

    static {
        j();
    }

    private void k() {
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.e.a
    public Class<? extends h> a() {
        return e.class;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.e.a
    public Class<? extends com.xunmeng.pinduoduo.sa.e.d> c() {
        return com.xunmeng.pinduoduo.sa.e.e.class;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.e.a
    public Class<? extends com.xunmeng.pinduoduo.sensitive_api.c.a> d() {
        return com.xunmeng.pinduoduo.sensitive_api_impl.e.a.class;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.e.a
    public Class<? extends i> e() {
        return com.xunmeng.pinduoduo.sensitive_api_impl.j.a.class;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.e.a
    public Class<? extends com.xunmeng.pinduoduo.sensitive_api.m.a> f() {
        return com.xunmeng.pinduoduo.sa.a.i.class;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.e.a
    public Class<? extends com.xunmeng.pinduoduo.sensitive_api.j.a> g() {
        return com.xunmeng.pinduoduo.sensitive_api_impl.a.c.class;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.e.a
    public Class<? extends g> h() {
        return f.class;
    }
}
