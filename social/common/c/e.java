package com.xunmeng.pinduoduo.social.common.c;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e<E> extends d<E> implements List<E> {
    public static com.android.efix.a s;
    private final List<E> u;

    public static <E> e<E> t(List<E> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, null, s, true, 23243);
        if (c.f1422a) {
            return (e) c.b;
        }
        return new e<>(list);
    }

    @Override // com.xunmeng.pinduoduo.social.common.c.a
    public int a() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, s, false, 23245);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return l.u(this.u);
    }

    @Override // java.util.List
    public void add(int i, E e) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), e}, this, s, false, 23279).f1422a) {
            return;
        }
        q();
        l.C(this.u, i, e);
        r();
    }

    @Override // java.util.List
    public boolean addAll(int i, Collection<? extends E> collection) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), collection}, this, s, false, 23271);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        q();
        boolean addAll = this.u.addAll(i, collection);
        r();
        return addAll;
    }

    @Override // com.xunmeng.pinduoduo.social.common.c.a
    public boolean b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, s, false, 23246);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.u.isEmpty();
    }

    @Override // com.xunmeng.pinduoduo.social.common.c.a
    public boolean c(Object obj) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{obj}, this, s, false, 23247);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.u.contains(obj);
    }

    @Override // com.xunmeng.pinduoduo.social.common.c.a
    public Iterator<E> d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, s, false, 23251);
        if (c.f1422a) {
            return (Iterator) c.b;
        }
        return l.V(this.u);
    }

    @Override // com.xunmeng.pinduoduo.social.common.c.a
    public Object[] e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, s, false, 23252);
        if (c.f1422a) {
            return (Object[]) c.b;
        }
        return this.u.toArray();
    }

    @Override // com.xunmeng.pinduoduo.social.common.c.a
    public <T> T[] f(T[] tArr) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{tArr}, this, s, false, 23254);
        if (c.f1422a) {
            return (T[]) ((Object[]) c.b);
        }
        return (T[]) this.u.toArray(tArr);
    }

    @Override // com.xunmeng.pinduoduo.social.common.c.a
    public boolean g(E e) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{e}, this, s, false, 23256);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.u.add(e);
    }

    @Override // java.util.List
    public E get(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, s, false, 23273);
        if (c.f1422a) {
            return (E) c.b;
        }
        return (E) l.y(this.u, i);
    }

    @Override // com.xunmeng.pinduoduo.social.common.c.a
    public boolean h(Object obj) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{obj}, this, s, false, 23259);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.u.remove(obj);
    }

    @Override // com.xunmeng.pinduoduo.social.common.c.a
    public boolean i(Collection<?> collection) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{collection}, this, s, false, 23261);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.u.containsAll(collection);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{obj}, this, s, false, 23285);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.u.indexOf(obj);
    }

    @Override // com.xunmeng.pinduoduo.social.common.c.a
    public boolean j(Collection<? extends E> collection) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{collection}, this, s, false, 23263);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.u.addAll(collection);
    }

    @Override // com.xunmeng.pinduoduo.social.common.c.a
    public boolean k(Collection<?> collection) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{collection}, this, s, false, 23265);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.u.removeAll(collection);
    }

    @Override // com.xunmeng.pinduoduo.social.common.c.a
    public boolean l(Collection<?> collection) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{collection}, this, s, false, 23267);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.u.retainAll(collection);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{obj}, this, s, false, 23286);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.u.lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, s, false, 23288);
        if (c.f1422a) {
            return (ListIterator) c.b;
        }
        return this.u.listIterator();
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, s, false, 23291);
        if (c.f1422a) {
            return (ListIterator) c.b;
        }
        return this.u.listIterator();
    }

    @Override // com.xunmeng.pinduoduo.social.common.c.a
    public void m() {
        if (com.android.efix.d.c(new Object[0], this, s, false, 23269).f1422a) {
            return;
        }
        this.u.clear();
    }

    @Override // java.util.List
    public E remove(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, s, false, 23282);
        if (c.f1422a) {
            return (E) c.b;
        }
        q();
        E remove = this.u.remove(i);
        r();
        return remove;
    }

    @Override // java.util.List
    public E set(int i, E e) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), e}, this, s, false, 23275);
        if (c.f1422a) {
            return (E) c.b;
        }
        return this.u.set(i, e);
    }

    @Override // java.util.List
    public List<E> subList(int i, int i2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, s, false, 23295);
        if (c.f1422a) {
            return (List) c.b;
        }
        return this.u.subList(i, i2);
    }

    public e(List<E> list) {
        this.u = list;
    }
}
