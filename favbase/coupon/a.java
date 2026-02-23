package com.xunmeng.pinduoduo.favbase.coupon;

import android.util.LruCache;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a<K, T> {
    private boolean e = true;
    private LruCache<K, T> f;

    private void g() {
        this.f = new LruCache<K, T>(2097152) { // from class: com.xunmeng.pinduoduo.favbase.coupon.a.1
            @Override // android.util.LruCache
            protected void entryRemoved(boolean z, K k, T t, T t2) {
                super.entryRemoved(z, k, t, t2);
            }
        };
    }

    public void a(K k, T t) {
        if (!this.e) {
            return;
        }
        this.f.put(k, t);
    }

    public T b(K k) {
        if (!this.e) {
            return null;
        }
        return this.f.get(k);
    }

    public void c(K k) {
        if (!this.e) {
            return;
        }
        this.f.remove(k);
    }

    public void d() {
        this.f.evictAll();
    }

    public a() {
        g();
    }
}
