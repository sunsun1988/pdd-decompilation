package com.xunmeng.pinduoduo.social.mall.base.a.a;

import android.support.v4.app.Fragment;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends RecyclerView.ViewHolder {
    protected PDDFragment m;
    protected RecyclerView n;
    public com.xunmeng.pinduoduo.social.mall.a.e.c o;
    protected com.xunmeng.pinduoduo.social.mall.a.e.b p;

    private void a() {
        RecyclerView recyclerView = this.n;
        if (recyclerView != null && (recyclerView.getAdapter() instanceof com.xunmeng.pinduoduo.social.mall.a.e.b)) {
            this.p = (com.xunmeng.pinduoduo.social.mall.a.e.b) this.n.getAdapter();
        }
    }

    private void b() {
        com.xunmeng.pinduoduo.social.mall.a.e.a aVar;
        RecyclerView recyclerView = this.n;
        if (recyclerView != null && (recyclerView.getAdapter() instanceof com.xunmeng.pinduoduo.social.mall.a.e.a) && (aVar = (com.xunmeng.pinduoduo.social.mall.a.e.a) this.n.getAdapter()) != null) {
            this.o = aVar.f;
        }
    }

    public boolean q() {
        RecyclerView recyclerView = this.n;
        if (recyclerView != null && (recyclerView.getAdapter() instanceof com.xunmeng.pinduoduo.social.mall.a.a)) {
            return true;
        }
        return false;
    }

    public b(View view, RecyclerView recyclerView) {
        super(view);
        if (view.getContext() instanceof BaseActivity) {
            Fragment currentFragment = ((BaseActivity) view.getContext()).currentFragment();
            if (currentFragment instanceof PDDFragment) {
                this.m = (PDDFragment) currentFragment;
            }
        }
        this.n = recyclerView;
        a();
        b();
    }
}
