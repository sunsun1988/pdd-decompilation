package com.xunmeng.pinduoduo.goods.z;

import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface n<T> extends ItemFlex.d, Iterator<Trackable<T>> {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static abstract class a<T> extends Trackable<T> implements n<T> {

        /* renamed from: a  reason: collision with root package name */
        private int f16325a;
        private int c;
        private com.xunmeng.pinduoduo.goods.model.m d;
        private String e;
        public int i;
        public int j;

        public a() {
            super(null);
        }

        public abstract Trackable<T> b(com.xunmeng.pinduoduo.goods.model.m mVar, String str);

        public T m(List<T> list) {
            int k;
            if (list == null || list.isEmpty() || (k = k()) < 0 || k >= com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                return null;
            }
            return (T) com.xunmeng.pinduoduo.aop_defensor.l.y(list, k);
        }

        @Override // com.xunmeng.pinduoduo.goods.z.n
        public void g(int i, com.xunmeng.pinduoduo.goods.model.m mVar, String str) {
            this.j = i;
            this.i = 0;
            this.d = mVar;
            this.e = str;
        }

        @Override // java.util.Iterator
        /* renamed from: h */
        public final Trackable<T> next() {
            Trackable<T> trackable;
            com.xunmeng.pinduoduo.goods.model.m mVar = this.d;
            if (mVar != null) {
                trackable = b(mVar, this.e);
            } else {
                trackable = null;
            }
            this.i++;
            return trackable;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.i < this.c - this.f16325a) {
                return true;
            }
            return false;
        }

        public int k() {
            return this.j - this.f16325a;
        }

        @Override // com.xunmeng.pinduoduo.util.ItemFlex.d
        public void l(int i, int i2, int i3) {
            this.f16325a = i2;
            this.c = i3;
        }

        public a(T t, String str) {
            super(t, str);
        }
    }

    void g(int i, com.xunmeng.pinduoduo.goods.model.m mVar, String str);

    Trackable<T> h();
}
