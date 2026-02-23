package com.xunmeng.pinduoduo.wallet.common.accountbiz.bind;

import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.wallet.common.card.entity.CardBindInfo;

/* loaded from: classes6.dex */
public final /* synthetic */ class f implements ICondition {
    private final CardBindInfo.JumpQueryBank b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ICondition a(CardBindInfo.JumpQueryBank jumpQueryBank) {
        return new f(jumpQueryBank);
    }

    @Override // com.xunmeng.pinduoduo.interfaces.ICondition
    public boolean accept() {
        return this.b.isValid();
    }

    private f(CardBindInfo.JumpQueryBank jumpQueryBank) {
        this.b = jumpQueryBank;
    }
}
