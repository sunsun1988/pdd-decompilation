package com.xunmeng.pinduoduo.arch.vita.fs.d;

import com.xunmeng.pinduoduo.arch.vita.af;
import java.io.File;
import java.io.InputStream;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e implements a {
    private final a m;

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public String a() {
        return this.m.a();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public String b() {
        return this.m.b();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public String c() {
        return this.m.c();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public List<String> d() {
        return this.m.d();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public InputStream e(String str) {
        InputStream e = this.m.e(str);
        if (e != null) {
            af.a().b(c(), str);
            com.xunmeng.pinduoduo.arch.vita.inner.k.a().d(c(), str);
        }
        return e;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public File f(String str) {
        File f = this.m.f(str);
        if (f != null) {
            af.a().b(c(), str);
            com.xunmeng.pinduoduo.arch.vita.inner.k.a().d(c(), str);
        }
        return f;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public File g(String str) {
        File g = this.m.g(str);
        if (g != null) {
            af.a().b(c(), str);
            com.xunmeng.pinduoduo.arch.vita.inner.k.a().d(c(), str);
        }
        return g;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public boolean h() {
        return this.m.h();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public File i() {
        return this.m.i();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public boolean j() {
        return this.m.j();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public void k() {
        this.m.k();
    }

    public e(a aVar) {
        this.m = aVar;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public boolean x_() {
        return b.a(this);
    }
}
