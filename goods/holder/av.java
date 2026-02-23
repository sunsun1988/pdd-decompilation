package com.xunmeng.pinduoduo.goods.holder;

import android.support.v7.widget.RecyclerView;
import android.view.View;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class av extends RecyclerView.ViewHolder {
    public boolean k;
    public a l;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        boolean i();

        boolean j();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void m() {
        o(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void n() {
        o(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void o(boolean z) {
        this.k = z;
        if (z) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
            this.itemView.getLayoutParams().height = -2;
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
        this.itemView.getLayoutParams().height = 0;
    }

    public av(View view) {
        super(view);
        this.k = false;
    }
}
