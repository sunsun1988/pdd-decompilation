package com.xunmeng.pinduoduo.timeline.service;

import android.arch.lifecycle.LiveData;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.service.ch;
import com.xunmeng.pinduoduo.timeline.work.room.WorkDatabase;
import com.xunmeng.pinduoduo.timeline.work.room.WorkSpec;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ci extends cf implements ch {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final ci f24811a = new ci();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void l(WorkSpec[] workSpecArr, ch.a aVar) {
        if (workSpecArr != null && aVar != null) {
            aVar.a(workSpecArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void n(WorkSpec[] workSpecArr, ch.a aVar) {
        if (workSpecArr != null && aVar != null) {
            aVar.a(workSpecArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void w(WorkSpec workSpec, ch.a aVar) {
        if (workSpec != null && aVar != null) {
            aVar.a(workSpec);
        }
    }

    public LiveData<WorkSpec> i(String str) {
        if (this.f24809a != null) {
            return this.f24809a.c(str);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(final ch.a aVar) {
        try {
            final WorkSpec[] workSpecArr = (WorkSpec[]) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f24809a).h(cx.f24823a).j(null);
            ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "WorkDaoDelegate#getAllUnfinishedWorkSpecs", new Runnable(workSpecArr, aVar) { // from class: com.xunmeng.pinduoduo.timeline.service.cy

                /* renamed from: a  reason: collision with root package name */
                private final WorkSpec[] f24824a;
                private final ch.a b;

                @Override // java.lang.Runnable
                public void run() {
                    ci.l(this.f24824a, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24824a = workSpecArr;
                    this.b = aVar;
                }
            });
        } catch (SQLiteDatabaseCorruptException e) {
            ThrowableExtension.printStackTrace(e);
            WorkDatabase.d(e, "Timeline.WorkDaoImpl", e.getMessage());
        } catch (Exception e2) {
            ThrowableExtension.printStackTrace(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(final int i, final ch.a aVar) {
        try {
            final WorkSpec[] workSpecArr = (WorkSpec[]) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f24809a).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(i) { // from class: com.xunmeng.pinduoduo.timeline.service.cl

                /* renamed from: a  reason: collision with root package name */
                private final int f24814a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    WorkSpec[] e;
                    e = ((com.xunmeng.pinduoduo.timeline.work.room.a) obj).e(this.f24814a);
                    return e;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24814a = i;
                }
            }).j(null);
            ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "WorkDaoDelegate#getAllFailedWorkSpec", new Runnable(workSpecArr, aVar) { // from class: com.xunmeng.pinduoduo.timeline.service.cm

                /* renamed from: a  reason: collision with root package name */
                private final WorkSpec[] f24815a;
                private final ch.a b;

                @Override // java.lang.Runnable
                public void run() {
                    ci.n(this.f24815a, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24815a = workSpecArr;
                    this.b = aVar;
                }
            });
        } catch (SQLiteDatabaseCorruptException e) {
            ThrowableExtension.printStackTrace(e);
            WorkDatabase.d(e, "Timeline.WorkDaoImpl", e.getMessage());
        } catch (Exception e2) {
            ThrowableExtension.printStackTrace(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(final String str, final String str2) {
        try {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f24809a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(str, str2) { // from class: com.xunmeng.pinduoduo.timeline.service.cn
                private final String b;
                private final String c;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    ((com.xunmeng.pinduoduo.timeline.work.room.a) obj).i(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = str;
                    this.c = str2;
                }
            });
        } catch (SQLiteDatabaseCorruptException e) {
            ThrowableExtension.printStackTrace(e);
            WorkDatabase.d(e, "Timeline.WorkDaoImpl", e.getMessage());
        } catch (Exception e2) {
            ThrowableExtension.printStackTrace(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(final int i, final String str) {
        try {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f24809a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(i, str) { // from class: com.xunmeng.pinduoduo.timeline.service.co
                private final int b;
                private final String c;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    ((com.xunmeng.pinduoduo.timeline.work.room.a) obj).g(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = i;
                    this.c = str;
                }
            });
        } catch (SQLiteDatabaseCorruptException e) {
            ThrowableExtension.printStackTrace(e);
            WorkDatabase.d(e, "Timeline.WorkDaoImpl", e.getMessage());
        } catch (Exception e2) {
            ThrowableExtension.printStackTrace(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void t(final int i, final String str, final String str2) {
        try {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f24809a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(i, str, str2) { // from class: com.xunmeng.pinduoduo.timeline.service.cp
                private final int b;
                private final String c;
                private final String d;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    ((com.xunmeng.pinduoduo.timeline.work.room.a) obj).h(this.b, this.c, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = i;
                    this.c = str;
                    this.d = str2;
                }
            });
        } catch (SQLiteDatabaseCorruptException e) {
            ThrowableExtension.printStackTrace(e);
            WorkDatabase.d(e, "Timeline.WorkDaoImpl", e.getMessage());
        } catch (Exception e2) {
            ThrowableExtension.printStackTrace(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void v(String str, final ch.a aVar) {
        try {
            if (this.f24809a != null) {
                final WorkSpec d = this.f24809a.d(str);
                ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "WorkDaoDelegate#getWorkSpec", new Runnable(d, aVar) { // from class: com.xunmeng.pinduoduo.timeline.service.cq

                    /* renamed from: a  reason: collision with root package name */
                    private final WorkSpec f24816a;
                    private final ch.a b;

                    @Override // java.lang.Runnable
                    public void run() {
                        ci.w(this.f24816a, this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24816a = d;
                        this.b = aVar;
                    }
                });
            }
        } catch (SQLiteDatabaseCorruptException e) {
            ThrowableExtension.printStackTrace(e);
            WorkDatabase.d(e, "Timeline.WorkDaoImpl", e.getMessage());
        } catch (Exception e2) {
            ThrowableExtension.printStackTrace(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void x(String str) {
        try {
            if (this.f24809a != null) {
                this.f24809a.b(str);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075oI\u0005\u0007%s", "0", str);
            }
        } catch (SQLiteDatabaseCorruptException e) {
            ThrowableExtension.printStackTrace(e);
            WorkDatabase.d(e, "Timeline.WorkDaoImpl", e.getMessage());
        } catch (Exception e2) {
            ThrowableExtension.printStackTrace(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void y(WorkSpec workSpec) {
        try {
            if (this.f24809a != null) {
                this.f24809a.a(workSpec);
            }
        } catch (SQLiteDatabaseCorruptException e) {
            ThrowableExtension.printStackTrace(e);
            WorkDatabase.d(e, "Timeline.WorkDaoImpl", e.getMessage());
        } catch (Exception e2) {
            ThrowableExtension.printStackTrace(e2);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.ch
    public void a(final String str) {
        ThreadPool.getInstance().computeTask(ThreadBiz.PXQ, "WorkDaoDelegate#delete", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.timeline.service.ck

            /* renamed from: a  reason: collision with root package name */
            private final ci f24813a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f24813a.x(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24813a = this;
                this.b = str;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.ch
    public void b(final int i, final ch.a<WorkSpec[]> aVar) {
        ThreadPool.getInstance().computeTask(ThreadBiz.PXQ, "WorkDaoDelegate#getAllFailedWorkSpec", new Runnable(this, i, aVar) { // from class: com.xunmeng.pinduoduo.timeline.service.cv

            /* renamed from: a  reason: collision with root package name */
            private final ci f24821a;
            private final int b;
            private final ch.a c;

            @Override // java.lang.Runnable
            public void run() {
                this.f24821a.m(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24821a = this;
                this.b = i;
                this.c = aVar;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.ch
    public void c(final String str, final ch.a<WorkSpec> aVar) {
        ThreadPool.getInstance().computeTask(ThreadBiz.PXQ, "WorkDaoDelegate#getWorkSpec", new Runnable(this, str, aVar) { // from class: com.xunmeng.pinduoduo.timeline.service.cr

            /* renamed from: a  reason: collision with root package name */
            private final ci f24817a;
            private final String b;
            private final ch.a c;

            @Override // java.lang.Runnable
            public void run() {
                this.f24817a.v(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24817a = this;
                this.b = str;
                this.c = aVar;
            }
        });
    }

    public void e(final WorkSpec workSpec) {
        ThreadPool.getInstance().computeTask(ThreadBiz.PXQ, "WorkDaoDelegate#insertWorkSpec", new Runnable(this, workSpec) { // from class: com.xunmeng.pinduoduo.timeline.service.cj

            /* renamed from: a  reason: collision with root package name */
            private final ci f24812a;
            private final WorkSpec b;

            @Override // java.lang.Runnable
            public void run() {
                this.f24812a.y(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24812a = this;
                this.b = workSpec;
            }
        });
    }

    public void f(final int i, final String str, final String str2) {
        ThreadPool.getInstance().computeTask(ThreadBiz.PXQ, "WorkDaoDelegate#setSateAndOutput", new Runnable(this, i, str, str2) { // from class: com.xunmeng.pinduoduo.timeline.service.cs

            /* renamed from: a  reason: collision with root package name */
            private final ci f24818a;
            private final int b;
            private final String c;
            private final String d;

            @Override // java.lang.Runnable
            public void run() {
                this.f24818a.t(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24818a = this;
                this.b = i;
                this.c = str;
                this.d = str2;
            }
        });
    }

    public void g(final int i, final String str) {
        ThreadPool.getInstance().computeTask(ThreadBiz.PXQ, "WorkDaoDelegate#setSate", new Runnable(this, i, str) { // from class: com.xunmeng.pinduoduo.timeline.service.ct

            /* renamed from: a  reason: collision with root package name */
            private final ci f24819a;
            private final int b;
            private final String c;

            @Override // java.lang.Runnable
            public void run() {
                this.f24819a.r(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24819a = this;
                this.b = i;
                this.c = str;
            }
        });
    }

    public void h(final String str, final String str2) {
        ThreadPool.getInstance().computeTask(ThreadBiz.PXQ, "WorkDaoDelegate#saveComment", new Runnable(this, str, str2) { // from class: com.xunmeng.pinduoduo.timeline.service.cu

            /* renamed from: a  reason: collision with root package name */
            private final ci f24820a;
            private final String b;
            private final String c;

            @Override // java.lang.Runnable
            public void run() {
                this.f24820a.p(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24820a = this;
                this.b = str;
                this.c = str2;
            }
        });
    }

    public void j(final ch.a<WorkSpec[]> aVar) {
        ThreadPool.getInstance().computeTask(ThreadBiz.PXQ, "WorkDaoDelegate#getAllUnfinishedWorkSpecs", new Runnable(this, aVar) { // from class: com.xunmeng.pinduoduo.timeline.service.cw

            /* renamed from: a  reason: collision with root package name */
            private final ci f24822a;
            private final ch.a b;

            @Override // java.lang.Runnable
            public void run() {
                this.f24822a.k(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24822a = this;
                this.b = aVar;
            }
        });
    }

    public static ci d() {
        return a.f24811a;
    }
}
