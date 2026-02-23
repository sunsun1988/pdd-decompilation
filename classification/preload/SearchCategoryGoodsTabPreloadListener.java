package com.xunmeng.pinduoduo.classification.preload;

import android.os.Bundle;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.classification.k.d;
import com.xunmeng.pinduoduo.classification.viewmodel.SearchCategoryViewModel;
import com.xunmeng.pinduoduo.router.preload.IPreloadListener;
import com.xunmeng.pinduoduo.router.preload.a;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SearchCategoryGoodsTabPreloadListener implements IPreloadListener {
    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public boolean csEnable() {
        return a.c(this);
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public boolean enable() {
        return com.xunmeng.pinduoduo.classification.j.a.a();
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public void preload(Bundle bundle) {
        String u = com.xunmeng.pinduoduo.t.a.u();
        if (bundle != null) {
            bundle.putString("pre_list_id", u);
        }
        if (bundle != null && bundle.containsKey(BaseFragment.EXTRA_KEY_PROPS)) {
            SearchCategoryViewModel searchCategoryViewModel = new SearchCategoryViewModel();
            searchCategoryViewModel.a(bundle);
            if (!searchCategoryViewModel.b()) {
                return;
            }
            new d(null, searchCategoryViewModel).d(u);
        }
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public String owner() {
        return "search_catgoods_tab";
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public boolean radical() {
        return true;
    }
}
