package com.xunmeng.pinduoduo.home.base.c;

import android.support.v4.view.ViewPager;
import com.xunmeng.pinduoduo.home.base.c.b;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private b h;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.home.base.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    private static class C0676a {

        /* renamed from: a  reason: collision with root package name */
        public static a f16342a = new a();
    }

    public void c(ViewPager.OnPageChangeListener onPageChangeListener) {
        b bVar = this.h;
        if (bVar != null) {
            bVar.i(onPageChangeListener);
        }
    }

    public void d(ViewPager.OnPageChangeListener onPageChangeListener) {
        b bVar = this.h;
        if (bVar != null) {
            bVar.j(onPageChangeListener);
        }
    }

    public int e(String str) {
        b bVar = this.h;
        if (bVar != null) {
            return bVar.f(str);
        }
        return -1;
    }

    public boolean f(String str) {
        b bVar = this.h;
        if (bVar != null && bVar.g(str)) {
            return true;
        }
        return false;
    }

    public void g(b.a aVar) {
        b bVar = this.h;
        if (bVar != null) {
            bVar.h(aVar);
        }
    }

    public void b(b bVar) {
        this.h = bVar;
    }

    private a() {
    }

    public static a a() {
        return C0676a.f16342a;
    }
}
