package com.xunmeng.pinduoduo.arch.vita.fs.c;

import android.os.SystemClock;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e {
    private static final Map<String, e> q = new ConcurrentHashMap();
    private final c n;
    private final PddHandler o = HandlerBuilder.getWorkHandler(ThreadBiz.BS);
    private final File p;

    public void b(final String str) {
        final Throwable th = new Throwable();
        this.o.postAtTime("VLock#lockRead", new Runnable(this, str, th) { // from class: com.xunmeng.pinduoduo.arch.vita.fs.c.f

            /* renamed from: a  reason: collision with root package name */
            private final e f8487a;
            private final String b;
            private final Throwable c;

            @Override // java.lang.Runnable
            public void run() {
                this.f8487a.m(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8487a = this;
                this.b = str;
                this.c = th;
            }
        }, th, VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT + SystemClock.uptimeMillis());
        long uptimeMillis = SystemClock.uptimeMillis();
        try {
            this.n.a();
        } catch (Throwable th2) {
            com.xunmeng.pinduoduo.arch.vita.b.a.e().a(th2);
        }
        long uptimeMillis2 = SystemClock.uptimeMillis();
        this.o.removeCallbacksAndMessages(th);
        l.a(this.p, "lockRead", str, uptimeMillis2 - uptimeMillis);
    }

    public boolean c(final String str, long j) {
        boolean z;
        final Throwable th = new Throwable();
        this.o.postAtTime("VLock#tryLockReadTimeout", new Runnable(this, str, th) { // from class: com.xunmeng.pinduoduo.arch.vita.fs.c.g

            /* renamed from: a  reason: collision with root package name */
            private final e f8488a;
            private final String b;
            private final Throwable c;

            @Override // java.lang.Runnable
            public void run() {
                this.f8488a.l(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8488a = this;
                this.b = str;
                this.c = th;
            }
        }, th, VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT + SystemClock.uptimeMillis());
        long uptimeMillis = SystemClock.uptimeMillis();
        try {
            z = this.n.b(j);
        } catch (Throwable th2) {
            com.xunmeng.pinduoduo.arch.vita.b.a.e().a(th2);
            z = false;
        }
        long uptimeMillis2 = SystemClock.uptimeMillis();
        this.o.removeCallbacksAndMessages(th);
        l.a(this.p, "tryLockReadTimeout", str, uptimeMillis2 - uptimeMillis);
        return z;
    }

    public void d(final String str) {
        final Throwable th = new Throwable();
        this.o.postAtTime("VLock#unlockRead", new Runnable(this, str, th) { // from class: com.xunmeng.pinduoduo.arch.vita.fs.c.h

            /* renamed from: a  reason: collision with root package name */
            private final e f8489a;
            private final String b;
            private final Throwable c;

            @Override // java.lang.Runnable
            public void run() {
                this.f8489a.k(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8489a = this;
                this.b = str;
                this.c = th;
            }
        }, th, VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT + SystemClock.uptimeMillis());
        long uptimeMillis = SystemClock.uptimeMillis();
        try {
            this.n.c();
        } catch (Throwable th2) {
            com.xunmeng.pinduoduo.arch.vita.b.a.e().a(th2);
        }
        long uptimeMillis2 = SystemClock.uptimeMillis();
        this.o.removeCallbacksAndMessages(th);
        l.a(this.p, "unLockRead", str, uptimeMillis2 - uptimeMillis);
    }

    public boolean e(final String str, long j) {
        boolean z;
        final Throwable th = new Throwable();
        this.o.postAtTime("VLock#tryLockWriteTimeout", new Runnable(this, str, th) { // from class: com.xunmeng.pinduoduo.arch.vita.fs.c.i

            /* renamed from: a  reason: collision with root package name */
            private final e f8490a;
            private final String b;
            private final Throwable c;

            @Override // java.lang.Runnable
            public void run() {
                this.f8490a.j(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8490a = this;
                this.b = str;
                this.c = th;
            }
        }, th, VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT + SystemClock.uptimeMillis());
        long uptimeMillis = SystemClock.uptimeMillis();
        try {
            z = this.n.e(j);
        } catch (Throwable th2) {
            com.xunmeng.pinduoduo.arch.vita.b.a.e().a(th2);
            z = false;
        }
        long uptimeMillis2 = SystemClock.uptimeMillis();
        this.o.removeCallbacksAndMessages(th);
        l.a(this.p, "tryLockWriteTimeout", str, uptimeMillis2 - uptimeMillis);
        return z;
    }

    public void f(final String str) {
        final Throwable th = new Throwable();
        this.o.postAtTime("VLock#lockWrite", new Runnable(this, str, th) { // from class: com.xunmeng.pinduoduo.arch.vita.fs.c.j

            /* renamed from: a  reason: collision with root package name */
            private final e f8491a;
            private final String b;
            private final Throwable c;

            @Override // java.lang.Runnable
            public void run() {
                this.f8491a.i(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8491a = this;
                this.b = str;
                this.c = th;
            }
        }, th, VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT + SystemClock.uptimeMillis());
        long uptimeMillis = SystemClock.uptimeMillis();
        try {
            this.n.d();
        } catch (Throwable th2) {
            com.xunmeng.pinduoduo.arch.vita.b.a.e().a(th2);
        }
        long uptimeMillis2 = SystemClock.uptimeMillis();
        this.o.removeCallbacksAndMessages(th);
        l.a(this.p, "lockWrite", str, uptimeMillis2 - uptimeMillis);
    }

    public void g(final String str) {
        final Throwable th = new Throwable();
        this.o.postAtTime("VLock#unlockWrite", new Runnable(this, str, th) { // from class: com.xunmeng.pinduoduo.arch.vita.fs.c.k

            /* renamed from: a  reason: collision with root package name */
            private final e f8492a;
            private final String b;
            private final Throwable c;

            @Override // java.lang.Runnable
            public void run() {
                this.f8492a.h(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8492a = this;
                this.b = str;
                this.c = th;
            }
        }, th, VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT + SystemClock.uptimeMillis());
        long uptimeMillis = SystemClock.uptimeMillis();
        try {
            this.n.f();
        } catch (Throwable th2) {
            com.xunmeng.pinduoduo.arch.vita.b.a.e().a(th2);
        }
        long uptimeMillis2 = SystemClock.uptimeMillis();
        this.o.removeCallbacksAndMessages(th);
        l.a(this.p, "unLockWrite", str, uptimeMillis2 - uptimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(String str, Throwable th) {
        l.b(this.p, "unLockWrite", str, th);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(String str, Throwable th) {
        l.b(this.p, "lockWrite", str, th);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(String str, Throwable th) {
        l.b(this.p, "tryLockWriteTimeout", str, th);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(String str, Throwable th) {
        l.b(this.p, "lockRead", str, th);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(String str, Throwable th) {
        l.b(this.p, "tryLockReadTimeout", str, th);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(String str, Throwable th) {
        l.b(this.p, "lockRead", str, th);
    }

    private e(File file) {
        this.p = file;
        this.n = new c(file);
    }

    public static e a(File file) {
        String absolutePath = file.getAbsolutePath();
        Map<String, e> map = q;
        e eVar = (e) com.xunmeng.pinduoduo.aop_defensor.l.h(map, absolutePath);
        if (eVar != null) {
            return eVar;
        }
        synchronized (absolutePath.intern()) {
            e eVar2 = (e) com.xunmeng.pinduoduo.aop_defensor.l.h(map, absolutePath);
            if (eVar2 != null) {
                return eVar2;
            }
            e eVar3 = new e(file);
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, absolutePath, eVar3);
            return eVar3;
        }
    }
}
