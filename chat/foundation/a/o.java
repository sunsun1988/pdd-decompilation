package com.xunmeng.pinduoduo.chat.foundation.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class o<T> implements b<T> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f11033a;
    private final Map<String, T> l;
    private final com.xunmeng.pinduoduo.chat.foundation.b.d<T, String> m;
    private a<T> n;

    private String o(T t) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{t}, this, f11033a, false, 21563);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.m.b(t);
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.a.b
    public void b(Collection<T> collection) {
        if (com.android.efix.d.c(new Object[]{collection}, this, f11033a, false, 21557).f1422a || collection.size() == 0) {
            return;
        }
        HashMap hashMap = new HashMap();
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        for (T t : collection) {
            if (t != null) {
                String o = o(t);
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, o, t);
                if (this.l.containsKey(o)) {
                    arrayList2.add(t);
                } else {
                    arrayList.add(t);
                }
            }
        }
        this.l.putAll(hashMap);
        final Collection<T> f = f();
        this.n.d(new com.xunmeng.pinduoduo.chat.api.foundation.c(f, arrayList, arrayList2) { // from class: com.xunmeng.pinduoduo.chat.foundation.a.r

            /* renamed from: a  reason: collision with root package name */
            private final Collection f11036a;
            private final Collection b;
            private final Collection c;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                o.e(this.f11036a, this.b, this.c, (t) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11036a = f;
                this.b = arrayList;
                this.c = arrayList2;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.a.b
    public void c(Collection<T> collection) {
        if (com.android.efix.d.c(new Object[]{collection}, this, f11033a, false, 21558).f1422a || collection.size() == 0) {
            return;
        }
        final ArrayList arrayList = new ArrayList();
        for (T t : collection) {
            if (t != null && this.l.containsKey(o(t))) {
                this.l.remove(o(t));
                arrayList.add(t);
            }
        }
        final Collection<T> f = f();
        this.n.d(new com.xunmeng.pinduoduo.chat.api.foundation.c(f, arrayList) { // from class: com.xunmeng.pinduoduo.chat.foundation.a.s

            /* renamed from: a  reason: collision with root package name */
            private final Collection f11037a;
            private final Collection b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                o.d(this.f11037a, this.b, (t) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11037a = f;
                this.b = arrayList;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.a.b
    public Collection<T> f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f11033a, false, 21550);
        if (c.f1422a) {
            return (Collection) c.b;
        }
        return this.l.values();
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.a.b
    public void g() {
        if (com.android.efix.d.c(new Object[0], this, f11033a, false, 21552).f1422a) {
            return;
        }
        this.l.clear();
        this.n.d(q.f11035a);
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.a.b
    public void h(t<T> tVar) {
        if (com.android.efix.d.c(new Object[]{tVar}, this, f11033a, false, 21559).f1422a) {
            return;
        }
        this.n.b(tVar);
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.a.b
    public void i(t<T> tVar) {
        if (com.android.efix.d.c(new Object[]{tVar}, this, f11033a, false, 21560).f1422a) {
            return;
        }
        this.n.c(tVar);
    }

    public o() {
        this.l = new ConcurrentHashMap();
        this.n = new a<>();
        this.m = p.f11034a;
    }

    public o(com.xunmeng.pinduoduo.chat.foundation.b.d<T, String> dVar) {
        this.l = new ConcurrentHashMap();
        this.n = new a<>();
        this.m = dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(Collection collection, Collection collection2, t tVar) {
        tVar.d(collection);
        if (collection2.size() > 0) {
            tVar.f(collection2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void e(Collection collection, Collection collection2, Collection collection3, t tVar) {
        tVar.d(collection);
        if (collection2.size() > 0) {
            tVar.c(collection2);
        }
        if (collection3.size() > 0) {
            tVar.e(collection3);
        }
    }
}
