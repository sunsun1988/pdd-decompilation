package com.xunmeng.pinduoduo.event.g;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.event.entity.Event;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private final List<com.xunmeng.pinduoduo.event.g.a> d;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final b f14651a = new b();
    }

    public void b(com.xunmeng.pinduoduo.event.g.a aVar) {
        if (aVar != null && !this.d.contains(aVar)) {
            com.xunmeng.pinduoduo.event.h.a.a("Event.OnEventListenerManager", "addListener " + aVar);
            this.d.add(aVar);
        }
    }

    public void c(Event event) {
        Iterator V = l.V(this.d);
        while (V.hasNext()) {
            ((com.xunmeng.pinduoduo.event.g.a) V.next()).a(event);
        }
    }

    private b() {
        this.d = new ArrayList(5);
    }

    public static b a() {
        return a.f14651a;
    }
}
