package com.xunmeng.pinduoduo.search.r;

import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class x extends Trackable<com.xunmeng.pinduoduo.search.search_mall.a.a.a> {

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<PDDFragment> f20374a;
    private final int b;

    @Override // com.xunmeng.pinduoduo.util.impr.Trackable
    public void track() {
        WeakReference<PDDFragment> weakReference = this.f20374a;
        if (weakReference == null) {
            return;
        }
        com.xunmeng.pinduoduo.search.search_mall.a.a.e.d(weakReference.get(), (com.xunmeng.pinduoduo.search.search_mall.a.a.a) this.t, this.b);
        if (this.t != 0) {
            com.xunmeng.pinduoduo.search.search_mall.a.a.e.a(this.f20374a.get(), ((com.xunmeng.pinduoduo.search.search_mall.a.a.a) this.t).b(), this.b, ((com.xunmeng.pinduoduo.search.search_mall.a.a.a) this.t).d(0), 0);
            com.xunmeng.pinduoduo.search.search_mall.a.a.e.a(this.f20374a.get(), ((com.xunmeng.pinduoduo.search.search_mall.a.a.a) this.t).b(), this.b, ((com.xunmeng.pinduoduo.search.search_mall.a.a.a) this.t).d(1), 1);
        }
    }

    public x(WeakReference<PDDFragment> weakReference, com.xunmeng.pinduoduo.search.search_mall.a.a.a aVar, int i, String str) {
        super(aVar, str);
        this.f20374a = weakReference;
        this.b = i;
    }
}
