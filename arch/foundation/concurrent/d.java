package com.xunmeng.pinduoduo.arch.foundation.concurrent;

import android.os.Handler;
import android.os.Looper;
import com.xunmeng.pinduoduo.arch.foundation.concurrent.Valuable;
import java.util.concurrent.Executor;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {
    private static final Valuable.a g = new b(f.f8285a);
    private static final Valuable.a h = new b(g.f8286a);
    private static final Valuable.a i = new b(h.f8287a);

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        static final Handler f8283a = new Handler(Looper.getMainLooper());
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    static class b implements Valuable.a {
        com.xunmeng.pinduoduo.arch.foundation.a.e<Executor> c;

        @Override // com.xunmeng.pinduoduo.arch.foundation.concurrent.Valuable.a
        public void a(Runnable runnable) {
            this.c.get().execute(runnable);
        }

        @Override // com.xunmeng.pinduoduo.arch.foundation.concurrent.Valuable.a
        public Executor b() {
            return this.c.get();
        }

        public b(com.xunmeng.pinduoduo.arch.foundation.a.e<Executor> eVar) {
            this.c = com.xunmeng.pinduoduo.arch.foundation.b.a.b(eVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k(Runnable runnable) {
        throw new UnsupportedOperationException("Can't use Schedulers.upStream() directly.");
    }

    public static Valuable.a a() {
        return g;
    }

    public static Valuable.a b() {
        return h;
    }

    public static Valuable.a c() {
        return i;
    }

    public static Handler d() {
        return a.f8283a;
    }
}
