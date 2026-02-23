package com.xunmeng.pinduoduo.pay_ui.unipayment.dialog;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.pay_core.common.PayMethod;
import com.xunmeng.pinduoduo.pay_core.entity.HuabeiInstallment;
import com.xunmeng.pinduoduo.pay_core.entity.creditcard.CreditCardInstallment;
import com.xunmeng.pinduoduo.pay_core.entity.creditcard.a;
import com.xunmeng.pinduoduo.pay_core.entity.heytap.HeyTapInstallment;
import com.xunmeng.pinduoduo.pay_core.entity.pay.ChannelExtraDataVO;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayMethodInfo;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class e implements com.xunmeng.pinduoduo.pay_core.unipayment.c.a {
    public static com.android.efix.a b;

    public static com.xunmeng.pinduoduo.pay_core.unipayment.item.d d(PayChannel payChannel, PayMethod payMethod) {
        List<HeyTapInstallment> list = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{payChannel, payMethod}, null, b, true, 22563);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.pay_core.unipayment.item.d) c.b;
        }
        com.xunmeng.pinduoduo.pay_ui.unipayment.item.c cVar = new com.xunmeng.pinduoduo.pay_ui.unipayment.item.c(payMethod.type, payMethod.method, payChannel.expanding);
        ChannelExtraDataVO channelExtraDataVO = payChannel.channelExtraDataVO;
        if (channelExtraDataVO != null && channelExtraDataVO.heyTapInstallmentExtraDataVo != null) {
            list = channelExtraDataVO.heyTapInstallmentExtraDataVo.installmentVoList;
            if (!channelExtraDataVO.heyTapInstallmentExtraDataVo.allowModify) {
                cVar.H();
            }
        }
        CollectionUtils.removeNull(list);
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator V = l.V(list);
            while (V.hasNext()) {
                arrayList.add(com.xunmeng.pinduoduo.pay_ui.unipayment.item.c.A((HeyTapInstallment) V.next()));
            }
            cVar.R(arrayList);
            if (cVar.M == null) {
                cVar.T(0);
            }
        }
        return cVar;
    }

    public static com.xunmeng.pinduoduo.pay_core.unipayment.item.d e(PayChannel payChannel, PayMethod payMethod, List<HuabeiInstallment> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{payChannel, payMethod, list}, null, b, true, 22566);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.pay_core.unipayment.item.d) c.b;
        }
        com.xunmeng.pinduoduo.pay_ui.unipayment.item.d dVar = new com.xunmeng.pinduoduo.pay_ui.unipayment.item.d(payMethod.type, payMethod.method, payChannel.expanding);
        CollectionUtils.removeNull(list);
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator V = l.V(list);
            while (V.hasNext()) {
                HuabeiInstallment huabeiInstallment = (HuabeiInstallment) V.next();
                arrayList.add(com.xunmeng.pinduoduo.pay_ui.unipayment.item.d.A(huabeiInstallment));
                if (huabeiInstallment.selected) {
                    dVar.H();
                }
            }
            dVar.R(arrayList);
            if (dVar.M == null) {
                dVar.T(0);
            }
        }
        return dVar;
    }

    public static com.xunmeng.pinduoduo.pay_core.unipayment.item.d f(PayChannel payChannel, PayMethod payMethod, com.xunmeng.pinduoduo.pay_core.unipayment.a.a aVar) {
        a.C0768a c0768a;
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{payChannel, payMethod, aVar}, null, b, true, 22569);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.pay_core.unipayment.item.d) c.b;
        }
        com.xunmeng.pinduoduo.pay_ui.unipayment.item.a aVar2 = new com.xunmeng.pinduoduo.pay_ui.unipayment.item.a(payMethod.type, payMethod.method, payChannel.expanding);
        ChannelExtraDataVO channelExtraDataVO = payChannel.channelExtraDataVO;
        if (channelExtraDataVO != null) {
            aVar2.F = channelExtraDataVO.creditCardInstallmentVo;
        }
        if (aVar != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074lF", "0");
            if (aVar.b() != null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074mc", "0");
                aVar2.F = aVar.b();
            }
            aVar2.G = aVar.d();
            aVar2.E = aVar.c();
            if (aVar.a()) {
                aVar2.H();
            }
        }
        com.xunmeng.pinduoduo.pay_core.entity.creditcard.a aVar3 = aVar2.F;
        if (aVar3 != null && (c0768a = aVar3.c) != null) {
            ArrayList arrayList = new ArrayList();
            if (c0768a.i != null) {
                Iterator V = l.V(c0768a.i);
                while (V.hasNext()) {
                    CreditCardInstallment creditCardInstallment = (CreditCardInstallment) V.next();
                    if (creditCardInstallment != null) {
                        arrayList.add(com.xunmeng.pinduoduo.pay_ui.unipayment.item.a.K(creditCardInstallment));
                    }
                }
            }
            aVar2.R(arrayList);
            if (c0768a.h) {
                aVar2.A = true;
            } else if (!c0768a.g && !aVar2.P) {
                aVar2.H();
            }
            if (c0768a.f18899a) {
                aVar2.B = c0768a.b;
                aVar2.D = false;
            } else {
                if (!TextUtils.isEmpty(c0768a.e)) {
                    str = ImString.getString(R.string.app_pay_credit_bank_card_desc, c0768a.c, c0768a.e);
                } else {
                    str = c0768a.c;
                }
                aVar2.B = str;
                aVar2.C = c0768a.f;
                aVar2.D = true;
            }
        }
        return aVar2;
    }

    public static com.xunmeng.pinduoduo.pay_core.unipayment.b.b g(com.xunmeng.pinduoduo.pay_core.unipayment.c cVar, List<com.xunmeng.pinduoduo.pay_core.unipayment.item.d> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{cVar, list}, null, b, true, 22570);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.pay_core.unipayment.b.b) c.b;
        }
        com.xunmeng.pinduoduo.pay_core.unipayment.b.b bVar = new com.xunmeng.pinduoduo.pay_core.unipayment.b.b();
        if (cVar.e.has("selected_payment_type")) {
            bVar.l(list, Integer.valueOf(cVar.e.optInt("selected_payment_type")));
        } else {
            bVar.k(list);
        }
        return bVar;
    }

    public static com.xunmeng.pinduoduo.pay_core.unipayment.b.b h(com.xunmeng.pinduoduo.pay_core.unipayment.c cVar, List<com.xunmeng.pinduoduo.pay_core.unipayment.item.d> list, com.xunmeng.pinduoduo.pay_core.unipayment.b.b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{cVar, list, bVar}, null, b, true, 22572);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.pay_core.unipayment.b.b) c.b;
        }
        if (cVar.B()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074mO", "0");
            return g(cVar, list);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074ns", "0");
        if (com.xunmeng.pinduoduo.app_pay.a.S()) {
            l(list, bVar.d(), cVar);
        }
        bVar.m(list);
        return bVar;
    }

    private static void l(List<com.xunmeng.pinduoduo.pay_core.unipayment.item.d> list, List<com.xunmeng.pinduoduo.pay_core.unipayment.item.d> list2, com.xunmeng.pinduoduo.pay_core.unipayment.c cVar) {
        PayMethodInfo payMethodInfo;
        if (com.android.efix.d.c(new Object[]{list, list2, cVar}, null, b, true, 22580).f1422a || (payMethodInfo = cVar.b) == null) {
            return;
        }
        List<String> toastContents = payMethodInfo.getToastContents();
        if (toastContents != null && !toastContents.isEmpty() && !TextUtils.isEmpty((CharSequence) l.y(toastContents, 0))) {
            return;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            if (((com.xunmeng.pinduoduo.pay_core.unipayment.item.d) V.next()).z(14)) {
                return;
            }
        }
        Iterator V2 = l.V(list2);
        while (V2.hasNext()) {
            if (((com.xunmeng.pinduoduo.pay_core.unipayment.item.d) V2.next()).z(14)) {
                payMethodInfo.setToastContents(Collections.singletonList(ImString.getString((int) R.string.app_pay_credit_installments_method_invalid_after_bind_toast)));
                return;
            }
        }
    }

    public static List<com.xunmeng.pinduoduo.pay_core.unipayment.item.d> c(List<PayChannel> list, List<HuabeiInstallment> list2, com.xunmeng.pinduoduo.pay_core.unipayment.c cVar) {
        com.xunmeng.pinduoduo.pay_core.unipayment.item.d dVar;
        boolean z;
        List<com.xunmeng.pinduoduo.pay_core.entity.pay.a> list3;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, list2, cVar}, null, b, true, 22558);
        if (c.f1422a) {
            return (List) c.b;
        }
        CollectionUtils.removeNull(list);
        LinkedList linkedList = new LinkedList();
        if (list != null && !list.isEmpty()) {
            List<Integer> h = com.xunmeng.pinduoduo.app_pay.b.h();
            Iterator V = l.V(list);
            while (V.hasNext()) {
                PayChannel payChannel = (PayChannel) V.next();
                int a2 = com.xunmeng.pinduoduo.pay_core.common.a.a(payChannel.appId);
                PayMethod a3 = com.xunmeng.pinduoduo.pay_core.common.e.a(a2);
                if (a3 == null) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00074iZ\u0005\u0007%s", "0", Integer.valueOf(a2));
                } else {
                    if (7 == a2) {
                        dVar = e(payChannel, a3, list2);
                    } else if (14 == a2) {
                        dVar = f(payChannel, a3, cVar.f);
                    } else if (15 == a2) {
                        dVar = d(payChannel, a3);
                    } else if (10 == a2) {
                        dVar = new com.xunmeng.pinduoduo.pay_ui.unipayment.item.b(a2, a3.method, cVar.j, payChannel.channelExtraDataVO);
                    } else {
                        dVar = new com.xunmeng.pinduoduo.pay_core.unipayment.item.d(a2, a3.method);
                    }
                    if (payChannel.payContent != null) {
                        if (!TextUtils.isEmpty(payChannel.payContent.content)) {
                            dVar.d = payChannel.payContent.content;
                        }
                        if (!TextUtils.isEmpty(payChannel.payContent.icon) && (h == null || !h.contains(Integer.valueOf(dVar.b)))) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00074jz\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(a2), payChannel.payContent.icon);
                            dVar.g = payChannel.payContent.icon;
                        }
                        if (payChannel.payContent.cssVO != null) {
                            dVar.l = payChannel.payContent.cssVO.b;
                        }
                    }
                    if (TextUtils.isEmpty(dVar.g)) {
                        dVar.g = com.xunmeng.pinduoduo.pay_core.d.a(a2);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074ka\u0005\u0007%s", "0", dVar.g);
                    }
                    if (payChannel.subPayContent != null) {
                        if (!TextUtils.isEmpty(payChannel.subPayContent.content)) {
                            dVar.e = payChannel.subPayContent.content;
                        }
                        if (payChannel.subPayContent.cssVO != null) {
                            dVar.m = payChannel.subPayContent.cssVO.b;
                        }
                    }
                    dVar.h = payChannel.enable;
                    dVar.i = !payChannel.display;
                    if (payChannel.enable && payChannel.defaultSelected) {
                        z = true;
                    } else {
                        z = false;
                    }
                    dVar.k = z;
                    dVar.n = i(payChannel);
                    dVar.o = j(payChannel);
                    dVar.p = k(payChannel);
                    dVar.q = com.xunmeng.pinduoduo.pay_ui.unipayment.b.b.b(payChannel);
                    if (payChannel.displayPayContent != null) {
                        list3 = payChannel.displayPayContent.listButtonText;
                    } else {
                        list3 = null;
                    }
                    dVar.t = list3;
                    if (payChannel.additional != null) {
                        if (a2 == 12) {
                            dVar.r = payChannel.additional.payscoreSignStatus;
                        } else if (a2 == 17) {
                            dVar.s = payChannel.additional.alipayCreditSignStatus;
                        }
                    }
                    if (com.xunmeng.pinduoduo.app_pay.a.I() && payChannel.disableContent != null) {
                        dVar.f = payChannel.disableContent.content;
                    }
                    if (dVar.w()) {
                        Logger.logD(com.pushsdk.a.d, "\u0005\u00074kJ\u0005\u0007%s", "0", Integer.valueOf(dVar.b));
                        linkedList.add(dVar);
                    } else {
                        Logger.logW(com.pushsdk.a.d, "\u0005\u00074lg\u0005\u0007%s", "0", Integer.valueOf(dVar.b));
                    }
                }
            }
            return linkedList;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00074iq", "0");
        return linkedList;
    }

    private static int i(PayChannel payChannel) {
        PayChannel.Additional additional = payChannel.additional;
        if (additional == null) {
            return 0;
        }
        return additional.toastStressOnFreePay;
    }

    private static int j(PayChannel payChannel) {
        PayChannel.Additional additional = payChannel.additional;
        if (additional == null) {
            return 0;
        }
        return additional.payCancelDecisionFlag;
    }

    private static String k(PayChannel payChannel) {
        PayChannel.Additional additional = payChannel.additional;
        if (additional == null) {
            return null;
        }
        return additional.payDecisionStrategyScene;
    }
}
