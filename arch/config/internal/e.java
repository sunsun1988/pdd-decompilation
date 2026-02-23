package com.xunmeng.pinduoduo.arch.config.internal;

import android.util.Pair;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.config.GlobalListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e {
    private static volatile e G;

    /* renamed from: a  reason: collision with root package name */
    final Map<String, List<Pair<Boolean, com.xunmeng.pinduoduo.arch.config.e>>> f8206a = new HashMap();
    final Map<String, List<Pair<Boolean, com.xunmeng.pinduoduo.arch.config.a>>> b = new HashMap();
    final Map<String, List<Pair<Boolean, com.xunmeng.pinduoduo.arch.config.f>>> c = new HashMap();
    private final List<GlobalListener> B = new ArrayList();
    private final List<com.xunmeng.pinduoduo.arch.config.a> C = new ArrayList();
    private final List<com.xunmeng.pinduoduo.arch.config.d> D = new ArrayList();
    private final List<com.xunmeng.pinduoduo.arch.config.c> E = new ArrayList();
    private final List<com.xunmeng.pinduoduo.arch.config.b> F = new ArrayList();

    public boolean e(String str, boolean z, com.xunmeng.pinduoduo.arch.config.f fVar) {
        List list;
        char c;
        if (fVar == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072nR", "0");
            return false;
        }
        synchronized (this.c) {
            list = (List) l.h(this.c, str);
            if (list == null) {
                list = new ArrayList();
                l.I(this.c, str, list);
            }
        }
        synchronized (list) {
            ListIterator listIterator = list.listIterator();
            c = 0;
            while (listIterator.hasNext()) {
                Pair pair = (Pair) listIterator.next();
                if (((com.xunmeng.pinduoduo.arch.config.f) pair.second).equals(fVar)) {
                    if (z == p.g((Boolean) pair.first)) {
                        c = 1;
                    } else {
                        c = 2;
                        listIterator.set(new Pair(Boolean.valueOf(z), fVar));
                    }
                }
            }
            if (c == 0) {
                list.add(new Pair(Boolean.valueOf(z), fVar));
            }
        }
        return c != 1;
    }

    public boolean h(String str, boolean z, com.xunmeng.pinduoduo.arch.config.a aVar) {
        List list;
        char c;
        if (aVar == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072od", "0");
            return false;
        }
        synchronized (this.b) {
            list = (List) l.h(this.b, str);
            if (list == null) {
                list = new ArrayList();
                l.I(this.b, str, list);
            }
        }
        synchronized (list) {
            ListIterator listIterator = list.listIterator();
            c = 0;
            while (listIterator.hasNext()) {
                Pair pair = (Pair) listIterator.next();
                if (((com.xunmeng.pinduoduo.arch.config.a) pair.second).equals(aVar)) {
                    if (z == p.g((Boolean) pair.first)) {
                        c = 1;
                    } else {
                        c = 2;
                        listIterator.set(new Pair(Boolean.valueOf(z), aVar));
                    }
                }
            }
            if (c == 0) {
                list.add(new Pair(Boolean.valueOf(z), aVar));
            }
        }
        return c != 1;
    }

    public boolean k(String str, boolean z, com.xunmeng.pinduoduo.arch.config.e eVar) {
        List list;
        char c;
        if (eVar == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072ov", "0");
            return false;
        }
        synchronized (this.f8206a) {
            list = (List) l.h(this.f8206a, str);
            if (list == null) {
                list = new ArrayList();
                l.I(this.f8206a, str, list);
            }
        }
        synchronized (list) {
            ListIterator listIterator = list.listIterator();
            c = 0;
            while (listIterator.hasNext()) {
                Pair pair = (Pair) listIterator.next();
                if (((com.xunmeng.pinduoduo.arch.config.e) pair.second).equals(eVar)) {
                    if (z == p.g((Boolean) pair.first)) {
                        c = 1;
                    } else {
                        c = 2;
                        listIterator.set(new Pair(Boolean.valueOf(z), eVar));
                    }
                }
            }
            if (c == 0) {
                list.add(new Pair(Boolean.valueOf(z), eVar));
            }
        }
        return c != 1;
    }

    public synchronized void l(com.xunmeng.pinduoduo.arch.config.a aVar) {
        if (aVar != null) {
            this.C.add(aVar);
        }
    }

    public synchronized void m(com.xunmeng.pinduoduo.arch.config.d dVar) {
        if (dVar != null) {
            this.D.add(dVar);
        }
    }

    public synchronized void n(com.xunmeng.pinduoduo.arch.config.d dVar) {
        this.D.remove(dVar);
    }

    public synchronized List<com.xunmeng.pinduoduo.arch.config.d> o() {
        return this.D;
    }

    public synchronized void p(com.xunmeng.pinduoduo.arch.config.c cVar) {
        if (cVar != null) {
            this.E.add(cVar);
        }
    }

    public synchronized void q(com.xunmeng.pinduoduo.arch.config.c cVar) {
        this.E.remove(cVar);
    }

    public synchronized List<com.xunmeng.pinduoduo.arch.config.c> r() {
        return this.E;
    }

    public synchronized List<com.xunmeng.pinduoduo.arch.config.b> s() {
        return this.F;
    }

    public synchronized void t(com.xunmeng.pinduoduo.arch.config.b bVar) {
        if (bVar != null) {
            this.F.add(bVar);
        }
    }

    public synchronized void u(com.xunmeng.pinduoduo.arch.config.b bVar) {
        this.F.remove(bVar);
    }

    public synchronized List<GlobalListener> z() {
        return this.B;
    }

    public static e d() {
        if (G == null) {
            synchronized (e.class) {
                if (G == null) {
                    G = new e();
                }
            }
        }
        return G;
    }

    public boolean f(String str, com.xunmeng.pinduoduo.arch.config.f fVar) {
        List list;
        synchronized (this.c) {
            list = (List) l.h(this.c, str);
        }
        boolean z = false;
        if (list != null) {
            synchronized (list) {
                if (fVar == null) {
                    if (!list.isEmpty()) {
                        z = true;
                    }
                    list.clear();
                } else {
                    Iterator V = l.V(list);
                    while (V.hasNext()) {
                        if (((com.xunmeng.pinduoduo.arch.config.f) ((Pair) V.next()).second).equals(fVar)) {
                            V.remove();
                            z = true;
                        }
                    }
                }
            }
        }
        return z;
    }

    public List<Pair<Boolean, com.xunmeng.pinduoduo.arch.config.f>> g(String str) {
        List list;
        synchronized (this.c) {
            list = (List) l.h(this.c, str);
        }
        List<Pair<Boolean, com.xunmeng.pinduoduo.arch.config.f>> emptyList = Collections.emptyList();
        if (list != null) {
            synchronized (list) {
                emptyList = new ArrayList<>(list);
            }
        }
        return emptyList;
    }

    public boolean i(String str, com.xunmeng.pinduoduo.arch.config.a aVar) {
        List list;
        synchronized (this.b) {
            list = (List) l.h(this.b, str);
        }
        boolean z = false;
        if (list != null) {
            synchronized (list) {
                if (aVar == null) {
                    if (!list.isEmpty()) {
                        z = true;
                    }
                    list.clear();
                } else {
                    Iterator V = l.V(list);
                    while (V.hasNext()) {
                        if (((com.xunmeng.pinduoduo.arch.config.a) ((Pair) V.next()).second).equals(aVar)) {
                            V.remove();
                            z = true;
                        }
                    }
                }
            }
        }
        return z;
    }

    public List<Pair<Boolean, com.xunmeng.pinduoduo.arch.config.a>> j(String str) {
        List list;
        synchronized (this.b) {
            list = (List) l.h(this.b, str);
        }
        List<Pair<Boolean, com.xunmeng.pinduoduo.arch.config.a>> emptyList = Collections.emptyList();
        if (list != null) {
            synchronized (list) {
                emptyList = new ArrayList<>(list);
            }
        }
        return emptyList;
    }

    public void v(GlobalListener globalListener) {
        this.B.add(globalListener);
    }

    public void w(GlobalListener globalListener) {
        this.B.remove(globalListener);
    }

    public boolean x(String str, com.xunmeng.pinduoduo.arch.config.e eVar) {
        List list;
        synchronized (this.f8206a) {
            list = (List) l.h(this.f8206a, str);
        }
        boolean z = false;
        if (list != null) {
            synchronized (list) {
                if (eVar == null) {
                    if (!list.isEmpty()) {
                        z = true;
                    }
                    list.clear();
                } else {
                    Iterator V = l.V(list);
                    while (V.hasNext()) {
                        if (((com.xunmeng.pinduoduo.arch.config.e) ((Pair) V.next()).second).equals(eVar)) {
                            V.remove();
                            z = true;
                        }
                    }
                }
            }
        }
        return z;
    }

    public List<Pair<Boolean, com.xunmeng.pinduoduo.arch.config.e>> y(String str) {
        List list;
        synchronized (this.f8206a) {
            list = (List) l.h(this.f8206a, str);
        }
        List<Pair<Boolean, com.xunmeng.pinduoduo.arch.config.e>> emptyList = Collections.emptyList();
        if (list != null) {
            synchronized (list) {
                emptyList = new ArrayList<>(list);
            }
        }
        return emptyList;
    }

    private e() {
    }

    public List<com.xunmeng.pinduoduo.arch.config.a> A() {
        return this.C;
    }
}
