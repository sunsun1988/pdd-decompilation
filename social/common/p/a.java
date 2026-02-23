package com.xunmeng.pinduoduo.social.common.p;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private v C;
    private com.xunmeng.pinduoduo.arch.foundation.a.a<Object> D;

    public static a a(u uVar) {
        return new a(uVar);
    }

    public static a b() {
        return new a(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object l(u uVar, Object obj) {
        return new v(uVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object m(u uVar, Object obj) {
        return new v(uVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object o(u uVar, Object obj) {
        return new v(uVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object q(u uVar, Object obj) {
        return new v(uVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ v s(final com.xunmeng.pinduoduo.arch.foundation.a.c cVar, final Object obj) {
        return new v(new u(cVar, obj) { // from class: com.xunmeng.pinduoduo.social.common.p.e

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.arch.foundation.a.c f22062a;
            private final Object b;

            @Override // com.xunmeng.pinduoduo.social.common.p.u
            public void call(com.xunmeng.pinduoduo.arch.foundation.a.c cVar2, com.xunmeng.pinduoduo.arch.foundation.a.c cVar3) {
                ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "Chain#nextMain", new Runnable(cVar2, this.f22062a, this.b) { // from class: com.xunmeng.pinduoduo.social.common.p.f

                    /* renamed from: a  reason: collision with root package name */
                    private final com.xunmeng.pinduoduo.arch.foundation.a.c f22063a;
                    private final com.xunmeng.pinduoduo.arch.foundation.a.c b;
                    private final Object c;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f22063a.apply(this.b.apply(this.c));
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f22063a = cVar2;
                        this.b = r2;
                        this.c = r3;
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22062a = cVar;
                this.b = obj;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ v v(final com.xunmeng.pinduoduo.arch.foundation.a.c cVar, final Object obj) {
        return new v(true, new u(cVar, obj) { // from class: com.xunmeng.pinduoduo.social.common.p.g

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.arch.foundation.a.c f22064a;
            private final Object b;

            @Override // com.xunmeng.pinduoduo.social.common.p.u
            public void call(com.xunmeng.pinduoduo.arch.foundation.a.c cVar2, com.xunmeng.pinduoduo.arch.foundation.a.c cVar3) {
                ThreadPool.getInstance().computeTask(ThreadBiz.PXQ, "Chain#nextIO", new Runnable(cVar2, this.f22064a, this.b) { // from class: com.xunmeng.pinduoduo.social.common.p.h

                    /* renamed from: a  reason: collision with root package name */
                    private final com.xunmeng.pinduoduo.arch.foundation.a.c f22065a;
                    private final com.xunmeng.pinduoduo.arch.foundation.a.c b;
                    private final Object c;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f22065a.apply(this.b.apply(this.c));
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f22065a = cVar2;
                        this.b = r2;
                        this.c = r3;
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22064a = cVar;
                this.b = obj;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ v y(final com.xunmeng.pinduoduo.arch.foundation.a.c cVar, final Object obj) {
        return new v(true, new u(cVar, obj) { // from class: com.xunmeng.pinduoduo.social.common.p.i

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.arch.foundation.a.c f22066a;
            private final Object b;

            @Override // com.xunmeng.pinduoduo.social.common.p.u
            public void call(com.xunmeng.pinduoduo.arch.foundation.a.c cVar2, com.xunmeng.pinduoduo.arch.foundation.a.c cVar3) {
                ThreadPool.getInstance().ioTask(ThreadBiz.PXQ, "Chain#nextIO", new Runnable(cVar2, this.f22066a, this.b) { // from class: com.xunmeng.pinduoduo.social.common.p.j

                    /* renamed from: a  reason: collision with root package name */
                    private final com.xunmeng.pinduoduo.arch.foundation.a.c f22067a;
                    private final com.xunmeng.pinduoduo.arch.foundation.a.c b;
                    private final Object c;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f22067a.apply(this.b.apply(this.c));
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f22067a = cVar2;
                        this.b = r2;
                        this.c = r3;
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22066a = cVar;
                this.b = obj;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void B(boolean z, com.xunmeng.pinduoduo.arch.foundation.a.c cVar, com.xunmeng.pinduoduo.arch.foundation.a.c cVar2) {
        if (z) {
            cVar.getClass();
            this.D = k.b(cVar);
            return;
        }
        cVar.apply(new Object());
    }

    public void c() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074Zv", "0");
        com.xunmeng.pinduoduo.arch.foundation.a.a<Object> aVar = this.D;
        if (aVar != null) {
            aVar.a(new Object());
        }
    }

    public a d(u uVar) {
        return F("SAME", uVar);
    }

    public a e(u uVar) {
        return F("COMPUTE", uVar);
    }

    public a f(com.xunmeng.pinduoduo.arch.foundation.a.c<?, ?> cVar) {
        return E("MAIN", cVar);
    }

    public a g(com.xunmeng.pinduoduo.arch.foundation.a.c<?, ?> cVar) {
        return E("IO", cVar);
    }

    public a h(com.xunmeng.pinduoduo.arch.foundation.a.c<?, ?> cVar) {
        return E("COMPUTE", cVar);
    }

    public a i(com.xunmeng.pinduoduo.arch.foundation.a.c<?, ?> cVar) {
        return E("SAME", cVar);
    }

    public a j(com.xunmeng.pinduoduo.arch.foundation.a.c<?, ?> cVar) {
        this.C = this.C.g(cVar);
        return this;
    }

    public a k(com.xunmeng.pinduoduo.arch.foundation.a.c<?, ?> cVar) {
        this.C = this.C.e(cVar, cVar);
        return this;
    }

    private a(u uVar) {
        this.C = new v(uVar);
    }

    private a(final boolean z) {
        this.C = new v(new u(this, z) { // from class: com.xunmeng.pinduoduo.social.common.p.b

            /* renamed from: a  reason: collision with root package name */
            private final a f22059a;
            private final boolean b;

            @Override // com.xunmeng.pinduoduo.social.common.p.u
            public void call(com.xunmeng.pinduoduo.arch.foundation.a.c cVar, com.xunmeng.pinduoduo.arch.foundation.a.c cVar2) {
                this.f22059a.B(this.b, cVar, cVar2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22059a = this;
                this.b = z;
            }
        });
    }

    private a E(String str, final com.xunmeng.pinduoduo.arch.foundation.a.c cVar) {
        char c;
        int i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        if (i != 2342) {
            if (i != 2358713) {
                if (i != 2537574) {
                    if (i == 1668486167 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "COMPUTE")) {
                        c = 1;
                    }
                    c = 65535;
                } else {
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "SAME")) {
                        c = 3;
                    }
                    c = 65535;
                }
            } else {
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "MAIN")) {
                    c = 2;
                }
                c = 65535;
            }
        } else {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "IO")) {
                c = 0;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    if (c == 3) {
                        this.C = this.C.f(cVar);
                    }
                } else {
                    this.C = this.C.f(new com.xunmeng.pinduoduo.arch.foundation.a.c(cVar) { // from class: com.xunmeng.pinduoduo.social.common.p.n

                        /* renamed from: a  reason: collision with root package name */
                        private final com.xunmeng.pinduoduo.arch.foundation.a.c f22070a;

                        @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                        public Object apply(Object obj) {
                            return a.s(this.f22070a, obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f22070a = cVar;
                        }
                    });
                }
            } else {
                this.C = this.C.f(new com.xunmeng.pinduoduo.arch.foundation.a.c(cVar) { // from class: com.xunmeng.pinduoduo.social.common.p.m

                    /* renamed from: a  reason: collision with root package name */
                    private final com.xunmeng.pinduoduo.arch.foundation.a.c f22069a;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                    public Object apply(Object obj) {
                        return a.v(this.f22069a, obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f22069a = cVar;
                    }
                });
            }
        } else {
            this.C = this.C.f(new com.xunmeng.pinduoduo.arch.foundation.a.c(cVar) { // from class: com.xunmeng.pinduoduo.social.common.p.l

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.arch.foundation.a.c f22068a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    return a.y(this.f22068a, obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22068a = cVar;
                }
            });
        }
        return this;
    }

    private a F(String str, final u uVar) {
        char c;
        int i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        if (i != 2342) {
            if (i != 2358713) {
                if (i != 2537574) {
                    if (i == 1668486167 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "COMPUTE")) {
                        c = 1;
                    }
                    c = 65535;
                } else {
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "SAME")) {
                        c = 3;
                    }
                    c = 65535;
                }
            } else {
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "MAIN")) {
                    c = 2;
                }
                c = 65535;
            }
        } else {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "IO")) {
                c = 0;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    if (c == 3) {
                        this.C = this.C.f(new com.xunmeng.pinduoduo.arch.foundation.a.c(uVar) { // from class: com.xunmeng.pinduoduo.social.common.p.d

                            /* renamed from: a  reason: collision with root package name */
                            private final u f22061a;

                            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                            public Object apply(Object obj) {
                                return a.l(this.f22061a, obj);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f22061a = uVar;
                            }
                        });
                    }
                } else {
                    f(s.f22075a);
                    this.C = this.C.f(new com.xunmeng.pinduoduo.arch.foundation.a.c(uVar) { // from class: com.xunmeng.pinduoduo.social.common.p.c

                        /* renamed from: a  reason: collision with root package name */
                        private final u f22060a;

                        @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                        public Object apply(Object obj) {
                            return a.m(this.f22060a, obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f22060a = uVar;
                        }
                    });
                }
            } else {
                h(q.f22073a);
                this.C = this.C.f(new com.xunmeng.pinduoduo.arch.foundation.a.c(uVar) { // from class: com.xunmeng.pinduoduo.social.common.p.r

                    /* renamed from: a  reason: collision with root package name */
                    private final u f22074a;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                    public Object apply(Object obj) {
                        return a.o(this.f22074a, obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f22074a = uVar;
                    }
                });
            }
        } else {
            g(o.f22071a);
            this.C = this.C.f(new com.xunmeng.pinduoduo.arch.foundation.a.c(uVar) { // from class: com.xunmeng.pinduoduo.social.common.p.p

                /* renamed from: a  reason: collision with root package name */
                private final u f22072a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    return a.q(this.f22072a, obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22072a = uVar;
                }
            });
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object n(Object obj) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object p(Object obj) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object r(Object obj) {
        return obj;
    }
}
