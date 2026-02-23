package com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.b;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.wallet.common.card.entity.CardBindInfo;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class e extends RecyclerView.ViewHolder {
    protected final com.xunmeng.pinduoduo.wallet.common.base.services.c j;
    protected CardBindInfo k;

    protected abstract void b(CardBindInfo cardBindInfo, int i);

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean d(CardBindInfo cardBindInfo, int i) {
        if (this.k != cardBindInfo) {
            return true;
        }
        return false;
    }

    public void l(CardBindInfo cardBindInfo, int i) {
        if (cardBindInfo == null) {
            l.T(this.itemView, 8);
            return;
        }
        l.T(this.itemView, 0);
        if (d(cardBindInfo, i)) {
            b(cardBindInfo, i);
        }
        this.k = cardBindInfo;
    }

    public e(View view, com.xunmeng.pinduoduo.wallet.common.base.services.c cVar) {
        super(view);
        this.j = cVar;
    }
}
