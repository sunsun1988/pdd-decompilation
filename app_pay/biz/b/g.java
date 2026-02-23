package com.xunmeng.pinduoduo.app_pay.biz.b;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class g {
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0061, code lost:
        if ((r9 instanceof com.xunmeng.pinduoduo.app_pay.biz.a.n) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0068, code lost:
        if ((r9 instanceof com.xunmeng.pinduoduo.app_pay.biz.a.m) != false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(com.xunmeng.pinduoduo.pay_core.common.PayResult r7, com.xunmeng.pinduoduo.pay_core.common.PayParam r8, com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.a r9) {
        /*
            com.xunmeng.pinduoduo.pay_core.common.ErrorInfo r7 = r7.errorInfo
            r0 = 1
            r1 = 0
            if (r7 == 0) goto Le
            boolean r7 = r7.isSignedPayFailed()
            if (r7 == 0) goto Le
            r7 = 1
            goto Lf
        Le:
            r7 = 0
        Lf:
            java.lang.String r8 = r8.getPayDecisionStrategyScene()
            if (r8 == 0) goto L6d
            r2 = -1
            int r3 = com.xunmeng.pinduoduo.aop_defensor.l.i(r8)
            r4 = 4
            r5 = 3
            r6 = 2
            switch(r3) {
                case 412051486: goto L49;
                case 424934885: goto L3f;
                case 868185444: goto L35;
                case 1594153277: goto L2b;
                case 1777535542: goto L21;
                default: goto L20;
            }
        L20:
            goto L52
        L21:
            java.lang.String r3 = "normalOrderPageAfterDistributePapFail"
            boolean r3 = com.xunmeng.pinduoduo.aop_defensor.l.R(r8, r3)
            if (r3 == 0) goto L52
            r2 = 1
            goto L52
        L2b:
            java.lang.String r3 = "skuPanelDistributeGenericScene"
            boolean r3 = com.xunmeng.pinduoduo.aop_defensor.l.R(r8, r3)
            if (r3 == 0) goto L52
            r2 = 3
            goto L52
        L35:
            java.lang.String r3 = "amountLimitForbidPapDecision"
            boolean r3 = com.xunmeng.pinduoduo.aop_defensor.l.R(r8, r3)
            if (r3 == 0) goto L52
            r2 = 2
            goto L52
        L3f:
            java.lang.String r3 = "normalOrderPagePapDecision"
            boolean r3 = com.xunmeng.pinduoduo.aop_defensor.l.R(r8, r3)
            if (r3 == 0) goto L52
            r2 = 0
            goto L52
        L49:
            java.lang.String r3 = "skuPanelAllPayScene"
            boolean r3 = com.xunmeng.pinduoduo.aop_defensor.l.R(r8, r3)
            if (r3 == 0) goto L52
            r2 = 4
        L52:
            if (r2 == 0) goto L64
            if (r2 == r0) goto L64
            if (r2 == r6) goto L5d
            if (r2 == r5) goto L5d
            if (r2 == r4) goto L5d
            goto L6d
        L5d:
            if (r7 == 0) goto L6b
            boolean r7 = r9 instanceof com.xunmeng.pinduoduo.app_pay.biz.a.n
            if (r7 == 0) goto L6b
            goto L6c
        L64:
            if (r7 == 0) goto L6b
            boolean r7 = r9 instanceof com.xunmeng.pinduoduo.app_pay.biz.a.m
            if (r7 == 0) goto L6b
            goto L6c
        L6b:
            r0 = 0
        L6c:
            r1 = r0
        L6d:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r9 = "is matching scene: "
            r7.append(r9)
            r7.append(r8)
            java.lang.String r8 = "... "
            r7.append(r8)
            if (r1 == 0) goto L84
            java.lang.String r8 = "matched!"
            goto L86
        L84:
            java.lang.String r8 = "not match!"
        L86:
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            java.lang.String r8 = "Pay.SceneDecisionPredictor"
            java.lang.String r9 = "0"
            com.xunmeng.core.log.Logger.logI(r8, r7, r9)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_pay.biz.b.g.a(com.xunmeng.pinduoduo.pay_core.common.PayResult, com.xunmeng.pinduoduo.pay_core.common.PayParam, com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService$a):boolean");
    }
}
