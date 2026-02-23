package com.xunmeng.pinduoduo.wallet.common.accountbiz.bind;

import android.arch.lifecycle.Observer;

/* loaded from: classes6.dex */
public final /* synthetic */ class p implements Observer {
    private final com.xunmeng.pinduoduo.wallet.common.accountbiz.a b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Observer a(com.xunmeng.pinduoduo.wallet.common.accountbiz.a aVar) {
        return new p(aVar);
    }

    @Override // android.arch.lifecycle.Observer
    public void onChanged(Object obj) {
        this.b.y((com.xunmeng.pinduoduo.wallet.common.card.rec.d) obj);
    }

    private p(com.xunmeng.pinduoduo.wallet.common.accountbiz.a aVar) {
        this.b = aVar;
    }
}
