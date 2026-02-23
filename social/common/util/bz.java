package com.xunmeng.pinduoduo.social.common.util;

import com.xunmeng.pinduoduo.social.common.entity.NewTimelineInfo;
import com.xunmeng.pinduoduo.social.common.view.MomentsRefreshTipView;
import com.xunmeng.pinduoduo.social.common.view.RefreshRecyclerView;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bz {
    private RefreshRecyclerView i;
    private MomentsRefreshTipView j;
    private a k;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void e();
    }

    private void l() {
        RefreshRecyclerView refreshRecyclerView;
        if (this.j != null && (refreshRecyclerView = this.i) != null) {
            refreshRecyclerView.setRefreshController(this);
            this.j.setController(this);
        }
    }

    public int a() {
        MomentsRefreshTipView momentsRefreshTipView = this.j;
        if (momentsRefreshTipView != null) {
            return momentsRefreshTipView.getRefreshViewHeight();
        }
        return 1;
    }

    public void b(final NewTimelineInfo newTimelineInfo) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.j).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(newTimelineInfo) { // from class: com.xunmeng.pinduoduo.social.common.util.ca
            private final NewTimelineInfo b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                ((MomentsRefreshTipView) obj).setTimelineInfo(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = newTimelineInfo;
            }
        });
    }

    public void c() {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.j).f(cb.b);
    }

    public boolean d() {
        return com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.j).h(cc.f22139a).j(false));
    }

    public void e() {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.i).f(cd.b);
    }

    public void f() {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.j).f(ce.b);
    }

    public void g() {
        a aVar = this.k;
        if (aVar != null) {
            aVar.e();
        }
    }

    public bz(RefreshRecyclerView refreshRecyclerView, MomentsRefreshTipView momentsRefreshTipView, a aVar) {
        this.i = refreshRecyclerView;
        this.j = momentsRefreshTipView;
        this.k = aVar;
        l();
    }
}
