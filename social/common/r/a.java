package com.xunmeng.pinduoduo.social.common.r;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.arch.foundation.a.c;
import com.xunmeng.pinduoduo.arch.foundation.a.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.social.common.r.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0881a<T> {
        private T h;

        public static <T> C0881a<T> a(T t) {
            return new C0881a<>(t);
        }

        public boolean e() {
            if (this.h == null) {
                return true;
            }
            return false;
        }

        public C0881a(T t) {
            this.h = t;
        }

        public T c(T t) {
            if (d()) {
                return this.h;
            }
            return t;
        }

        public boolean d() {
            if (e()) {
                return false;
            }
            T t = this.h;
            if ((t instanceof String) && TextUtils.isEmpty((String) t)) {
                return false;
            }
            return true;
        }

        public void f(com.xunmeng.pinduoduo.arch.foundation.a.a<T> aVar) {
            if (d()) {
                aVar.a(this.h);
            }
        }

        public <R> C0881a<R> g(c<T, ? extends R> cVar) {
            R r;
            if (d()) {
                r = cVar.apply(this.h);
            } else {
                r = null;
            }
            return new C0881a<>(r);
        }

        public T b() {
            return this.h;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b<T> extends C0881a<Collection<T>> {
        public static <T> b<T> h(Collection<T> collection) {
            return new b<>(collection);
        }

        public <R> b<R> m(c<T, ? extends R> cVar) {
            ArrayList arrayList = new ArrayList();
            if (!e()) {
                for (T t : b()) {
                    R apply = cVar.apply(t);
                    if (apply != null) {
                        arrayList.add(apply);
                    }
                }
            }
            return new b<>(arrayList);
        }

        public b<T> n(d<T> dVar) {
            ArrayList arrayList = new ArrayList();
            if (!e()) {
                for (T t : b()) {
                    if (dVar.test(t)) {
                        arrayList.add(t);
                    }
                }
            }
            return new b<>(arrayList);
        }

        @Override // com.xunmeng.pinduoduo.social.common.r.a.C0881a
        /* renamed from: i */
        public Collection<T> b() {
            return (Collection) super.b();
        }

        public List<T> j() {
            if (e()) {
                return new ArrayList();
            }
            return new ArrayList(b());
        }

        public Set<T> k() {
            if (e()) {
                return new HashSet();
            }
            return new HashSet(b());
        }

        public void l(com.xunmeng.pinduoduo.arch.foundation.a.a<T> aVar) {
            if (d()) {
                for (T t : b()) {
                    aVar.a(t);
                }
            }
        }

        public b(Collection<T> collection) {
            super(collection);
        }
    }
}
