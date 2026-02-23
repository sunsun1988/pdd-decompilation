package com.xunmeng.pinduoduo.arch.vita.h.a;

import com.android.efix.d;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.vita.database.access.VitaAccessInfo;
import com.xunmeng.pinduoduo.arch.vita.database.e;
import com.xunmeng.pinduoduo.arch.vita.h.a.b;
import com.xunmeng.pinduoduo.arch.vita.utils.w;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ac;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8503a;
    public final e b;
    private final List<com.xunmeng.pinduoduo.arch.vita.f.b> g = new ArrayList();

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private class a implements com.xunmeng.pinduoduo.arch.vita.f.b {
        public static com.android.efix.a b;

        @Override // com.xunmeng.pinduoduo.arch.vita.f.b
        public void a(final List<com.xunmeng.pinduoduo.arch.vita.a.a> list) {
            if (d.c(new Object[]{list}, this, b, false, 4385).f1422a) {
                return;
            }
            ThreadPool.getInstance().ioTask(ThreadBiz.BS, "VitaAccessUpdater#onCompAccess", new Runnable(this, list) { // from class: com.xunmeng.pinduoduo.arch.vita.h.a.c

                /* renamed from: a  reason: collision with root package name */
                private final b.a f8504a;
                private final List b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f8504a.d(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8504a = this;
                    this.b = list;
                }
            });
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(List list) {
            b.this.b.safelyAccessDao().updateAll(new android.support.v4.util.b(list));
        }
    }

    public synchronized void c(com.xunmeng.pinduoduo.arch.vita.f.b bVar) {
        if (d.c(new Object[]{bVar}, this, f8503a, false, 4390).f1422a) {
            return;
        }
        this.g.add(bVar);
    }

    public List<VitaAccessInfo> d() {
        com.android.efix.e c = d.c(new Object[0], this, f8503a, false, 4395);
        if (c.f1422a) {
            return (List) c.b;
        }
        return this.b.safelyAccessDao().loadAll();
    }

    public VitaAccessInfo e(String str, String str2) {
        com.android.efix.e c = d.c(new Object[]{str, str2}, this, f8503a, false, 4400);
        if (c.f1422a) {
            return (VitaAccessInfo) c.b;
        }
        return this.b.safelyAccessDao().getByCompIdVersion(str, str2);
    }

    public void f(List<com.xunmeng.pinduoduo.arch.vita.a.a> list) {
        if (d.c(new Object[]{list}, this, f8503a, false, 4403).f1422a || ac.a(list)) {
            return;
        }
        Iterator V = l.V(new ArrayList(this.g));
        while (V.hasNext()) {
            ((com.xunmeng.pinduoduo.arch.vita.f.b) V.next()).a(list);
        }
    }

    public b(e eVar) {
        this.b = eVar;
        if (w.b()) {
            c(new a());
        }
    }
}
