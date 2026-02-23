package com.xunmeng.pinduoduo.arch.vita.n;

import android.os.SystemClock;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.vita.ac;
import com.xunmeng.pinduoduo.arch.vita.am;
import com.xunmeng.pinduoduo.arch.vita.an;
import com.xunmeng.pinduoduo.arch.vita.client.VitaClient;
import com.xunmeng.pinduoduo.arch.vita.inner.ah;
import com.xunmeng.pinduoduo.arch.vita.inner.x;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class l implements q {
    private volatile an A;
    private volatile ac B;
    private volatile am C;
    private volatile com.xunmeng.pinduoduo.arch.vita.inner.q D;
    private volatile com.xunmeng.pinduoduo.arch.vita.fs.b.a E;
    private volatile com.xunmeng.pinduoduo.arch.vita.database.e F;
    private volatile VitaClient G;
    private volatile com.xunmeng.pinduoduo.arch.vita.i.a H;
    private volatile com.xunmeng.pinduoduo.arch.vita.e I;
    private volatile t J;
    private volatile a K;
    private volatile b L;
    private volatile m M;
    private volatile g N;
    private volatile com.xunmeng.pinduoduo.arch.vita.fs.d O;
    private volatile c P;
    private volatile com.xunmeng.pinduoduo.arch.vita.h.a.b Q;
    private volatile com.xunmeng.pinduoduo.arch.vita.h.b.c R;
    private volatile com.xunmeng.pinduoduo.arch.vita.p.a S;
    private volatile v T;
    private volatile u U;
    private volatile p V;
    private volatile com.xunmeng.pinduoduo.arch.vita.g.i W;

    @Override // com.xunmeng.pinduoduo.arch.vita.n.q
    public an b() {
        if (this.A == null) {
            synchronized (com.xunmeng.pinduoduo.arch.vita.j.l.class) {
                if (this.A == null) {
                    this.A = new com.xunmeng.pinduoduo.arch.vita.j.l(h(), g());
                }
            }
        }
        return this.A;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.q
    public ac c() {
        if (this.B == null) {
            synchronized (com.xunmeng.pinduoduo.arch.vita.j.c.class) {
                if (this.B == null) {
                    this.B = new com.xunmeng.pinduoduo.arch.vita.j.c(b(), d(), k(), g(), n());
                }
            }
        }
        return this.B;
    }

    public am d() {
        if (this.C == null) {
            synchronized (com.xunmeng.pinduoduo.arch.vita.j.a.class) {
                if (this.C == null) {
                    this.C = new com.xunmeng.pinduoduo.arch.vita.j.a(f());
                }
            }
        }
        return this.C;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.q
    public VitaClient e() {
        if (this.G == null) {
            synchronized (VitaClient.class) {
                if (this.G == null) {
                    this.G = new com.xunmeng.pinduoduo.arch.vita.client.pushpull.q(new com.xunmeng.pinduoduo.arch.vita.client.pushpull.i(), new com.xunmeng.pinduoduo.arch.vita.client.a());
                    com.xunmeng.pinduoduo.arch.vita.f.a aVar = new com.xunmeng.pinduoduo.arch.vita.f.a();
                    com.xunmeng.pinduoduo.arch.vita.inner.v.c().n(aVar);
                    com.xunmeng.pinduoduo.arch.vita.inner.v.c().o(aVar);
                    com.xunmeng.pinduoduo.arch.vita.client.pushpull.g gVar = new com.xunmeng.pinduoduo.arch.vita.client.pushpull.g();
                    com.xunmeng.pinduoduo.arch.vita.inner.v.c().o(gVar);
                    com.xunmeng.pinduoduo.arch.vita.inner.v.c().n(gVar);
                }
            }
        }
        return this.G;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.q
    public com.xunmeng.pinduoduo.arch.vita.g f() {
        if (this.D == null) {
            synchronized (com.xunmeng.pinduoduo.arch.vita.inner.q.class) {
                if (this.D == null) {
                    this.D = new com.xunmeng.pinduoduo.arch.vita.inner.q();
                }
            }
        }
        return this.D;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.q
    public com.xunmeng.pinduoduo.arch.vita.fs.b.a g() {
        if (this.E == null) {
            synchronized (com.xunmeng.pinduoduo.arch.vita.fs.b.a.class) {
                if (this.E == null) {
                    if (com.xunmeng.pinduoduo.arch.vita.b.a.h().d("open_migrate_local_to_mmkv_6980", false)) {
                        this.E = new com.xunmeng.pinduoduo.arch.vita.fs.b.i();
                    } else {
                        this.E = new com.xunmeng.pinduoduo.arch.vita.fs.b.d();
                    }
                }
            }
        }
        return this.E;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.q
    public com.xunmeng.pinduoduo.arch.vita.database.e h() {
        if (this.F == null) {
            synchronized (com.xunmeng.pinduoduo.arch.vita.database.e.class) {
                if (this.F == null) {
                    this.F = new com.xunmeng.pinduoduo.arch.vita.database.b();
                }
            }
        }
        return this.F;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.q
    public com.xunmeng.pinduoduo.arch.vita.i.a i() {
        if (this.H == null) {
            synchronized (com.xunmeng.pinduoduo.arch.vita.i.a.class) {
                if (this.H == null) {
                    this.H = new com.xunmeng.pinduoduo.arch.vita.i.a();
                }
            }
        }
        return this.H;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.q
    public com.xunmeng.pinduoduo.arch.vita.e j() {
        if (this.I == null) {
            synchronized (com.xunmeng.pinduoduo.arch.vita.e.class) {
                if (this.I == null) {
                    this.I = com.xunmeng.pinduoduo.arch.vita.b.a.b().g();
                }
            }
        }
        return this.I;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.q
    public t k() {
        if (this.J == null) {
            synchronized (t.class) {
                if (this.J == null) {
                    this.J = new com.xunmeng.pinduoduo.arch.vita.k.b(com.xunmeng.pinduoduo.arch.vita.b.a.b().h(), n());
                }
            }
        }
        return this.J;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.q
    public a l() {
        if (this.K == null) {
            synchronized (a.class) {
                if (this.K == null) {
                    this.K = com.xunmeng.pinduoduo.arch.vita.b.a.b().j();
                }
            }
        }
        return this.K;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.q
    public b m() {
        if (this.L == null) {
            synchronized (b.class) {
                if (this.L == null) {
                    this.L = com.xunmeng.pinduoduo.arch.vita.b.a.b().k();
                }
            }
        }
        return this.L;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.q
    public m n() {
        if (this.M == null) {
            synchronized (m.class) {
                if (this.M == null) {
                    this.M = new com.xunmeng.pinduoduo.arch.vita.inner.p();
                }
            }
        }
        return this.M;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.q
    public g o() {
        if (this.N == null) {
            synchronized (g.class) {
                if (this.N == null) {
                    this.N = new f(new j(p(), g(), j()));
                }
            }
        }
        return this.N;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.q
    public com.xunmeng.pinduoduo.arch.vita.fs.d p() {
        if (this.O == null) {
            synchronized (com.xunmeng.pinduoduo.arch.vita.fs.d.class) {
                if (this.O == null) {
                    this.O = new com.xunmeng.pinduoduo.arch.vita.fs.d(g(), com.xunmeng.pinduoduo.arch.vita.b.a.g(), com.xunmeng.pinduoduo.arch.vita.b.a.d().n());
                }
            }
        }
        return this.O;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.q
    public c q() {
        if (this.P == null) {
            synchronized (c.class) {
                if (this.P == null) {
                    this.P = new c(g(), i(), com.xunmeng.pinduoduo.arch.vita.b.a.g(), j(), com.xunmeng.pinduoduo.arch.vita.b.a.h(), e());
                }
            }
        }
        return this.P;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.q
    public com.xunmeng.pinduoduo.arch.vita.h.a.b r() {
        if (this.Q == null) {
            synchronized (com.xunmeng.pinduoduo.arch.vita.h.a.b.class) {
                if (this.Q == null) {
                    this.Q = new com.xunmeng.pinduoduo.arch.vita.h.a.b(h());
                }
            }
        }
        return this.Q;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.q
    public com.xunmeng.pinduoduo.arch.vita.h.b.c s() {
        if (this.R == null) {
            synchronized (com.xunmeng.pinduoduo.arch.vita.h.b.c.class) {
                if (this.R == null) {
                    this.R = new com.xunmeng.pinduoduo.arch.vita.h.b.c(h(), g());
                }
            }
        }
        return this.R;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.q
    public com.xunmeng.pinduoduo.arch.vita.p.a t() {
        if (this.S == null) {
            synchronized (com.xunmeng.pinduoduo.arch.vita.p.a.class) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                this.S = com.xunmeng.pinduoduo.arch.vita.b.a.b().b("Vita", true, null);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072C6\u0005\u0007%d", "0", Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
            }
        }
        return this.S;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.q
    public v u() {
        if (this.T == null) {
            synchronized (ah.class) {
                if (this.T == null) {
                    this.T = new ah(com.xunmeng.pinduoduo.arch.vita.b.a.g(), i(), j(), a(), l(), com.xunmeng.pinduoduo.arch.vita.b.a.h());
                }
            }
        }
        return this.T;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.q
    public u v() {
        if (this.U == null) {
            synchronized (x.class) {
                if (this.U == null) {
                    this.U = new x(com.xunmeng.pinduoduo.arch.vita.b.a.g(), i(), j(), a(), l(), com.xunmeng.pinduoduo.arch.vita.b.a.h(), g(), w(), f(), com.xunmeng.pinduoduo.arch.vita.b.a.j());
                }
            }
        }
        return this.U;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.q
    public p w() {
        if (this.V == null) {
            synchronized (h.class) {
                if (this.V == null) {
                    this.V = new h(com.xunmeng.pinduoduo.arch.vita.b.a.g());
                }
            }
        }
        return this.V;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.q
    public com.xunmeng.pinduoduo.arch.vita.g.i z() {
        if (this.W == null) {
            synchronized (com.xunmeng.pinduoduo.arch.vita.g.i.class) {
                if (this.W == null) {
                    this.W = new com.xunmeng.pinduoduo.arch.vita.g.d();
                }
            }
        }
        return this.W;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.q
    public com.xunmeng.pinduoduo.arch.vita.fs.e.a a() {
        return com.xunmeng.pinduoduo.arch.vita.inner.a.c();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.q
    public com.xunmeng.pinduoduo.arch.vita.cleaner.c x() {
        return o.b();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.q
    public com.xunmeng.pinduoduo.arch.vita.memory_cache.a y() {
        return com.xunmeng.pinduoduo.arch.vita.memory_cache.d.c();
    }
}
