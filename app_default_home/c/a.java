package com.xunmeng.pinduoduo.app_default_home.c;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private final List<InterfaceC0396a> h;
    private InterfaceC0396a i;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_default_home.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public interface InterfaceC0396a {
        void a();
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class b {

        /* renamed from: a  reason: collision with root package name */
        static final a f7123a = new a();
    }

    public void f() {
        this.i = null;
    }

    public void d() {
        Iterator V = l.V(this.h);
        while (V.hasNext()) {
            ((InterfaceC0396a) V.next()).a();
        }
    }

    public void e() {
        com.xunmeng.pinduoduo.home.base.a.a.a(this.i, com.xunmeng.pinduoduo.app_default_home.c.b.f7124a);
    }

    public void g(InterfaceC0396a interfaceC0396a) {
        if (interfaceC0396a != null && com.xunmeng.pinduoduo.app_default_home.util.c.r()) {
            this.h.remove(interfaceC0396a);
        }
    }

    private a() {
        this.h = new CopyOnWriteArrayList();
    }

    public void b(InterfaceC0396a interfaceC0396a) {
        if (com.xunmeng.pinduoduo.app_default_home.util.c.r() && !this.h.contains(interfaceC0396a)) {
            this.h.add(interfaceC0396a);
        }
    }

    public void c(InterfaceC0396a interfaceC0396a) {
        if (!com.xunmeng.pinduoduo.app_default_home.util.c.r()) {
            return;
        }
        this.i = interfaceC0396a;
    }

    public static a a() {
        return b.f7123a;
    }
}
