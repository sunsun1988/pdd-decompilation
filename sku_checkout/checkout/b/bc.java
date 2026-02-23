package com.xunmeng.pinduoduo.sku_checkout.checkout.b;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.checkout_core.data.pay.PayChannel;
import com.xunmeng.pinduoduo.checkout_core.data.pay.PayGroupStatus;
import com.xunmeng.pinduoduo.checkout_core.data.pay.d;
import com.xunmeng.pinduoduo.entity.Coupon;
import com.xunmeng.pinduoduo.entity.order.OrderResponse;
import com.xunmeng.pinduoduo.pay_core.common.PayMethod;
import com.xunmeng.pinduoduo.pay_core.entity.HuabeiInstallment;
import com.xunmeng.pinduoduo.pay_core.entity.heytap.HeyTapInstallment;
import com.xunmeng.pinduoduo.pay_core.entity.heytap.HeyTapInstallmentExtraDataVo;
import com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService;
import com.xunmeng.pinduoduo.pay_core.unipayment.item.InstallmentItemInfo;
import com.xunmeng.pinduoduo.sku.view.RichCheckView;
import com.xunmeng.pinduoduo.sku_service.entity.PayButtonContent;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bc {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21108a;

    public static com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.a A(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        d.b bVar2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21108a, true, 12665);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.a) c.b;
        }
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b v = v(bVar, 14);
        if (v == null) {
            return null;
        }
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.a aVar = new com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.a();
        com.xunmeng.pinduoduo.checkout_core.data.pay.d dVar = (com.xunmeng.pinduoduo.checkout_core.data.pay.d) v.b.getExtra("pay_method_credit_card");
        if (dVar != null && (bVar2 = dVar.c) != null) {
            aVar.f13213a = bVar2.d;
        }
        return aVar;
    }

    public static String B(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21108a, true, 12666);
        if (c.f1422a) {
            return (String) c.b;
        }
        return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(br.f21124a).h(bs.f21125a).h(bt.f21126a).j(null);
    }

    public static com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b C(List<com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b> list, int i) {
        PayChannel payChannel;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, new Integer(i)}, null, f21108a, true, 12667);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b) c.b;
        }
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar = (com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b) V.next();
                if (bVar != null && (payChannel = bVar.f13214a) != null && com.xunmeng.pinduoduo.aop_defensor.l.R(String.valueOf(i), payChannel.getAppId())) {
                    return bVar;
                }
            }
        }
        return null;
    }

    public static com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b D(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, int i) {
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar, new Integer(i)}, null, f21108a, true, 12668);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b) c.b;
        }
        if (bVar == null || (cVar = bVar.s) == null || cVar.g() == null) {
            return null;
        }
        return C(cVar.g(), i);
    }

    public static void E(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, String str, String str2, String str3) {
        String str4;
        if (com.android.efix.d.c(new Object[]{bVar, str, str2, str3}, null, f21108a, true, 12669).f1422a) {
            return;
        }
        IPaymentService iPaymentService = (IPaymentService) Router.build(IPaymentService.NAME).getModuleService(IPaymentService.class);
        com.xunmeng.pinduoduo.pay_core.entity.a.a aVar = new com.xunmeng.pinduoduo.pay_core.entity.a.a();
        aVar.f18897a = str;
        aVar.b = str2;
        aVar.c = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar.m).h(bu.f21127a).h(bv.f21128a).j(com.pushsdk.a.d);
        OrderResponse orderResponse = bVar.o;
        if (orderResponse != null) {
            str4 = orderResponse.order_sn;
        } else {
            str4 = com.pushsdk.a.d;
        }
        aVar.d = str4;
        aVar.e = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar.ax()).h(bw.f21129a).h(bx.f21130a).j(com.pushsdk.a.d);
        aVar.f = str3;
        iPaymentService.trackPayEvent(aVar);
    }

    public static List<PayButtonContent> F(d.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21108a, true, 23081);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (com.xunmeng.pinduoduo.checkout_core.a.b.n()) {
            return (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(by.f21131a).j(null);
        }
        ArrayList arrayList = new ArrayList();
        PayButtonContent payButtonContent = (PayButtonContent) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(bz.f21132a).g(cb.f21135a).h(cc.f21136a).j(null);
        if (payButtonContent == null) {
            return null;
        }
        arrayList.add(payButtonContent);
        return arrayList;
    }

    public static void G(RichCheckView richCheckView, com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar, List<PayButtonContent> list, List<PayButtonContent> list2, boolean z) {
        List<PayButtonContent> list3;
        List<PayButtonContent> list4 = null;
        if (com.android.efix.d.c(new Object[]{richCheckView, bVar, list, list2, new Byte(z ? (byte) 1 : (byte) 0)}, null, f21108a, true, 23082).f1422a || richCheckView == null) {
            return;
        }
        if (bVar != null) {
            if (bVar.b.type == 14) {
                d.a aVar = (d.a) bVar.b.getExtra("key_selected_installment");
                List<PayButtonContent> F = F(aVar);
                SpannableStringBuilder f = com.xunmeng.pinduoduo.sku.n.v.f(ar(F), -1, richCheckView.getMainContentTv(), true, false);
                if (com.xunmeng.pinduoduo.sku_checkout.i.a.aC() && list != null && !bVar.k) {
                    list3 = list;
                } else {
                    list3 = null;
                }
                if (com.xunmeng.pinduoduo.sku_checkout.i.a.bG() && list2 != null && !bVar.k) {
                    list4 = list2;
                }
                if (aVar != null && F != null && f.length() > 0) {
                    richCheckView.b(true, f, list3, list4, z);
                    return;
                } else {
                    richCheckView.b(true, aq(richCheckView.getMainContentTv(), bVar), list3, list4, z);
                    return;
                }
            }
            richCheckView.b(true, aq(richCheckView.getMainContentTv(), bVar), list, list2, z);
            return;
        }
        richCheckView.b(true, ImString.getString((int) R.string.app_sku_checkout_bottom_default_tip), null, null, z);
    }

    public static void H(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, boolean z) {
        com.xunmeng.pinduoduo.checkout_core.data.pay.j jVar;
        if (!com.android.efix.d.c(new Object[]{bVar, new Byte(z ? (byte) 1 : (byte) 0)}, null, f21108a, true, 12674).f1422a && (jVar = (com.xunmeng.pinduoduo.checkout_core.data.pay.j) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(cd.f21137a).h(ce.f21138a).j(null)) != null) {
            jVar.e = z;
        }
    }

    public static String I(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar, aVar}, null, f21108a, true, 12675);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (bVar != null && aVar != null) {
            PayChannel J = J(com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aB(bVar.m), 45001);
            PayChannel J2 = J(com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aB(aVar), 45001);
            if (J != null && J2 == null && as(bVar)) {
                return ImString.getString((int) R.string.app_sku_checkout_pay_channel_unenable);
            }
        }
        return null;
    }

    public static PayChannel J(List<PayChannel> list, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, new Integer(i)}, null, f21108a, true, 12677);
        if (c.f1422a) {
            return (PayChannel) c.b;
        }
        if (list == null) {
            return null;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            PayChannel payChannel = (PayChannel) V.next();
            if (com.xunmeng.pinduoduo.basekit.commonutil.b.e(payChannel.getAppId(), 0) == i) {
                return payChannel;
            }
        }
        return null;
    }

    public static String K(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21108a, true, 12679);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (bVar == null) {
            return null;
        }
        return bVar.aw("system_language", com.pushsdk.a.d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ PayButtonContent O(List list) {
        return (PayButtonContent) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
    }

    private static List<com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b> V(PayGroupStatus payGroupStatus, List<com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b> list) {
        List<com.xunmeng.pinduoduo.checkout_core.data.pay.i> channels;
        PayChannel payChannel;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{payGroupStatus, list}, null, f21108a, true, 12621);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (payGroupStatus == null || list == null || (channels = payGroupStatus.getChannels()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(channels);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.checkout_core.data.pay.i iVar = (com.xunmeng.pinduoduo.checkout_core.data.pay.i) V.next();
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V2.hasNext()) {
                com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar = (com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b) V2.next();
                if (iVar != null && bVar != null && (payChannel = bVar.f13214a) != null && TextUtils.equals(iVar.f13201a, payChannel.getChannel())) {
                    bVar.b.isSelected = iVar.b;
                    bVar.j = iVar.c;
                    arrayList.add(bVar);
                }
            }
        }
        return arrayList;
    }

    private static com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.b W(PayGroupStatus payGroupStatus, com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{payGroupStatus, aVar}, null, f21108a, true, 12624);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.b) c.b;
        }
        if (payGroupStatus != null && aVar != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(aVar.c());
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.b bVar = (com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.b) V.next();
                if (bVar != null && bVar.f21443a.getChannelGroupType() == payGroupStatus.getChannelGroupType()) {
                    return bVar;
                }
            }
        }
        return null;
    }

    private static boolean X(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar, List<com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar, list}, null, f21108a, true, 12625);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (list != null && !list.isEmpty() && bVar != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar2 = (com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b) V.next();
                if (bVar2 != null && PayMethod.isAlternativeType(bVar.b.type, bVar2.b.type) && !bVar2.b.isBanned) {
                    return true;
                }
            }
        }
        return false;
    }

    private static void Y(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar, List<com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b> list) {
        List<com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b> g;
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar2;
        if (com.android.efix.d.c(new Object[]{bVar, cVar, list}, null, f21108a, true, 12626).f1422a) {
            return;
        }
        if (bVar != null && cVar != null && (g = cVar.g()) != null && list != null) {
            com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar3 = cVar.b;
            boolean cc2 = com.xunmeng.pinduoduo.sku_checkout.i.a.cc();
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar4 = (com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b) V.next();
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(g);
                while (true) {
                    if (V2.hasNext()) {
                        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar5 = (com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b) V2.next();
                        if (bVar5 != null && bVar4 != null && PayMethod.isAlternativeType(bVar4.b.type, bVar5.b.type)) {
                            if (cc2 && PayMethod.isAlternativeType(bVar5.b.type, 7)) {
                                bVar4.b.putExtra("installment", af((HuabeiInstallment) bVar5.b.getExtra("installment"), (List) bVar4.b.getExtra("pay_method_huabei_installment")));
                            }
                            if (PayMethod.isAlternativeType(bVar5.b.type, 14)) {
                                bVar4.b.putExtra("key_selected_installment", ag((d.a) bVar5.b.getExtra("key_selected_installment"), (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.checkout_core.data.pay.d) bVar4.b.getExtra("pay_method_credit_card")).h(bd.f21110a).h(be.f21111a).j(null)));
                            }
                            if (PayMethod.isAlternativeType(bVar5.b.type, 15)) {
                                bVar4.b.putExtra("key_selected_huan_tai_installment", aj((InstallmentItemInfo) bVar5.b.getExtra("key_selected_huan_tai_installment"), (List) bVar4.b.getExtra("pay_method_huan_tai")));
                            }
                            bVar4.s = bVar5.s;
                            bVar4.i = bVar4.i;
                            if (bVar3 != null && PayMethod.isAlternativeType(bVar3.b.type, bVar4.b.type)) {
                                cVar.b = bVar4;
                                cVar.f13215a = bVar4.b;
                                bVar.ay(bVar4);
                            }
                            bVar2 = bVar4;
                        }
                    } else {
                        bVar2 = null;
                        break;
                    }
                }
                if (bVar2 != null) {
                    arrayList.add(bVar2);
                } else {
                    arrayList.add(bVar4);
                }
            }
            cVar.h(arrayList);
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074WG", "0");
    }

    private static void Z(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar2) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.a aVar;
        if (!com.android.efix.d.c(new Object[]{bVar, bVar2}, null, f21108a, true, 12628).f1422a && (aVar = bVar.t) != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(aVar.c());
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.b bVar3 = (com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.b) V.next();
                if (aa(bVar3.f21443a, bVar2.f13214a) != null) {
                    com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar = bVar3.b;
                    cVar.b = bVar2;
                    cVar.f13215a = bVar2.b;
                    aVar.f21442a = bVar3.f21443a.getChannelGroupType();
                    return;
                }
            }
        }
    }

    private static com.xunmeng.pinduoduo.checkout_core.data.pay.i aa(PayGroupStatus payGroupStatus, PayChannel payChannel) {
        List<com.xunmeng.pinduoduo.checkout_core.data.pay.i> channels;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{payGroupStatus, payChannel}, null, f21108a, true, 23052);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.checkout_core.data.pay.i) c.b;
        }
        if (payGroupStatus != null && (channels = payGroupStatus.getChannels()) != null && payChannel != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(channels);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.checkout_core.data.pay.i iVar = (com.xunmeng.pinduoduo.checkout_core.data.pay.i) V.next();
                if (iVar != null && TextUtils.equals(iVar.f13201a, payChannel.getChannel())) {
                    return iVar;
                }
            }
        }
        return null;
    }

    private static com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b ab(PayChannel payChannel, com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        PayMethod ak;
        com.xunmeng.pinduoduo.checkout_core.data.b.a an;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{payChannel, aVar}, null, f21108a, true, 12642);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b) c.b;
        }
        switch (com.xunmeng.pinduoduo.basekit.commonutil.b.e(payChannel.getAppId(), 0)) {
            case -1:
                ak = ak(6, payChannel);
                an = null;
                break;
            case 4:
            case TDnsSourceType.kDSourceWhite /* 32 */:
                ak = ak(2, payChannel);
                an = null;
                break;
            case 6:
            case 34:
            case 35:
            case Coupon.MALL_LIKE_COUPON /* 36 */:
                ak = ak(5, payChannel);
                an = null;
                break;
            case 12:
                ak = ak(3, payChannel);
                an = null;
                break;
            case 52:
            case 1008:
                PayMethod al = al(payChannel, an(aVar));
                an = an(aVar);
                ak = al;
                break;
            case 97:
                ak = ak(10, payChannel);
                an = null;
                break;
            case 115:
            case 122:
                ak = ak(12, payChannel);
                an = null;
                break;
            case 135:
                ak = ak(13, payChannel);
                an = null;
                break;
            case 322:
                ak = ak(11, payChannel);
                an = null;
                break;
            case 36001:
                ak = ak(17, payChannel);
                an = null;
                break;
            case 42001:
                ak = ak(9, payChannel);
                an = null;
                break;
            case 45001:
                ak = ac(payChannel);
                an = null;
                break;
            case 56001:
                ak = ah(payChannel);
                an = null;
                break;
            default:
                ak = null;
                an = null;
                break;
        }
        if (ak == null) {
            return null;
        }
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar = new com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b(ak, payChannel);
        bVar.q = an;
        return bVar;
    }

    private static PayMethod ac(PayChannel payChannel) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{payChannel}, null, f21108a, true, 12643);
        if (c.f1422a) {
            return (PayMethod) c.b;
        }
        PayMethod ak = ak(14, payChannel);
        com.xunmeng.pinduoduo.checkout_core.data.pay.d creditInstallmentExtraDataVo = payChannel.getCreditInstallmentExtraDataVo();
        if (creditInstallmentExtraDataVo != null) {
            ad(ak, creditInstallmentExtraDataVo);
        }
        return ak;
    }

    private static void ad(PayMethod payMethod, com.xunmeng.pinduoduo.checkout_core.data.pay.d dVar) {
        if (com.android.efix.d.c(new Object[]{payMethod, dVar}, null, f21108a, true, 23060).f1422a) {
            return;
        }
        payMethod.putExtra("pay_method_credit_card", dVar);
        d.b bVar = dVar.c;
        if (bVar != null) {
            ae(payMethod, bVar);
        }
    }

    private static void ae(PayMethod payMethod, d.b bVar) {
        List<d.a> i;
        boolean z = true;
        Object obj = null;
        if (!com.android.efix.d.c(new Object[]{payMethod, bVar}, null, f21108a, true, 23066).f1422a && (i = bVar.i()) != null && !i.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(i);
            while (V.hasNext()) {
                d.a aVar = (d.a) V.next();
                if (aVar != null && obj == null && aVar.d) {
                    obj = aVar;
                }
            }
            if (((d.a) payMethod.getExtra("key_selected_installment")) == null) {
                payMethod.putExtra("key_selected_installment", obj);
                return;
            }
            d.a aVar2 = (d.a) payMethod.getExtra("key_selected_installment");
            if (aVar2 != null) {
                for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(i); i2++) {
                    d.a aVar3 = (d.a) com.xunmeng.pinduoduo.aop_defensor.l.y(i, i2);
                    if (aVar2.equals(aVar3) || aVar2.f13194a == aVar3.f13194a) {
                        payMethod.putExtra("key_selected_installment", aVar3);
                        break;
                    }
                }
                z = false;
                if (!z) {
                    payMethod.putExtra("key_selected_installment", com.xunmeng.pinduoduo.aop_defensor.l.y(i, 0));
                }
            }
        }
    }

    private static HuabeiInstallment af(HuabeiInstallment huabeiInstallment, List<HuabeiInstallment> list) {
        HuabeiInstallment huabeiInstallment2 = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{huabeiInstallment, list}, null, f21108a, true, 12646);
        if (c.f1422a) {
            return (HuabeiInstallment) c.b;
        }
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                HuabeiInstallment huabeiInstallment3 = (HuabeiInstallment) V.next();
                if (huabeiInstallment2 == null && huabeiInstallment3.selected) {
                    huabeiInstallment2 = huabeiInstallment3;
                }
                if (huabeiInstallment != null && huabeiInstallment.term == huabeiInstallment3.term) {
                    return huabeiInstallment;
                }
            }
            if (huabeiInstallment2 == null) {
                return (HuabeiInstallment) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
            }
            return huabeiInstallment2;
        }
        return huabeiInstallment;
    }

    private static d.a ag(d.a aVar, List<d.a> list) {
        d.a aVar2 = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar, list}, null, f21108a, true, 23068);
        if (c.f1422a) {
            return (d.a) c.b;
        }
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                d.a aVar3 = (d.a) V.next();
                if (aVar3 != null) {
                    if (aVar2 == null && aVar3.d) {
                        aVar2 = aVar3;
                    }
                    if (aVar != null && aVar.f13194a == aVar3.f13194a) {
                        return aVar3;
                    }
                }
            }
            return aVar2;
        }
        return aVar;
    }

    private static PayMethod ah(PayChannel payChannel) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{payChannel}, null, f21108a, true, 12648);
        if (c.f1422a) {
            return (PayMethod) c.b;
        }
        PayMethod ak = ak(15, payChannel);
        HeyTapInstallmentExtraDataVo heyTapInstallmentExtraDataVo = payChannel.getHeyTapInstallmentExtraDataVo();
        if (heyTapInstallmentExtraDataVo != null) {
            ai(ak, heyTapInstallmentExtraDataVo);
        }
        return ak;
    }

    private static void ai(PayMethod payMethod, HeyTapInstallmentExtraDataVo heyTapInstallmentExtraDataVo) {
        List<HeyTapInstallment> list;
        boolean z = true;
        Object obj = null;
        if (!com.android.efix.d.c(new Object[]{payMethod, heyTapInstallmentExtraDataVo}, null, f21108a, true, 12649).f1422a && (list = heyTapInstallmentExtraDataVo.installmentVoList) != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                HeyTapInstallment heyTapInstallment = (HeyTapInstallment) V.next();
                if (heyTapInstallment != null) {
                    InstallmentItemInfo installmentItemInfo = new InstallmentItemInfo();
                    installmentItemInfo.term = heyTapInstallment.installmentNum;
                    installmentItemInfo.descriptionContentOrigin = heyTapInstallment.installmentNum + "期" + heyTapInstallment.serviceAmountContent;
                    installmentItemInfo.descriptionContentSmall = heyTapInstallment.installmentNum + "期\n" + heyTapInstallment.serviceAmountContent;
                    installmentItemInfo.costContent = "¥" + heyTapInstallment.payAmountPerInstallment + "/期";
                    installmentItemInfo.selected = heyTapInstallment.selected;
                    arrayList.add(installmentItemInfo);
                    if (obj == null && heyTapInstallment.selected) {
                        obj = installmentItemInfo;
                    }
                }
            }
            payMethod.putExtra("pay_method_huan_tai", arrayList);
            if (((InstallmentItemInfo) payMethod.getExtra("key_selected_huan_tai_installment")) == null) {
                payMethod.putExtra("key_selected_huan_tai_installment", obj);
                return;
            }
            InstallmentItemInfo installmentItemInfo2 = (InstallmentItemInfo) payMethod.getExtra("key_selected_huan_tai_installment");
            if (installmentItemInfo2 != null) {
                for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList); i++) {
                    InstallmentItemInfo installmentItemInfo3 = (InstallmentItemInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, i);
                    if (installmentItemInfo2.equals(installmentItemInfo3) || installmentItemInfo2.term == installmentItemInfo3.term) {
                        payMethod.putExtra("key_selected_huan_tai_installment", installmentItemInfo3);
                        break;
                    }
                }
                z = false;
                if (!z) {
                    payMethod.putExtra("key_selected_huan_tai_installment", com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, 0));
                }
            }
        }
    }

    private static InstallmentItemInfo aj(InstallmentItemInfo installmentItemInfo, List<InstallmentItemInfo> list) {
        InstallmentItemInfo installmentItemInfo2 = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{installmentItemInfo, list}, null, f21108a, true, 12650);
        if (c.f1422a) {
            return (InstallmentItemInfo) c.b;
        }
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                InstallmentItemInfo installmentItemInfo3 = (InstallmentItemInfo) V.next();
                if (installmentItemInfo3 != null) {
                    if (installmentItemInfo2 == null && installmentItemInfo3.selected) {
                        installmentItemInfo2 = installmentItemInfo3;
                    }
                    if (installmentItemInfo != null && installmentItemInfo.term == installmentItemInfo3.term) {
                        return installmentItemInfo3;
                    }
                }
            }
            return installmentItemInfo2;
        }
        return installmentItemInfo;
    }

    private static PayMethod ak(int i, PayChannel payChannel) {
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), payChannel}, null, f21108a, true, 12651);
        if (c.f1422a) {
            return (PayMethod) c.b;
        }
        if (payChannel == null || TextUtils.isEmpty(payChannel.getAppId())) {
            return null;
        }
        PayChannel.a payContentVO = payChannel.getPayContentVO();
        String str2 = com.pushsdk.a.d;
        if (payContentVO != null) {
            str = payContentVO.f13188a;
        } else {
            str = com.pushsdk.a.d;
        }
        PayChannel.a paySubContentVO = payChannel.getPaySubContentVO();
        if (paySubContentVO != null) {
            str2 = paySubContentVO.f13188a;
        }
        PayMethod payMethod = new PayMethod(i, str, str2, 0, new int[0]);
        payMethod.putExtra("pay_method_app_id", payChannel.getAppId());
        payMethod.isFolded = !payChannel.isDisplay();
        payMethod.isBanned = !payChannel.isEnable();
        payMethod.isSelected = payChannel.isDefSelected();
        return payMethod;
    }

    private static PayMethod al(PayChannel payChannel, com.xunmeng.pinduoduo.checkout_core.data.b.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{payChannel, aVar}, null, f21108a, true, 12652);
        if (c.f1422a) {
            return (PayMethod) c.b;
        }
        PayMethod ak = ak(7, payChannel);
        if (ak == null) {
            return null;
        }
        if (aVar != null && aVar.c() != null) {
            am(ak, aVar);
        } else {
            ak.isHidden = true;
        }
        return ak;
    }

    private static void am(PayMethod payMethod, com.xunmeng.pinduoduo.checkout_core.data.b.a aVar) {
        HuabeiInstallment huabeiInstallment = null;
        if (com.android.efix.d.c(new Object[]{payMethod, aVar}, null, f21108a, true, 12653).f1422a) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<com.xunmeng.pinduoduo.checkout_core.data.b.b> c = aVar.c();
        if (c != null && !c.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(c);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.checkout_core.data.b.b bVar = (com.xunmeng.pinduoduo.checkout_core.data.b.b) V.next();
                if (bVar != null) {
                    HuabeiInstallment huabeiInstallment2 = new HuabeiInstallment();
                    huabeiInstallment2.term = bVar.f13176a;
                    huabeiInstallment2.rate = (int) bVar.c;
                    huabeiInstallment2.cost = bVar.d;
                    arrayList.add(huabeiInstallment2);
                    if (huabeiInstallment == null && bVar.e) {
                        huabeiInstallment = huabeiInstallment2;
                    }
                }
            }
            payMethod.putExtra("pay_method_huabei_installment", arrayList);
            if (huabeiInstallment == null && !arrayList.isEmpty()) {
                huabeiInstallment = (HuabeiInstallment) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, 0);
            } else {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074X8", "0");
            }
            payMethod.putExtra("installment", huabeiInstallment);
        }
    }

    private static com.xunmeng.pinduoduo.checkout_core.data.b.a an(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21108a, true, 12654);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.checkout_core.data.b.a) c.b;
        }
        List<com.xunmeng.pinduoduo.checkout_core.data.b.a> ai = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.ai(aVar);
        if (ai != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(ai);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.checkout_core.data.b.a aVar2 = (com.xunmeng.pinduoduo.checkout_core.data.b.a) V.next();
                if (aVar2 != null && aVar2.b == 1) {
                    return aVar2;
                }
            }
        }
        return null;
    }

    private static com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b ao(List<com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, null, f21108a, true, 12655);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b) c.b;
        }
        if (list == null || list.isEmpty()) {
            return null;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar = null;
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar2 = (com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b) V.next();
            if (bVar2 != null) {
                if (bVar == null) {
                    if (bVar2.b.isSelected) {
                        if (!bVar2.b.isBanned) {
                            bVar2.b.isFolded = false;
                            bVar = bVar2;
                        } else {
                            bVar2.b.isSelected = false;
                        }
                    }
                } else {
                    bVar2.b.isSelected = false;
                }
            }
        }
        if (bVar != null) {
            return bVar;
        }
        int b = com.xunmeng.pinduoduo.pay_core.a.b();
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar3 = null;
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar4 = null;
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar5 = null;
        while (V2.hasNext()) {
            com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar6 = (com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b) V2.next();
            if (bVar6 != null && bVar6.b != null && !bVar6.b.isHidden && !bVar6.b.isBanned) {
                if (PayMethod.isAlternativeType(bVar6.b.type, b)) {
                    bVar3 = bVar6;
                }
                if (2 == bVar6.b.type) {
                    bVar4 = bVar6;
                }
                if (bVar5 == null && !bVar6.b.isFolded) {
                    bVar5 = bVar6;
                }
            }
        }
        if (bVar3 != null) {
            bVar3.b.isFolded = false;
            bVar3.b.isSelected = true;
            return bVar3;
        } else if (bVar4 != null) {
            bVar4.b.isFolded = false;
            bVar4.b.isSelected = true;
            return bVar4;
        } else if (bVar5 == null) {
            return null;
        } else {
            bVar5.b.isFolded = false;
            bVar5.b.isSelected = true;
            return bVar5;
        }
    }

    private static CharSequence aq(TextView textView, com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{textView, bVar}, null, f21108a, true, 12672);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        PayChannel.c cVar = bVar.r;
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.aa() && cVar != null) {
            SpannableStringBuilder d = com.xunmeng.pinduoduo.sku.n.v.d(ar(cVar.a()), -1, textView);
            d.append((CharSequence) "\n");
            d.append((CharSequence) com.xunmeng.pinduoduo.sku.n.v.f(ar(cVar.b()), -1, textView, true, false));
            return d;
        }
        List<PayButtonContent> u = bVar.u();
        if (u == null) {
            return new SpannableStringBuilder("立即支付");
        }
        return com.xunmeng.pinduoduo.sku.n.v.f(ar(u), -1, textView, true, false);
    }

    private static List<PayButtonContent> ar(List<PayButtonContent> list) {
        PayButtonContent payButtonContent = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, null, f21108a, true, 12673);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.bM()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                PayButtonContent payButtonContent2 = (PayButtonContent) V.next();
                if (payButtonContent != null && !TextUtils.isEmpty(payButtonContent.getText()) && payButtonContent.getFontSize() > 0 && payButtonContent2 != null && !TextUtils.isEmpty(payButtonContent2.getText()) && payButtonContent2.getFontSize() == 14 && Pattern.compile(".[0-9]+").matcher(payButtonContent2.getText()).find()) {
                    payButtonContent2.setVerticalOffset(Math.max(ScreenUtil.dip2px((payButtonContent.getFontSize() - payButtonContent2.getFontSize()) - 2.0f) / 2, 0));
                }
                payButtonContent = payButtonContent2;
            }
        }
        return list;
    }

    private static boolean as(final com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21108a, true, 12676);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(bVar) { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.b.cf

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.sku_checkout.checkout.components.b f21139a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b ax;
                com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar2 = (com.xunmeng.pinduoduo.sku_checkout.checkout.components.b) obj;
                ax = this.f21139a.ax();
                return ax;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21139a = bVar;
            }
        }).h(cg.f21140a).h(ch.f21141a).j(false));
    }

    public static com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c b(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        PayMethod payMethod = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21108a, true, 12619);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c) c.b;
        }
        if (bVar == null) {
            return null;
        }
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar = new com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c();
        cVar.h(r(bVar.m));
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b ao = ao(cVar.g());
        cVar.b = ao;
        cVar.f = ap(bVar);
        if (ao != null) {
            payMethod = ao.b;
        }
        cVar.f13215a = payMethod;
        bVar.ay(ao);
        return cVar;
    }

    public static com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.a c(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        PayMethod payMethod;
        int i = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21108a, true, 12620);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.a) c.b;
        }
        List<PayGroupStatus> aw = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aw(bVar);
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar = bVar.s;
        if (aw == null || cVar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(aw);
        while (V.hasNext()) {
            PayGroupStatus payGroupStatus = (PayGroupStatus) V.next();
            if (payGroupStatus != null) {
                if (payGroupStatus.isDefaultSelected()) {
                    i = payGroupStatus.getChannelGroupType();
                }
                com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar2 = new com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c();
                cVar2.h(V(payGroupStatus, cVar.g()));
                com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b ao = ao(cVar2.g());
                cVar2.b = ao;
                cVar2.f = ap(bVar);
                if (ao != null) {
                    payMethod = ao.b;
                } else {
                    payMethod = null;
                }
                cVar2.f13215a = payMethod;
                if (payGroupStatus.isDefaultSelected()) {
                    bVar.ay(ao);
                }
                com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.b bVar2 = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.b(payGroupStatus, cVar2);
                bVar2.d(ao);
                arrayList.add(bVar2);
            }
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.a aVar = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.a(arrayList);
        aVar.f21442a = i;
        return aVar;
    }

    public static void d(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        PayMethod payMethod = null;
        if (com.android.efix.d.c(new Object[]{bVar, aVar}, null, f21108a, true, 12622).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar = bVar.s;
        if (cVar == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Wy", "0");
            return;
        }
        cVar.f = ap(bVar);
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b ax = bVar.ax();
        Y(bVar, cVar, r(aVar));
        if (!X(ax, cVar.g())) {
            com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b ao = ao(cVar.g());
            cVar.b = ao;
            if (ao != null) {
                payMethod = ao.b;
            }
            cVar.f13215a = payMethod;
            bVar.ay(ao);
        }
    }

    public static void e(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        PayMethod payMethod;
        PayMethod payMethod2;
        int i = 0;
        if (com.android.efix.d.c(new Object[]{bVar}, null, f21108a, true, 12623).f1422a) {
            return;
        }
        List<PayGroupStatus> aw = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aw(bVar);
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar = bVar.s;
        if (aw != null && cVar != null) {
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.a aVar = bVar.t;
            com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar2 = cVar.b;
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(aw);
            while (V.hasNext()) {
                PayGroupStatus payGroupStatus = (PayGroupStatus) V.next();
                if (payGroupStatus != null) {
                    com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.b W = W(payGroupStatus, aVar);
                    if (W == null) {
                        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar2 = new com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c();
                        cVar2.h(V(payGroupStatus, cVar.g()));
                        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b ao = ao(cVar2.g());
                        cVar2.b = ao;
                        cVar2.f = ap(bVar);
                        if (ao != null) {
                            payMethod2 = ao.b;
                        } else {
                            payMethod2 = null;
                        }
                        cVar2.f13215a = payMethod2;
                        W = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.b(payGroupStatus, cVar2);
                    } else {
                        W.f21443a = payGroupStatus;
                        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar3 = W.b;
                        Y(bVar, cVar3, V(payGroupStatus, cVar.g()));
                        cVar3.f = ap(bVar);
                        if (!X(W.c(), cVar3.g())) {
                            com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b ao2 = ao(cVar3.g());
                            cVar3.b = ao2;
                            if (ao2 != null) {
                                payMethod = ao2.b;
                            } else {
                                payMethod = null;
                            }
                            cVar3.f13215a = payMethod;
                            W.d(ao2);
                        }
                    }
                    if (i == 0 && X(bVar2, W.b.g())) {
                        i = payGroupStatus.getChannelGroupType();
                        W.d(bVar2);
                    }
                    arrayList.add(W);
                }
            }
            if (aVar == null) {
                aVar = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.a(arrayList);
                bVar.t = aVar;
            }
            aVar.b(arrayList);
            aVar.f21442a = i;
            return;
        }
        bVar.t = null;
    }

    public static void f(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar2) {
        PayMethod payMethod = null;
        if (com.android.efix.d.c(new Object[]{bVar, bVar2}, null, f21108a, true, 12627).f1422a || bVar == null) {
            return;
        }
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar = bVar.s;
        if (cVar != null) {
            cVar.b = bVar2;
            if (bVar2 != null) {
                payMethod = bVar2.b;
            }
            cVar.f13215a = payMethod;
        }
        Z(bVar, bVar2);
    }

    public static PayMethod g(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar;
        if (bVar == null || (cVar = bVar.s) == null) {
            return null;
        }
        return cVar.f13215a;
    }

    public static com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b h(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar;
        if (bVar == null || (cVar = bVar.s) == null) {
            return null;
        }
        return cVar.b;
    }

    public static com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b i(final com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, final String[] strArr) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar, strArr}, null, f21108a, true, 12630);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b) c.b;
        }
        final String[] strArr2 = new String[1];
        return (com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).g(bp.f21122a).h(ca.f21134a).h(ci.f21142a).h(cj.f21143a).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(strArr2) { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.b.ck

            /* renamed from: a  reason: collision with root package name */
            private final String[] f21144a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return bc.U(this.f21144a, (com.xunmeng.pinduoduo.checkout_core.data.pay.e) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21144a = strArr2;
            }
        }).h(cl.f21145a).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(bVar) { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.b.cm

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.sku_checkout.checkout.components.b f21146a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b t;
                t = bc.t(this.f21146a, (String) obj);
                return t;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21146a = bVar;
            }
        }).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(strArr, strArr2) { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.b.cn

            /* renamed from: a  reason: collision with root package name */
            private final String[] f21147a;
            private final String[] b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return bc.S(this.f21147a, this.b, (com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21147a = strArr;
                this.b = strArr2;
            }
        }).j(h(bVar));
    }

    public static String j(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21108a, true, 12632);
        if (c.f1422a) {
            return (String) c.b;
        }
        return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(bf.f21112a).h(bg.f21113a).h(bh.f21114a).j(m(bVar));
    }

    public static String k(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21108a, true, 12633);
        if (c.f1422a) {
            return (String) c.b;
        }
        return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(bi.f21115a).h(bj.f21116a).j(null);
    }

    public static void l(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, String str) {
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar2;
        if (!com.android.efix.d.c(new Object[]{bVar, str}, null, f21108a, true, 12634).f1422a && !TextUtils.isEmpty(str) && (bVar2 = (com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(bk.f21117a).h(bl.f21118a).j(null)) != null) {
            bVar2.o = true;
            bVar2.p = str;
        }
    }

    public static String m(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21108a, true, 12636);
        if (c.f1422a) {
            return (String) c.b;
        }
        PayMethod g = g(bVar);
        if (g == null) {
            return null;
        }
        return String.valueOf(com.xunmeng.pinduoduo.pay_core.a.a(g.type));
    }

    public static void n(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        PayMethod g;
        if (!com.android.efix.d.c(new Object[]{bVar}, null, f21108a, true, 12637).f1422a && (g = g(bVar)) != null && PayMethod.isAlternativeType(7, g.type)) {
            HuabeiInstallment huabeiInstallment = (HuabeiInstallment) g.getExtra("installment");
            com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar = bVar.s;
            if (cVar != null) {
                cVar.c = huabeiInstallment;
            }
        }
    }

    public static void o(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        PayMethod g;
        if (!com.android.efix.d.c(new Object[]{bVar}, null, f21108a, true, 12638).f1422a && (g = g(bVar)) != null && PayMethod.isAlternativeType(14, g.type)) {
            com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar = bVar.s;
            d.a aVar = (d.a) g.getExtra("key_selected_installment");
            if (cVar != null) {
                cVar.d = aVar;
            }
        }
    }

    public static void p(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        PayMethod g;
        if (!com.android.efix.d.c(new Object[]{bVar}, null, f21108a, true, 12639).f1422a && (g = g(bVar)) != null && PayMethod.isAlternativeType(15, g.type)) {
            com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar = bVar.s;
            InstallmentItemInfo installmentItemInfo = (InstallmentItemInfo) g.getExtra("key_selected_huan_tai_installment");
            if (cVar != null) {
                cVar.e = installmentItemInfo;
            }
        }
    }

    public static List<com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b> r(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.pay.j jVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21108a, true, 12640);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (aVar == null || (jVar = aVar.t) == null) {
            return null;
        }
        return s(jVar, aVar);
    }

    public static List<com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b> s(com.xunmeng.pinduoduo.checkout_core.data.pay.j jVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        List<PayChannel> h;
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b ab;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{jVar, aVar}, null, f21108a, true, 23057);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (jVar == null || (h = jVar.h()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(h);
        while (V.hasNext()) {
            PayChannel payChannel = (PayChannel) V.next();
            if (payChannel != null && !TextUtils.isEmpty(payChannel.getAppId()) && (ab = ab(payChannel, aVar)) != null) {
                arrayList.add(ab);
            }
        }
        return arrayList;
    }

    public static com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b t(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, String str) {
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar, str}, null, f21108a, true, 12659);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b) c.b;
        }
        if (bVar == null || (cVar = bVar.s) == null || cVar.g() == null) {
            return null;
        }
        return u(cVar.g(), str);
    }

    public static com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b u(List<com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b> list, String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, str}, null, f21108a, true, 12660);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b) c.b;
        }
        if (list == null) {
            return null;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar = (com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b) V.next();
            PayChannel payChannel = bVar.f13214a;
            if (payChannel != null && TextUtils.equals(str, payChannel.getChannel())) {
                return bVar;
            }
        }
        return null;
    }

    public static com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b v(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, int i) {
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar, new Integer(i)}, null, f21108a, true, 12661);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b) c.b;
        }
        if (bVar == null || (cVar = bVar.s) == null || cVar.g() == null) {
            return null;
        }
        return w(cVar.g(), i);
    }

    public static com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b w(List<com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b> list, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, new Integer(i)}, null, f21108a, true, 12662);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b) c.b;
        }
        if (list == null) {
            return null;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar = (com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b) V.next();
            if (bVar != null && PayMethod.isAlternativeType(bVar.b.type, i)) {
                return bVar;
            }
        }
        return null;
    }

    public static void x(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar2, boolean z) {
        if (com.android.efix.d.c(new Object[]{bVar, bVar2, new Byte(z ? (byte) 1 : (byte) 0)}, null, f21108a, true, 12663).f1422a) {
            return;
        }
        y(bVar, bVar2, z, null, true);
    }

    public static void y(final com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, final com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar2, boolean z, String str, boolean z2) {
        if (com.android.efix.d.c(new Object[]{bVar, bVar2, new Byte(z ? (byte) 1 : (byte) 0), str, new Byte(z2 ? (byte) 1 : (byte) 0)}, null, f21108a, true, 12664).f1422a) {
            return;
        }
        if (bVar != null && bVar2 != null) {
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar.r).h(bm.f21119a).h(bn.f21120a).j(0));
            String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar.r).h(bo.f21121a).j(null);
            String str3 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar2.f13214a).h(bq.f21123a).j(null);
            if (33 == b && TextUtils.equals(str2, str3)) {
                if (com.xunmeng.pinduoduo.sku_checkout.i.a.I()) {
                    if (z2) {
                        com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.b.a.c(co.f(bVar), new CMTCallback() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.b.bc.1

                            /* renamed from: a  reason: collision with root package name */
                            public static com.android.efix.a f21109a;

                            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                            public void onEndCall() {
                                if (com.android.efix.d.c(new Object[0], this, f21109a, false, 12631).f1422a) {
                                    return;
                                }
                                super.onEndCall();
                                com.xunmeng.pinduoduo.sku.e.a.e(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.this.d, bVar2, true, null, true);
                            }

                            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                            public void onResponseSuccess(int i, Object obj) {
                            }
                        });
                    }
                    com.xunmeng.pinduoduo.sku.e.a.e(bVar.d, bVar2, z, null, true);
                    return;
                }
                com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.b.a.b();
                com.xunmeng.pinduoduo.sku.e.a.e(bVar.d, bVar2, z, null, false);
                return;
            }
            com.xunmeng.pinduoduo.sku.e.a.e(bVar.d, bVar2, false, str, false);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Xc", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean P(List list) {
        if (list != null && !list.isEmpty()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b S(String[] strArr, String[] strArr2, com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar) {
        if (bVar != null && strArr != null) {
            strArr[0] = strArr2[0];
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074XE", "0");
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ com.xunmeng.pinduoduo.checkout_core.data.pay.e U(String[] strArr, com.xunmeng.pinduoduo.checkout_core.data.pay.e eVar) {
        if (eVar != null) {
            strArr[0] = eVar.j;
            Logger.logI("app_checkout_payment_channel_biz", "origin channel has scene: " + strArr[0], "0");
        }
        return eVar;
    }

    private static long ap(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar;
        com.xunmeng.pinduoduo.checkout_core.data.h hVar;
        if (bVar == null || (aVar = bVar.m) == null || (hVar = aVar.G) == null) {
            return 0L;
        }
        return hVar.b;
    }

    public static void q(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar = bVar.s;
        if (cVar != null) {
            cVar.c = null;
            cVar.d = null;
        }
    }

    public static void z(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.a aVar, boolean z) {
        if (aVar == null) {
            return;
        }
        aVar.c = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Boolean L(Integer num) {
        boolean z;
        if (com.xunmeng.pinduoduo.aop_defensor.p.b(num) == 14) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
