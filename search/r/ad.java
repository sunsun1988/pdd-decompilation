package com.xunmeng.pinduoduo.search.r;

import android.widget.BaseAdapter;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.search.r.ab;
import com.xunmeng.pinduoduo.search.viewmodel.MainSearchViewModel;
import com.xunmeng.pinduoduo.ui.widget.tags.SeeMoreTagLayout;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ad extends ab.a {
    @Override // com.xunmeng.pinduoduo.search.r.ab.a
    public boolean f() {
        this.f20367a = false;
        return true;
    }

    @Override // com.xunmeng.pinduoduo.search.r.ab.a
    public void b(BaseFragment baseFragment, MainSearchViewModel mainSearchViewModel, com.xunmeng.pinduoduo.search.h.b bVar) {
        SeeMoreTagLayout h;
        if (!this.f20367a && mainSearchViewModel != null && bVar != null) {
            String value = mainSearchViewModel.u().getValue();
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("goods", value) && (h = bVar.h()) != null && h.getVisibility() == 0) {
                this.f20367a = true;
                int childCount = h.getChildCount() - 1;
                BaseAdapter adapter = h.getAdapter();
                if (adapter instanceof com.xunmeng.pinduoduo.app_search_common.history.internal.a) {
                    com.xunmeng.pinduoduo.app_search_common.history.internal.a aVar = (com.xunmeng.pinduoduo.app_search_common.history.internal.a) adapter;
                    c.o(baseFragment, 99887, "history_query_list", childCount, aVar, value, mainSearchViewModel.k(), mainSearchViewModel.K());
                    if (aVar.r()) {
                        c.r(baseFragment, aVar.d);
                    }
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.search.r.ab.a
    public boolean c() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.search.r.ab.a
    public boolean e() {
        return true;
    }
}
