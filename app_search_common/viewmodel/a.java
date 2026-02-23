package com.xunmeng.pinduoduo.app_search_common.viewmodel;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class a<T> {

    /* renamed from: a  reason: collision with root package name */
    public int f7838a;
    public String b;
    protected final List<T> c = new ArrayList();

    public int e() {
        return l.u(this.c);
    }

    public void f() {
        this.c.clear();
    }

    public int g(int i) {
        return i;
    }

    public List<T> d() {
        return this.c;
    }
}
