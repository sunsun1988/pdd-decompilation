package com.xunmeng.pinduoduo.app_pay.core.cell;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.pay_core.paycheck.PayCheckReq;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class g extends d {
    @Override // com.xunmeng.pinduoduo.app_pay.core.cell.d, com.xunmeng.pinduoduo.app_pay.core.cell.a
    public void dispatch() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072cx", "0");
        String valueFromExtra = this.mPayParam.getValueFromExtra(PayCheckReq.EXTRA_INFO_KEY_PAY_TICKET);
        if (TextUtils.isEmpty(valueFromExtra)) {
            valueFromExtra = this.mPayParam.getValueFromExtra("payTicket");
        }
        com.xunmeng.pinduoduo.router.e.j(this.mFragment.getContext(), com.xunmeng.pinduoduo.app_pay.core.j.f(this.mPayParam.getOrderSn(), valueFromExtra));
        sendMessage(1);
        super.dispatch();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(d dVar) {
        super(dVar);
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.cell.d
    int getPeriod() {
        return 3;
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.cell.a
    a next() {
        return null;
    }
}
