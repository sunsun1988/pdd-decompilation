package com.xunmeng.pinduoduo.bolts;

import java.io.Closeable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d implements Closeable {
    private final Object b;
    private e c;
    private Runnable d;
    private boolean e;

    private void f() {
        if (!this.e) {
            return;
        }
        throw new IllegalStateException("Object already closed");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        synchronized (this.b) {
            f();
            this.d.run();
            close();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.b) {
            if (this.e) {
                return;
            }
            this.e = true;
            this.c.d(this);
            this.c = null;
            this.d = null;
        }
    }
}
