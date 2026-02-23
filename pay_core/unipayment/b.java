package com.xunmeng.pinduoduo.pay_core.unipayment;

import com.xunmeng.pinduoduo.pay_core.entity.InstallmentInfo;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayMethodInfo;
import com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    public static c a(com.xunmeng.pinduoduo.pay_core.channel.b bVar) {
        return new c(bVar);
    }

    public static c b(PayMethodInfo payMethodInfo, InstallmentInfo installmentInfo) {
        return new c(payMethodInfo, installmentInfo);
    }

    public static void c(IPaymentService iPaymentService) {
        iPaymentService.closeUniPaymentDialog();
    }
}
