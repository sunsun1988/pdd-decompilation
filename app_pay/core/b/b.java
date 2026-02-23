package com.xunmeng.pinduoduo.app_pay.core.b;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.app_pay.core.b.a.a.a.a;
import com.xunmeng.pinduoduo.app_pay.core.b.a.e.a;
import com.xunmeng.pinduoduo.app_pay.core.b.a.f.a;
import com.xunmeng.pinduoduo.app_pay.core.b.a.g.a;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.pay_core.common.PayParam;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    public static com.xunmeng.pinduoduo.app_pay.core.b.a.b a(int i) {
        switch (i) {
            case 1:
            case 8:
            case 11:
            case 17:
                return new com.xunmeng.pinduoduo.app_pay.core.b.a.a.b(i);
            case 2:
                return new com.xunmeng.pinduoduo.app_pay.core.b.a.j.e(i);
            case 3:
                return new com.xunmeng.pinduoduo.app_pay.core.b.a.h.b(i);
            case 4:
            case 6:
            case 12:
            case 13:
            case 16:
            default:
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072cf\u0005\u0007%s", "0", Integer.valueOf(i));
                return null;
            case 5:
                return new com.xunmeng.pinduoduo.app_pay.core.b.a.a.a.b(i);
            case 7:
                return new com.xunmeng.pinduoduo.app_pay.core.b.a.g.b(i);
            case 9:
                return new com.xunmeng.pinduoduo.app_pay.core.b.a.i.b(i);
            case 10:
            case 14:
                return new com.xunmeng.pinduoduo.app_pay.core.b.a.e.b(i);
            case 15:
                return new com.xunmeng.pinduoduo.app_pay.core.b.a.f.b(i);
            case 18:
                return new com.xunmeng.pinduoduo.app_pay.core.b.a.d.b(i);
        }
    }

    public static com.xunmeng.pinduoduo.app_pay.core.b.a.a b(BaseFragment baseFragment, PayParam payParam) {
        switch (payParam.getPaymentType()) {
            case 1:
            case 8:
            case 11:
                com.xunmeng.pinduoduo.app_pay.core.b.a.c cVar = new com.xunmeng.pinduoduo.app_pay.core.b.a.c();
                c(cVar, payParam);
                return new com.xunmeng.pinduoduo.app_pay.core.b.a.a.a(cVar, baseFragment);
            case 2:
                com.xunmeng.pinduoduo.app_pay.core.b.a.c cVar2 = new com.xunmeng.pinduoduo.app_pay.core.b.a.c();
                c(cVar2, payParam);
                return new com.xunmeng.pinduoduo.app_pay.core.b.a.j.d(cVar2, baseFragment);
            case 3:
                com.xunmeng.pinduoduo.app_pay.core.b.a.c cVar3 = new com.xunmeng.pinduoduo.app_pay.core.b.a.c();
                c(cVar3, payParam);
                return new com.xunmeng.pinduoduo.app_pay.core.b.a.h.a(cVar3, baseFragment);
            case 4:
            case 6:
            case 16:
            default:
                return null;
            case 5:
                a.C0408a c0408a = new a.C0408a();
                c(c0408a, payParam);
                return new com.xunmeng.pinduoduo.app_pay.core.b.a.a.a.a(c0408a, baseFragment);
            case 7:
                a.C0412a c0412a = new a.C0412a();
                c(c0412a, payParam);
                c0412a.f7662a = payParam.getTerm();
                return new com.xunmeng.pinduoduo.app_pay.core.b.a.g.a(c0412a, baseFragment);
            case 9:
                com.xunmeng.pinduoduo.app_pay.core.b.a.c cVar4 = new com.xunmeng.pinduoduo.app_pay.core.b.a.c();
                c(cVar4, payParam);
                return new com.xunmeng.pinduoduo.app_pay.core.b.a.i.a(cVar4, baseFragment);
            case 10:
            case 14:
                a.C0410a c0410a = new a.C0410a();
                c(c0410a, payParam);
                c0410a.f7660a = payParam.getTerm();
                c0410a.b = payParam.getValueFromExtra("bind_id");
                return new com.xunmeng.pinduoduo.app_pay.core.b.a.e.a(c0410a, baseFragment);
            case 12:
            case 17:
                com.xunmeng.pinduoduo.app_pay.core.b.a.c cVar5 = new com.xunmeng.pinduoduo.app_pay.core.b.a.c();
                c(cVar5, payParam);
                return new com.xunmeng.pinduoduo.app_pay.core.b.a.c.a(cVar5, baseFragment, payParam.getPaymentType());
            case 13:
                com.xunmeng.pinduoduo.app_pay.core.b.a.c cVar6 = new com.xunmeng.pinduoduo.app_pay.core.b.a.c();
                c(cVar6, payParam);
                return new com.xunmeng.pinduoduo.app_pay.core.b.a.b.a(cVar6, baseFragment);
            case 15:
                a.C0411a c0411a = new a.C0411a();
                c(c0411a, payParam);
                c0411a.f7661a = payParam.getTerm();
                return new com.xunmeng.pinduoduo.app_pay.core.b.a.f.a(c0411a, baseFragment);
            case 18:
                com.xunmeng.pinduoduo.app_pay.core.b.a.c cVar7 = new com.xunmeng.pinduoduo.app_pay.core.b.a.c();
                c(cVar7, payParam);
                return new com.xunmeng.pinduoduo.app_pay.core.b.a.d.a(cVar7, baseFragment);
        }
    }

    private static void c(com.xunmeng.pinduoduo.app_pay.core.b.a.c cVar, PayParam payParam) {
        cVar.c = payParam.getOrderSn();
        cVar.f = payParam.getPaymentType();
        int e = com.xunmeng.pinduoduo.basekit.commonutil.b.e(payParam.getValueFromExtra("app_id"), 0);
        if (e == 0) {
            e = com.xunmeng.pinduoduo.pay_core.a.a(payParam.getPaymentType());
        }
        cVar.e = e;
        cVar.g = com.xunmeng.pinduoduo.basekit.commonutil.b.e(com.aimi.android.common.e.d.a().i("jsCommonKey_order_paid_times", "0"), 0);
        cVar.h = payParam.getValueFromExtra("payTicket");
        cVar.j = h.g(payParam.getValueFromExtra("cycle_query"));
        String valueFromExtra = payParam.getValueFromExtra("poll_scene");
        String payDecisionStrategyScene = payParam.getPayDecisionStrategyScene();
        if (payParam.isFirstTimePay()) {
            valueFromExtra = payDecisionStrategyScene;
        }
        cVar.l = valueFromExtra;
        if (!TextUtils.isEmpty(cVar.l) || h.g(payParam.getValueFromExtra("wx_credit_sign_failed_to_pay")) || h.g(payParam.getValueFromExtra("distribute_to_normal_pay")) || h.g(payParam.getValueFromExtra("sign_confirm_failed"))) {
            cVar.i = h.g(payParam.getValueFromExtra("forbid_pappay"));
        }
        cVar.k = payParam.getValueFromExtra("promotion_info");
        cVar.m = payParam.getValueFromExtra("sign_confirm_check");
        cVar.n = payParam.popValueFromExtra("silence_sign_alipay_credit");
    }
}
