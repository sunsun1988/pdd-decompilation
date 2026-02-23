package com.xunmeng.pinduoduo.app_favorite_mall.e;

import com.xunmeng.pinduoduo.base.fragment.BaseFragment;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e extends com.xunmeng.pinduoduo.personal.a {
    private int p = 0;

    public void b(BaseFragment baseFragment) {
        a(baseFragment, 0);
    }

    public void a(BaseFragment baseFragment, int i) {
        if (i == 0) {
            baseFragment.generateListId();
        }
        j(baseFragment, "mall_follow_scene", i + 1, baseFragment.getListId());
    }

    public void c(BaseFragment baseFragment) {
        a(baseFragment, this.p);
    }

    public void d(BaseFragment baseFragment) {
        m(baseFragment, "mall_follow_scene");
    }

    public void e(int i) {
        this.p = i;
    }
}
