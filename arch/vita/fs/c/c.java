package com.xunmeng.pinduoduo.arch.vita.fs.c;

import android.os.SystemClock;
import com.xunmeng.core.log.Logger;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c implements a {
    private final a g = new b();
    private final a h;

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.c.a
    public void a() {
        this.g.a();
        this.h.a();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072wr", "0");
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.c.a
    public void c() {
        this.g.c();
        this.h.c();
        Logger.logV(com.pushsdk.a.d, "\u0005\u00072wY", "0");
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.c.a
    public void d() {
        this.g.d();
        this.h.d();
        Logger.logV(com.pushsdk.a.d, "\u0005\u00072wZ", "0");
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.c.a
    public void f() {
        this.g.f();
        this.h.f();
        Logger.logV(com.pushsdk.a.d, "\u0005\u00072xA", "0");
    }

    public c(File file) {
        this.h = new d(file);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.c.a
    public boolean b(long j) {
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.g.b(j)) {
            if (this.h.b(j - (SystemClock.uptimeMillis() - uptimeMillis))) {
                return true;
            }
            this.g.c();
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.c.a
    public boolean e(long j) {
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.g.e(j)) {
            if (this.h.e(j - (SystemClock.uptimeMillis() - uptimeMillis))) {
                return true;
            }
            this.g.f();
        }
        return false;
    }
}
