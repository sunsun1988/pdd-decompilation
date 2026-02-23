package com.xunmeng.pinduoduo.event.entity;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b implements Iterable<c> {

    /* renamed from: a  reason: collision with root package name */
    public C0624b f14647a;
    private Map<String, C0624b> k = new HashMap();
    private C0624b l;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    class a implements Iterator<c> {

        /* renamed from: a  reason: collision with root package name */
        C0624b f14648a;

        a() {
            this.f14648a = b.this.f14647a;
        }

        @Override // java.util.Iterator
        /* renamed from: c */
        public c next() {
            C0624b c0624b = this.f14648a;
            this.f14648a = c0624b.b;
            return c0624b.f14649a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f14648a != null) {
                return true;
            }
            return false;
        }
    }

    public boolean i(c cVar) {
        if (cVar == null) {
            return false;
        }
        String f = cVar.f();
        if (TextUtils.isEmpty(f)) {
            return false;
        }
        return this.k.containsKey(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.event.entity.b$b  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0624b {

        /* renamed from: a  reason: collision with root package name */
        c f14649a;
        C0624b b;
        C0624b c;

        C0624b(C0624b c0624b, c cVar, C0624b c0624b2) {
            this.f14649a = cVar;
            this.b = c0624b2;
            this.c = c0624b;
        }
    }

    public void d(c cVar) {
        if (cVar == null) {
            return;
        }
        String f = cVar.f();
        if (TextUtils.isEmpty(f) || this.k.containsKey(f)) {
            return;
        }
        C0624b c0624b = new C0624b(null, cVar, this.f14647a);
        C0624b c0624b2 = this.f14647a;
        if (c0624b2 != null) {
            c0624b2.c = c0624b;
        }
        this.f14647a = c0624b;
        if (this.l == null) {
            this.l = c0624b;
        }
        l.I(this.k, f, c0624b);
    }

    public void e(c cVar) {
        if (cVar == null) {
            return;
        }
        String f = cVar.f();
        if (TextUtils.isEmpty(f) || this.k.containsKey(f)) {
            return;
        }
        C0624b c0624b = new C0624b(this.l, cVar, null);
        C0624b c0624b2 = this.l;
        if (c0624b2 != null) {
            c0624b2.b = c0624b;
        }
        this.l = c0624b;
        if (this.f14647a == null) {
            this.f14647a = c0624b;
        }
        l.I(this.k, f, c0624b);
    }

    public int f() {
        return l.M(this.k);
    }

    public void g(int i) {
        C0624b c0624b = this.f14647a;
        while (i > 0 && c0624b != null) {
            this.k.remove(c0624b.f14649a.f());
            c0624b = c0624b.b;
            i--;
        }
        if (c0624b != null) {
            c0624b.c = null;
        } else {
            this.l = null;
        }
        this.f14647a = c0624b;
    }

    public void h(int i) {
        C0624b c0624b = this.l;
        while (i > 0 && c0624b != null) {
            this.k.remove(c0624b.f14649a.f());
            c0624b = c0624b.c;
            i--;
        }
        if (c0624b != null) {
            c0624b.b = null;
        } else {
            this.f14647a = c0624b;
        }
        this.l = c0624b;
    }

    @Override // java.lang.Iterable
    public Iterator<c> iterator() {
        return new a();
    }

    public void j() {
        this.k.clear();
        this.f14647a = null;
        this.l = null;
    }

    public void b(List<String> list) {
        Iterator V = l.V(list);
        while (V.hasNext()) {
            c((String) V.next());
        }
    }

    public void c(String str) {
        C0624b c0624b;
        if (TextUtils.isEmpty(str) || (c0624b = (C0624b) l.h(this.k, str)) == null) {
            return;
        }
        if (c0624b.c != null) {
            c0624b.c.b = c0624b.b;
        } else {
            this.f14647a = c0624b.b;
        }
        if (c0624b.b != null) {
            c0624b.b.c = c0624b.c;
        } else {
            this.l = c0624b.c;
        }
        this.k.remove(str);
    }
}
