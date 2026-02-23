package com.xunmeng.pinduoduo.search.rank.b;

import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.search.r.af;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends Trackable<com.xunmeng.pinduoduo.search.rank.a.a> {

    /* renamed from: a  reason: collision with root package name */
    private final BaseFragment f20377a;
    private final int b;

    @Override // com.xunmeng.pinduoduo.util.impr.Trackable
    public void track() {
        BaseFragment baseFragment;
        if (this.t != 0 && (baseFragment = this.f20377a) != null) {
            af.f(baseFragment).pageElSn(8450728).appendSafely("list_idx", (Object) Integer.valueOf(this.b)).appendSafely("list_name", ((com.xunmeng.pinduoduo.search.rank.a.a) this.t).b()).appendSafely("list_url", ((com.xunmeng.pinduoduo.search.rank.a.a) this.t).e()).appendSafely("i_rec", (Object) ((com.xunmeng.pinduoduo.search.rank.a.a) this.t).a()).impr().track();
        }
    }

    public a(BaseFragment baseFragment, com.xunmeng.pinduoduo.search.rank.a.a aVar, int i) {
        super(aVar);
        this.f20377a = baseFragment;
        this.b = i;
    }
}
