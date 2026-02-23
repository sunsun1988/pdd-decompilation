package com.xunmeng.pinduoduo.data_reporter.b;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b implements Iterable<com.xunmeng.pinduoduo.data_reporter.b.a> {

    /* renamed from: a  reason: collision with root package name */
    public C0603b f13886a;
    private Map<String, C0603b> j = new HashMap();
    private C0603b k;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    class a implements Iterator<com.xunmeng.pinduoduo.data_reporter.b.a> {

        /* renamed from: a  reason: collision with root package name */
        C0603b f13887a;

        a() {
            this.f13887a = b.this.f13886a;
        }

        @Override // java.util.Iterator
        /* renamed from: c */
        public com.xunmeng.pinduoduo.data_reporter.b.a next() {
            C0603b c0603b = this.f13887a;
            this.f13887a = c0603b.b;
            return c0603b.f13888a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f13887a != null) {
                return true;
            }
            return false;
        }
    }

    public boolean i(com.xunmeng.pinduoduo.data_reporter.b.a aVar) {
        if (aVar == null) {
            return false;
        }
        String a2 = aVar.a();
        if (TextUtils.isEmpty(a2)) {
            return false;
        }
        return this.j.containsKey(a2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.data_reporter.b.b$b  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0603b {

        /* renamed from: a  reason: collision with root package name */
        com.xunmeng.pinduoduo.data_reporter.b.a f13888a;
        C0603b b;
        C0603b c;

        C0603b(C0603b c0603b, com.xunmeng.pinduoduo.data_reporter.b.a aVar, C0603b c0603b2) {
            this.f13888a = aVar;
            this.b = c0603b2;
            this.c = c0603b;
        }
    }

    public void d(com.xunmeng.pinduoduo.data_reporter.b.a aVar) {
        if (aVar == null) {
            return;
        }
        String a2 = aVar.a();
        if (TextUtils.isEmpty(a2) || this.j.containsKey(a2)) {
            return;
        }
        C0603b c0603b = new C0603b(null, aVar, this.f13886a);
        C0603b c0603b2 = this.f13886a;
        if (c0603b2 != null) {
            c0603b2.c = c0603b;
        }
        this.f13886a = c0603b;
        if (this.k == null) {
            this.k = c0603b;
        }
        l.I(this.j, a2, c0603b);
    }

    public void e(com.xunmeng.pinduoduo.data_reporter.b.a aVar) {
        if (aVar == null) {
            return;
        }
        String a2 = aVar.a();
        if (TextUtils.isEmpty(a2) || this.j.containsKey(a2)) {
            return;
        }
        C0603b c0603b = new C0603b(this.k, aVar, null);
        C0603b c0603b2 = this.k;
        if (c0603b2 != null) {
            c0603b2.b = c0603b;
        }
        this.k = c0603b;
        if (this.f13886a == null) {
            this.f13886a = c0603b;
        }
        l.I(this.j, a2, c0603b);
    }

    public int f() {
        return l.M(this.j);
    }

    public void g(int i) {
        C0603b c0603b = this.f13886a;
        while (i > 0 && c0603b != null) {
            this.j.remove(c0603b.f13888a.a());
            c0603b = c0603b.b;
            i--;
        }
        if (c0603b != null) {
            c0603b.c = null;
        } else {
            this.k = null;
        }
        this.f13886a = c0603b;
    }

    public void h(int i) {
        C0603b c0603b = this.k;
        while (i > 0 && c0603b != null) {
            this.j.remove(c0603b.f13888a.a());
            c0603b = c0603b.c;
            i--;
        }
        if (c0603b != null) {
            c0603b.b = null;
        } else {
            this.f13886a = c0603b;
        }
        this.k = c0603b;
    }

    @Override // java.lang.Iterable
    public Iterator<com.xunmeng.pinduoduo.data_reporter.b.a> iterator() {
        return new a();
    }

    public void b(List<String> list) {
        Iterator V = l.V(list);
        while (V.hasNext()) {
            c((String) V.next());
        }
    }

    public void c(String str) {
        C0603b c0603b;
        if (TextUtils.isEmpty(str) || (c0603b = (C0603b) l.h(this.j, str)) == null) {
            return;
        }
        if (c0603b.c != null) {
            c0603b.c.b = c0603b.b;
        } else {
            this.f13886a = c0603b.b;
        }
        if (c0603b.b != null) {
            c0603b.b.c = c0603b.c;
        } else {
            this.k = c0603b.c;
        }
        this.j.remove(str);
    }
}
