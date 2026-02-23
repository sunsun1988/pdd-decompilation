package com.xunmeng.pinduoduo.arch.quickcall;

import android.os.SystemClock;
import com.google.gson.Gson;
import com.google.gson.internal.C$Gson$Types;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.ah;
import okhttp3.ai;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public final class g {
    private final Gson l;

    public static void f(com.xunmeng.pinduoduo.net_base.hera.model.d dVar) {
        if (dVar != null) {
            dVar.q = SystemClock.elapsedRealtime();
            if (dVar.aJ) {
                dVar.p = dVar.q;
            }
        }
    }

    public static Type h(QuickCall.b bVar) {
        Type[] genericInterfaces;
        if (bVar != null) {
            for (Type type : bVar.getClass().getGenericInterfaces()) {
                if (type instanceof ParameterizedType) {
                    ParameterizedType parameterizedType = (ParameterizedType) type;
                    if (parameterizedType.getRawType() == QuickCall.b.class) {
                        return parameterizedType.getActualTypeArguments()[0];
                    }
                }
            }
            return Object.class;
        }
        return Object.class;
    }

    public static void i(ah ahVar, boolean z) {
        if (z && ahVar != null) {
            try {
                ahVar.w(Long.MAX_VALUE).l();
            } catch (Throwable th) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072s1\u0005\u0007%s", "0", th.getMessage());
            }
        }
    }

    public static void j(com.xunmeng.pinduoduo.net_base.hera.model.d dVar, int i, String str, f fVar) {
        if (dVar != null) {
            dVar.Y = SystemClock.elapsedRealtime();
            dVar.aD = i;
            dVar.aH = str;
            if (dVar.aJ) {
                dVar.Z = dVar.Y;
                dVar.al = dVar.aD;
                dVar.am = dVar.aH;
            }
            if (dVar.aJ || dVar.aA) {
                dVar.aa = SystemClock.elapsedRealtime();
            }
        }
    }

    public static void k(com.xunmeng.pinduoduo.net_base.hera.model.d dVar) {
        if (dVar != null) {
            if (dVar.aJ || dVar.aA) {
                dVar.ab = SystemClock.elapsedRealtime();
                com.xunmeng.pinduoduo.arch.quickcall.b.c.b().qcRequestEnd(dVar.e, dVar);
            }
        }
    }

    public <T> void a(okhttp3.f fVar, final QuickCall quickCall, final boolean z, final QuickCall.b<T> bVar, final PddHandler pddHandler, final long j, final com.xunmeng.pinduoduo.net_base.hera.model.d dVar) {
        QuickCall.e eVar;
        f(dVar);
        if (z) {
            eVar = new QuickCall.e(bVar, dVar);
        } else {
            eVar = bVar;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final Runnable[] runnableArr = {null};
        if (j > 0) {
            final QuickCall.b<T> bVar2 = eVar;
            runnableArr[0] = new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.g.1
                @Override // java.lang.Runnable
                public void run() {
                    if (atomicBoolean.compareAndSet(false, true)) {
                        quickCall.t(true);
                        Logger.logW("QuickClient", "timeout in quickcall timeout:" + j + "ms", "0");
                        bVar2.onFailure(new IOException("timeout in quickcall timeout:" + j + "ms"));
                    }
                }
            };
            pddHandler.postDelayed("requestTimeout", runnableArr[0], j);
        }
        final QuickCall.b<T> bVar3 = eVar;
        fVar.enqueue(new okhttp3.g() { // from class: com.xunmeng.pinduoduo.arch.quickcall.g.2
            @Override // okhttp3.g
            public void f(okhttp3.f fVar2, IOException iOException) {
                if (atomicBoolean.compareAndSet(false, true)) {
                    Runnable[] runnableArr2 = runnableArr;
                    if (runnableArr2[0] != null) {
                        pddHandler.removeCallbacks(runnableArr2[0]);
                    }
                    g.j(dVar, -1, com.xunmeng.pinduoduo.net_base.hera.a.c.a(iOException), null);
                    bVar3.onFailure(iOException);
                    if (!z) {
                        g.k(dVar);
                        return;
                    }
                    return;
                }
                g.j(dVar, -41601, com.xunmeng.pinduoduo.net_base.hera.a.c.a(iOException), null);
                if (fVar2 != null && fVar2.request() != null && fVar2.request().j() != null) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072rp\u0005\u0007%s", "0", fVar2.request().j().toString());
                }
                if (!z) {
                    g.k(dVar);
                }
            }

            @Override // okhttp3.g
            public void g(okhttp3.f fVar2, ah ahVar) {
                f fVar3;
                Type f;
                String str;
                boolean z2 = false;
                if (atomicBoolean.compareAndSet(false, true)) {
                    Runnable[] runnableArr2 = runnableArr;
                    if (runnableArr2[0] != null) {
                        pddHandler.removeCallbacks(runnableArr2[0]);
                    }
                    Type h = g.h(bVar);
                    try {
                        g.i(ahVar, z);
                        f = C$Gson$Types.f(h);
                        try {
                            if (!quickCall.s()) {
                                fVar3 = com.xunmeng.pinduoduo.arch.quickcall.b.c.b().processResponse(ahVar, f, quickCall);
                            } else {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00072rv", "0");
                                fVar3 = null;
                            }
                        } catch (NeedReturnException e) {
                            if (ahVar != null && ahVar.n() != null && ahVar.n().j() != null) {
                                str = ahVar.n().j().toString();
                            } else {
                                str = com.pushsdk.a.d;
                            }
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072rw\u0005\u0007%s\u0005\u0007%s", "0", e.getMessage(), str);
                            fVar3 = null;
                            z2 = true;
                        }
                    } catch (IOException e2) {
                        e = e2;
                        fVar3 = null;
                    }
                    if (z2) {
                        return;
                    }
                    try {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (fVar3 == null) {
                            fVar3 = g.this.g(ahVar, f);
                            com.xunmeng.pinduoduo.net_base.hera.model.d dVar2 = dVar;
                            if (dVar2 != null) {
                                dVar2.ae = SystemClock.elapsedRealtime() - elapsedRealtime;
                            }
                        }
                        e = null;
                    } catch (IOException e3) {
                        e = e3;
                    }
                    if (fVar3 != null) {
                        g.j(dVar, fVar3.b(), com.pushsdk.a.d, fVar3);
                        bVar3.onResponse(fVar3);
                        if (!z) {
                            g.k(dVar);
                            return;
                        }
                        return;
                    }
                    g.j(dVar, -41500, com.xunmeng.pinduoduo.net_base.hera.a.c.a(e), null);
                    bVar3.onFailure(e);
                    if (!z) {
                        g.k(dVar);
                        return;
                    }
                    return;
                }
                g.j(dVar, -41601, com.pushsdk.a.d, null);
                if (fVar2 != null && fVar2.request() != null && fVar2.request().j() != null) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072rV\u0005\u0007%s", "0", fVar2.request().j().toString());
                }
                if (!z) {
                    g.k(dVar);
                }
            }
        });
    }

    public <T> void b(okhttp3.f fVar, final boolean z, final QuickCall.b<T> bVar) {
        final QuickCall.b<T> bVar2;
        if (z) {
            bVar2 = new QuickCall.e<>(bVar, null);
        } else {
            bVar2 = bVar;
        }
        fVar.enqueue(new okhttp3.g() { // from class: com.xunmeng.pinduoduo.arch.quickcall.g.3
            @Override // okhttp3.g
            public void g(okhttp3.f fVar2, ah ahVar) {
                String str;
                Type h = g.h(bVar);
                f fVar3 = null;
                try {
                    g.i(ahVar, z);
                    fVar3 = g.this.g(ahVar, C$Gson$Types.f(h));
                    e = null;
                } catch (IOException e) {
                    e = e;
                }
                com.xunmeng.pinduoduo.net_base.hera.model.b e2 = c.e(fVar2);
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                if (fVar3 != null) {
                    if (e2 != null) {
                        e2.s = SystemClock.elapsedRealtime();
                        e2.y = fVar3.b();
                        atomicBoolean = e2.G;
                        fVar3.e(e2);
                    }
                    if (atomicBoolean.compareAndSet(false, true)) {
                        if (e2 != null) {
                            e2.E = true;
                            c.b().c(e2);
                        }
                        bVar2.onResponse(fVar3);
                        return;
                    }
                    if (e2 != null) {
                        e2.E = false;
                        c.b().c(e2);
                    }
                    g.this.c(fVar3.a());
                    return;
                }
                if (e2 != null) {
                    e2.s = SystemClock.elapsedRealtime();
                    if (e != null) {
                        str = e.getMessage();
                    } else {
                        str = com.pushsdk.a.d;
                    }
                    e2.z = str;
                    atomicBoolean = e2.G;
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    if (e2 != null) {
                        e2.E = true;
                        c.b().c(e2);
                    }
                    bVar2.onFailure(e);
                } else if (e2 != null) {
                    e2.E = false;
                    c.b().c(e2);
                }
            }

            @Override // okhttp3.g
            public void f(okhttp3.f fVar2, IOException iOException) {
                String str;
                com.xunmeng.pinduoduo.net_base.hera.model.b e = c.e(fVar2);
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                if (e != null) {
                    e.s = SystemClock.elapsedRealtime();
                    if (iOException != null) {
                        str = iOException.getMessage();
                    } else {
                        str = com.pushsdk.a.d;
                    }
                    e.z = str;
                    atomicBoolean = e.G;
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    if (e != null) {
                        e.E = true;
                        c.b().c(e);
                    }
                    bVar2.onFailure(iOException);
                } else if (e != null) {
                    e.E = false;
                    c.b().c(e);
                }
            }
        });
    }

    public void c(ah ahVar) {
        if (ahVar != null) {
            try {
                if (ahVar.x() != null) {
                    ahVar.x().close();
                    if (ahVar.n() != null) {
                        Logger.logW(com.pushsdk.a.d, "\u0005\u00072rq\u0005\u0007%s", "0", ahVar.n().j());
                    }
                }
            } catch (Throwable th) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072rq\u0005\u0007%s", "0", th.getMessage());
            }
        }
    }

    public <T> f<T> d(okhttp3.f fVar, Type type, QuickCall quickCall, com.xunmeng.pinduoduo.net_base.hera.model.d dVar) throws IOException {
        String str;
        f(dVar);
        ah execute = fVar.execute();
        int i = 0;
        f fVar2 = null;
        try {
            if (!quickCall.s()) {
                fVar2 = com.xunmeng.pinduoduo.arch.quickcall.b.c.b().processResponse(execute, type, quickCall);
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072ru", "0");
            }
        } catch (NeedReturnException e) {
            if (execute != null && execute.n() != null && execute.n().j() != null) {
                str = execute.n().j().toString();
            } else {
                str = com.pushsdk.a.d;
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072rW\u0005\u0007%s\u0005\u0007%s", "0", e.getMessage(), str);
        }
        if (fVar2 == null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            f<T> g = g(execute, type);
            if (dVar != null) {
                dVar.ae = SystemClock.elapsedRealtime() - elapsedRealtime;
            }
            if (g != null) {
                i = g.b();
            }
            j(dVar, i, com.pushsdk.a.d, g);
            k(dVar);
            return g;
        }
        j(dVar, fVar2.b(), com.pushsdk.a.d, fVar2);
        k(dVar);
        return fVar2;
    }

    public f g(ah ahVar, Type type) throws IOException {
        Object obj;
        String str;
        Object jSONArray;
        Object obj2;
        if (type != f.class) {
            HashMap hashMap = new HashMap();
            try {
                ai x = ahVar.x();
                if (type != ai.class && type != ah.class) {
                    ahVar = ahVar.y().v(new QuickCall.d(x.a(), x.b())).C();
                }
                ah ahVar2 = ahVar;
                if (!ahVar2.q()) {
                    str = x.l();
                    obj = null;
                } else {
                    if (type == ai.class) {
                        obj = x;
                    } else if (type == ah.class) {
                        str = null;
                        obj = ahVar2;
                    } else {
                        if (type != null && "byte[]".equals(type.toString())) {
                            obj2 = x.j();
                        } else {
                            if (ahVar2.p() != 204 && ahVar2.p() != 205 && type != Void.class) {
                                String l = x.l();
                                if (type == String.class) {
                                    obj2 = l;
                                } else {
                                    if (type == JSONObject.class) {
                                        jSONArray = new JSONObject(l);
                                    } else if (type == JSONArray.class) {
                                        jSONArray = new JSONArray(l);
                                    } else {
                                        obj2 = this.l.fromJson(l, type);
                                    }
                                    obj = jSONArray;
                                }
                            }
                            x.close();
                            obj = null;
                            str = null;
                        }
                        obj = obj2;
                    }
                    str = null;
                }
                return new f(ahVar2, obj, str, null, hashMap, null);
            } catch (RuntimeException | JSONException e) {
                throw new IOException(e);
            }
        }
        throw new IllegalArgumentException("Can't use generic type of <Response>, maybe you need <okhttp3.Response> ?");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(Gson gson) {
        this.l = gson;
    }

    public <T> f<T> e(okhttp3.f fVar, Type type) throws IOException {
        int i;
        com.xunmeng.pinduoduo.net_base.hera.model.b e = c.e(fVar);
        if (e != null) {
            e.f18288a = SystemClock.elapsedRealtime();
        }
        try {
            f<T> g = g(fVar.execute(), type);
            if (e != null) {
                e.s = SystemClock.elapsedRealtime();
                if (g != null) {
                    i = g.b();
                } else {
                    i = -1;
                }
                e.y = i;
                if (g != null) {
                    g.e(e);
                }
                c.b().c(e);
            }
            return g;
        } catch (IOException e2) {
            if (e != null) {
                e.s = SystemClock.elapsedRealtime();
                e.z = e2.getMessage();
                c.b().c(e);
            }
            throw e2;
        }
    }
}
