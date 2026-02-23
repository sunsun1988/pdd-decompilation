package com.xunmeng.pinduoduo.social.common.c;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class d<E> implements a<E>, c, Collection<E> {
    public static com.android.efix.a o;
    private final List<b> s = new ArrayList();

    @Override // java.util.Collection
    public boolean add(E e) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{e}, this, o, false, 23260);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        q();
        boolean g = g(e);
        r();
        return g;
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{collection}, this, o, false, 23266);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        q();
        boolean j = j(collection);
        r();
        return j;
    }

    @Override // java.util.Collection
    public void clear() {
        if (com.android.efix.d.c(new Object[0], this, o, false, 23272).f1422a) {
            return;
        }
        q();
        m();
        r();
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{obj}, this, o, false, 23253);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return c(obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{collection}, this, o, false, 23264);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return i(collection);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, o, false, 23250);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return b();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, o, false, 23255);
        if (c.f1422a) {
            return (Iterator) c.b;
        }
        return d();
    }

    @Override // com.xunmeng.pinduoduo.social.common.c.c
    public void n(b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, this, o, false, 23244).f1422a) {
            return;
        }
        this.s.add(bVar);
    }

    public void p() {
        if (com.android.efix.d.c(new Object[0], this, o, false, 23274).f1422a) {
            return;
        }
        Iterator V = l.V(this.s);
        while (V.hasNext()) {
            b bVar = (b) V.next();
            if (bVar != null) {
                bVar.a(this);
            }
        }
    }

    public void r() {
        if (com.android.efix.d.c(new Object[0], this, o, false, 23276).f1422a) {
            return;
        }
        p();
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{obj}, this, o, false, 23262);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        q();
        boolean h = h(obj);
        r();
        return h;
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{collection}, this, o, false, 23268);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        q();
        boolean k = k(collection);
        r();
        return k;
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{collection}, this, o, false, 23270);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        q();
        boolean l = l(collection);
        r();
        return l;
    }

    @Override // java.util.Collection
    public int size() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, o, false, 23249);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return a();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, o, false, 23257);
        if (c.f1422a) {
            return (Object[]) c.b;
        }
        return e();
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{tArr}, this, o, false, 23258);
        if (c.f1422a) {
            return (T[]) ((Object[]) c.b);
        }
        return (T[]) f(tArr);
    }

    public void q() {
    }
}
