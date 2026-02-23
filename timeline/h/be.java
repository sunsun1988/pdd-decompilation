package com.xunmeng.pinduoduo.timeline.h;

import android.support.v4.app.Fragment;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class be extends RecyclerView.ViewHolder implements com.xunmeng.pinduoduo.social.common.k.d {
    public static com.android.efix.a u;
    public PDDFragment v;
    public RecyclerView w;
    public com.xunmeng.pinduoduo.social.common.g.d x;
    public com.xunmeng.pinduoduo.social.common.g.b y;

    public void A(String str, LoadingType loadingType) {
        PDDFragment pDDFragment;
        if (!com.android.efix.d.c(new Object[]{str, loadingType}, this, u, false, 16367).f1422a && (pDDFragment = this.v) != null) {
            pDDFragment.showLoading(str, loadingType);
        }
    }

    public void B() {
        PDDFragment pDDFragment;
        if (!com.android.efix.d.c(new Object[0], this, u, false, 16368).f1422a && (pDDFragment = this.v) != null) {
            pDDFragment.hideLoading();
        }
    }

    public void C(RecyclerView recyclerView) {
        if (com.android.efix.d.c(new Object[]{recyclerView}, this, u, false, 16371).f1422a) {
            return;
        }
        this.w = recyclerView;
        this.y = E();
        this.x = D();
    }

    public com.xunmeng.pinduoduo.social.common.g.d D() {
        com.xunmeng.pinduoduo.social.common.g.a aVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, u, false, 23517);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.social.common.g.d) c.b;
        }
        RecyclerView recyclerView = this.w;
        if (recyclerView != null && (recyclerView.getAdapter() instanceof com.xunmeng.pinduoduo.social.common.g.a) && (aVar = (com.xunmeng.pinduoduo.social.common.g.a) this.w.getAdapter()) != null) {
            return aVar.f21826a;
        }
        return null;
    }

    public com.xunmeng.pinduoduo.social.common.g.b E() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, u, false, 23518);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.social.common.g.b) c.b;
        }
        RecyclerView recyclerView = this.w;
        if (recyclerView != null && (recyclerView.getAdapter() instanceof com.xunmeng.pinduoduo.social.common.g.b)) {
            return (com.xunmeng.pinduoduo.social.common.g.b) this.w.getAdapter();
        }
        return null;
    }

    public boolean F() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, u, false, 16374);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        RecyclerView recyclerView = this.w;
        return recyclerView != null && (recyclerView.getAdapter() instanceof com.xunmeng.pinduoduo.timeline.new_moments.a.g);
    }

    public boolean G() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, u, false, 16375);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        RecyclerView recyclerView = this.w;
        return recyclerView != null && (recyclerView.getAdapter() instanceof com.xunmeng.pinduoduo.timeline.moment_detail.a.a);
    }

    public boolean H() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, u, false, 16376);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        RecyclerView recyclerView = this.w;
        return recyclerView != null && (recyclerView.getAdapter() instanceof com.xunmeng.pinduoduo.timeline.new_moments.profile.a);
    }

    public boolean I() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, u, false, 16377);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        RecyclerView recyclerView = this.w;
        return recyclerView != null && (recyclerView.getAdapter() instanceof com.xunmeng.pinduoduo.timeline.moment_list.a.b) && ((com.xunmeng.pinduoduo.timeline.moment_list.a.b) this.w.getAdapter()).au() == 1;
    }

    public boolean J() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, u, false, 16378);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        RecyclerView recyclerView = this.w;
        return recyclerView != null && (recyclerView.getAdapter() instanceof com.xunmeng.pinduoduo.timeline.moment_list.a.b) && ((com.xunmeng.pinduoduo.timeline.moment_list.a.b) this.w.getAdapter()).au() == 4;
    }

    public boolean K() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, u, false, 16379);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        RecyclerView recyclerView = this.w;
        return recyclerView != null && (recyclerView.getAdapter() instanceof com.xunmeng.pinduoduo.timeline.moment_list.a.b) && ((com.xunmeng.pinduoduo.timeline.moment_list.a.b) this.w.getAdapter()).au() == 7;
    }

    public boolean L() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, u, false, 16380);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        RecyclerView recyclerView = this.w;
        return recyclerView != null && (recyclerView.getAdapter() instanceof com.xunmeng.pinduoduo.timeline.moment_list.a.b) && ((com.xunmeng.pinduoduo.timeline.moment_list.a.b) this.w.getAdapter()).au() == 6;
    }

    @Override // com.xunmeng.pinduoduo.social.common.k.d
    public boolean L_() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, u, false, 16369);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        PDDFragment pDDFragment = this.v;
        return (pDDFragment == null || !pDDFragment.isAdded() || com.xunmeng.pinduoduo.util.a.c(this.itemView.getContext())) ? false : true;
    }

    public boolean M() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, u, false, 16381);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        RecyclerView recyclerView = this.w;
        return recyclerView != null && (recyclerView.getAdapter() instanceof com.xunmeng.pinduoduo.timeline.moment_list.a.b) && ((com.xunmeng.pinduoduo.timeline.moment_list.a.b) this.w.getAdapter()).au() == 9;
    }

    public boolean N() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, u, false, 16382);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        RecyclerView recyclerView = this.w;
        return recyclerView != null && (recyclerView.getAdapter() instanceof com.xunmeng.pinduoduo.timeline.moment_feed.a.a);
    }

    public int O() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, u, false, 16383);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (I()) {
            return 40;
        }
        if (J()) {
            return 53;
        }
        if (K()) {
            return 63;
        }
        if (L()) {
            return 57;
        }
        if (M()) {
            return 76;
        }
        if (N()) {
            return 77;
        }
        return 10;
    }

    @Override // com.xunmeng.pinduoduo.social.common.k.d
    public Object c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, u, false, 16370);
        if (c.f1422a) {
            return c.b;
        }
        PDDFragment pDDFragment = this.v;
        if (pDDFragment != null) {
            return pDDFragment.requestTag();
        }
        return null;
    }

    public void z(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, u, false, 16366).f1422a) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        if (z) {
            layoutParams.height = -2;
            layoutParams.width = -1;
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
            layoutParams.height = 0;
            layoutParams.width = 0;
        }
        this.itemView.setLayoutParams(layoutParams);
    }

    public ViewGroup J_() {
        if (this.itemView instanceof ViewGroup) {
            return (ViewGroup) this.itemView;
        }
        return null;
    }

    public be(View view) {
        super(view);
        if (view.getContext() instanceof BaseActivity) {
            Fragment currentFragment = ((BaseActivity) view.getContext()).currentFragment();
            if (currentFragment instanceof PDDFragment) {
                this.v = (PDDFragment) currentFragment;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.k.d
    public Fragment d() {
        return this.v;
    }
}
