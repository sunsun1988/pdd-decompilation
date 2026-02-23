package com.xunmeng.pinduoduo.review.f;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class ax extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    private int f19804a;

    public abstract void c(com.xunmeng.pinduoduo.review.h.c cVar, PDDFragment pDDFragment, int i);

    /* JADX INFO: Access modifiers changed from: protected */
    public void k() {
        m(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void l() {
        m(true);
    }

    protected void m(boolean z) {
        if (z) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
            this.itemView.getLayoutParams().height = this.f19804a;
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
        this.itemView.getLayoutParams().height = 0;
    }

    public ax(View view) {
        super(view);
        this.f19804a = 0;
        if (view.getLayoutParams() != null) {
            this.f19804a = view.getLayoutParams().height;
        }
    }

    public boolean g(int i) {
        return false;
    }

    public void e() {
    }

    public boolean f() {
        return false;
    }

    public void h() {
    }
}
