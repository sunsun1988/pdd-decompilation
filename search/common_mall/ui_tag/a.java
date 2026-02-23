package com.xunmeng.pinduoduo.search.common_mall.ui_tag;

import android.view.View;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class a implements d {
    private final h j;

    /* JADX INFO: Access modifiers changed from: protected */
    public <T extends View> T a(int i, Class<T> cls) {
        T t = (T) this.j.a(i);
        if (t != null && t.getClass().equals(cls)) {
            return t;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(h hVar) {
        this.j = hVar;
    }

    public int b(int i, int i2) {
        return e.a(this, i, i2);
    }

    public int c(g gVar) {
        return e.b(this, gVar);
    }

    public int d(g gVar) {
        return e.c(this, gVar);
    }

    @Override // com.xunmeng.pinduoduo.search.common_mall.ui_tag.d
    public int e() {
        return e.d(this);
    }

    @Override // com.xunmeng.pinduoduo.search.common_mall.ui_tag.d
    public double g() {
        return e.f(this);
    }

    @Override // com.xunmeng.pinduoduo.search.common_mall.ui_tag.d
    public void f(View view, int i, int i2) {
        e.e(this, view, i, i2);
    }
}
