package com.xunmeng.pinduoduo.ao;

import com.xunmeng.pinduoduo.ao.b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class a<T, K, V extends b<K>> {
    public WeakReference<V> U;

    /* renamed from: a  reason: collision with root package name */
    private Class<K> f6433a;
    protected final int P = 1;
    protected int Q = 1;
    public boolean R = false;
    public List<T> S = new ArrayList();
    public boolean T = false;
    public boolean V = true;

    public void W(V v) {
        this.U = new WeakReference<>(v);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void X() {
        this.U.clear();
    }

    public a(V v, Class<K> cls) {
        this.U = new WeakReference<>(v);
        this.f6433a = cls;
    }

    public void e(boolean z) {
        this.R = z;
    }
}
