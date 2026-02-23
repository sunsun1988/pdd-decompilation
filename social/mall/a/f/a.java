package com.xunmeng.pinduoduo.social.mall.a.f;

import com.xunmeng.pinduoduo.social.mall.a.h.a;
import com.xunmeng.pinduoduo.social.new_moments.event.SectionEvent;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class a<T extends com.xunmeng.pinduoduo.social.mall.a.h.a> {

    /* renamed from: a  reason: collision with root package name */
    protected final T f22288a;
    protected final com.xunmeng.pinduoduo.social.mall.a.g.a b;

    public abstract void c(SectionEvent sectionEvent);

    public void d() {
        this.b.e();
    }

    public void e() {
        this.f22288a.b();
        this.b.f();
    }

    public a(T t, com.xunmeng.pinduoduo.social.mall.a.g.a aVar) {
        this.f22288a = t;
        this.b = aVar;
    }
}
