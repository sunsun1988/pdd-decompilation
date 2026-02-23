package com.xunmeng.pinduoduo.pay_ui.unipayment.dialog;

import android.app.Dialog;
import android.support.v4.app.DialogFragment;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.pay_core.biz.PayBiz;
import com.xunmeng.pinduoduo.pay_core.common.PayParam;
import com.xunmeng.pinduoduo.pay_core.entity.HuabeiInstallment;
import com.xunmeng.pinduoduo.pay_core.entity.InstallmentInfo;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayMethodInfo;
import com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService;
import com.xunmeng.pinduoduo.pay_core.unipayment.c.a;
import com.xunmeng.pinduoduo.pay_ui.unipayment.dialog.UniPaymentDialogImpl;
import com.xunmeng.pinduoduo.pay_ui.unipayment.helper.g;
import com.xunmeng.router.Router;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public UniPaymentDialogImpl f18938a;
    private IPaymentService f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(com.xunmeng.pinduoduo.pay_core.unipayment.c cVar, BaseFragment baseFragment, List list) {
        Logger.logD(com.pushsdk.a.d, "\u0005\u00074kf\u0005\u0007%s", "0", list);
        cVar.n(list);
        h(baseFragment, cVar, list);
    }

    private void g(final BaseFragment baseFragment, final com.xunmeng.pinduoduo.pay_core.unipayment.c cVar, com.xunmeng.pinduoduo.pay_core.unipayment.c.a aVar) {
        aVar.a(new a.InterfaceC0770a(this, cVar, baseFragment) { // from class: com.xunmeng.pinduoduo.pay_ui.unipayment.dialog.g
            private final f b;
            private final com.xunmeng.pinduoduo.pay_core.unipayment.c c;
            private final BaseFragment d;

            @Override // com.xunmeng.pinduoduo.pay_core.unipayment.c.a.InterfaceC0770a
            public void a(List list) {
                this.b.e(this.c, this.d, list);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = cVar;
                this.d = baseFragment;
            }
        });
    }

    private void h(BaseFragment baseFragment, com.xunmeng.pinduoduo.pay_core.unipayment.c cVar, List<com.xunmeng.pinduoduo.pay_core.unipayment.item.d> list) {
        com.xunmeng.pinduoduo.pay_core.unipayment.b.b bVar;
        com.xunmeng.pinduoduo.pay_core.unipayment.b.b g;
        UniPaymentDialogImpl uniPaymentDialogImpl = this.f18938a;
        if (uniPaymentDialogImpl != null && uniPaymentDialogImpl.isAdded() && this.f18938a.getDialog() != null && this.f18938a.getDialog().isShowing()) {
            bVar = this.f18938a.k();
        } else {
            bVar = null;
        }
        if (bVar != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074iR", "0");
            g = e.h(cVar, list, bVar);
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074iS", "0");
            g = e.g(cVar, list);
        }
        i(baseFragment, cVar, g);
    }

    private void i(final BaseFragment baseFragment, final com.xunmeng.pinduoduo.pay_core.unipayment.c cVar, final com.xunmeng.pinduoduo.pay_core.unipayment.b.b bVar) {
        com.xunmeng.pinduoduo.pay_core.unipayment.item.b bVar2;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074j4", "0");
        if (baseFragment.isAdded()) {
            UniPaymentDialogImpl uniPaymentDialogImpl = this.f18938a;
            if (uniPaymentDialogImpl != null && uniPaymentDialogImpl.isAdded() && this.f18938a.getDialog() != null && this.f18938a.getDialog().isShowing()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074j5", "0");
                this.f18938a.f(cVar, bVar);
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074j6", "0");
                UniPaymentDialogImpl uniPaymentDialogImpl2 = new UniPaymentDialogImpl();
                this.f18938a = uniPaymentDialogImpl2;
                uniPaymentDialogImpl2.d(bVar);
                this.f18938a.c(cVar);
                j(baseFragment, this.f18938a);
                this.f18938a.e(new UniPaymentDialogImpl.a(this, baseFragment, cVar, bVar) { // from class: com.xunmeng.pinduoduo.pay_ui.unipayment.dialog.h
                    private final f b;
                    private final BaseFragment c;
                    private final com.xunmeng.pinduoduo.pay_core.unipayment.c d;
                    private final com.xunmeng.pinduoduo.pay_core.unipayment.b.b e;

                    @Override // com.xunmeng.pinduoduo.pay_ui.unipayment.dialog.UniPaymentDialogImpl.a
                    public void a() {
                        this.b.d(this.c, this.d, this.e);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                        this.c = baseFragment;
                        this.d = cVar;
                        this.e = bVar;
                    }
                });
            }
            Iterator V = l.V(bVar.d());
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.pay_core.unipayment.item.d dVar = (com.xunmeng.pinduoduo.pay_core.unipayment.item.d) V.next();
                if (dVar != null) {
                    bVar2 = dVar.u();
                } else {
                    bVar2 = null;
                }
                if (bVar2 != null) {
                    bVar2.a(this.f18938a);
                }
            }
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00074jr", "0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void d(BaseFragment baseFragment, com.xunmeng.pinduoduo.pay_core.unipayment.c cVar, com.xunmeng.pinduoduo.pay_core.unipayment.b.b bVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074jH", "0");
        com.xunmeng.pinduoduo.pay_core.unipayment.item.d dVar = bVar.f18914a;
        if (dVar == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074k4\u0005\u0007%s", "0", bVar);
            return;
        }
        com.xunmeng.pinduoduo.pay_core.unipayment.item.b u = dVar.u();
        if (u != null && u.b(this.f18938a)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074k5\u0005\u0007%s", "0", dVar);
        } else {
            l(baseFragment, cVar, dVar);
        }
    }

    private IPaymentService m() {
        if (this.f == null) {
            this.f = (IPaymentService) Router.build(IPaymentService.NAME).getModuleService(IPaymentService.class);
        }
        return this.f;
    }

    private PayParam n(com.xunmeng.pinduoduo.pay_core.unipayment.item.d dVar, com.xunmeng.pinduoduo.pay_core.unipayment.c cVar) {
        PayParam payParam = new PayParam();
        payParam.setOrderSn(cVar.A());
        payParam.setPaycheck(true);
        payParam.addExtra("payTicket", cVar.y());
        dVar.v(payParam);
        payParam.setToastStressOnFreePayType(dVar.n);
        payParam.setPayCancelDecisionFlag(dVar.o);
        payParam.setPayDecisionStrategyScene(dVar.p);
        if (dVar.r == 2) {
            payParam.setScoreSignStatus(false);
            payParam.addExtra("sign_scene", "19");
        }
        if (dVar.s == 2) {
            payParam.setAlipayCreditSignStatus(false);
        }
        payParam.addExtra("track_info", cVar.l);
        Logger.logD(com.pushsdk.a.d, "\u0005\u00074ke\u0005\u0007%s", "0", payParam);
        return payParam;
    }

    private IPaymentService.a o(BaseFragment baseFragment, int i, PayParam payParam, com.xunmeng.pinduoduo.pay_core.unipayment.c cVar, g.e eVar) {
        View view = this.f18938a.getView();
        if (view != null) {
            return com.xunmeng.pinduoduo.pay_ui.unipayment.helper.g.a(baseFragment, view, i, payParam, cVar.i, eVar);
        }
        return null;
    }

    public void c() {
        UniPaymentDialogImpl uniPaymentDialogImpl = this.f18938a;
        if (uniPaymentDialogImpl != null && uniPaymentDialogImpl.getDialog() != null && this.f18938a.getDialog().isShowing()) {
            this.f18938a.j();
        }
    }

    private void j(BaseFragment baseFragment, DialogFragment dialogFragment) {
        if (dialogFragment.isAdded()) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074js", "0");
            return;
        }
        Dialog dialog = dialogFragment.getDialog();
        if (dialog != null && dialog.isShowing()) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074jt", "0");
            return;
        }
        FragmentManager fragmentManager = baseFragment.getFragmentManager();
        if (baseFragment.isAdded() && fragmentManager != null) {
            FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
            Fragment findFragmentByTag = fragmentManager.findFragmentByTag("Pay.UniPaymentDialog");
            if (findFragmentByTag != null && findFragmentByTag.isAdded()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074jG", "0");
                beginTransaction.remove(findFragmentByTag);
            }
            beginTransaction.add(dialogFragment, "Pay.UniPaymentDialog").commitNowAllowingStateLoss();
        }
    }

    private void l(BaseFragment baseFragment, com.xunmeng.pinduoduo.pay_core.unipayment.c cVar, com.xunmeng.pinduoduo.pay_core.unipayment.item.d dVar) {
        PayParam n = n(dVar, cVar);
        PayBiz payBiz = cVar.k;
        View view = this.f18938a.getView();
        g.e eVar = new g.e() { // from class: com.xunmeng.pinduoduo.pay_ui.unipayment.dialog.f.1
            @Override // com.xunmeng.pinduoduo.pay_ui.unipayment.helper.g.e
            public void b() {
                com.xunmeng.pinduoduo.pay_core.unipayment.item.d dVar2;
                com.xunmeng.pinduoduo.pay_core.unipayment.b.b k = f.this.f18938a.k();
                com.xunmeng.pinduoduo.pay_core.unipayment.item.b bVar = null;
                if (k != null) {
                    dVar2 = k.f18914a;
                } else {
                    dVar2 = null;
                }
                if (dVar2 != null) {
                    bVar = dVar2.u();
                }
                if (bVar != null) {
                    bVar.c(f.this.f18938a);
                }
            }

            @Override // com.xunmeng.pinduoduo.pay_ui.unipayment.helper.g.e
            public void c() {
                f.this.f18938a.j();
            }
        };
        if (com.xunmeng.pinduoduo.app_pay.c.e(payBiz) && view != null) {
            n.setPayBiz(payBiz);
            m().pay(baseFragment, this.f18938a.getDialog().getWindow(), view, n, new com.xunmeng.pinduoduo.pay_ui.unipayment.helper.j(cVar.i, eVar));
            return;
        }
        if (com.xunmeng.pinduoduo.app_pay.a.J()) {
            com.xunmeng.pinduoduo.app_pay.e.l(60078, "统一支付弹窗没有PayBiz", null);
        }
        m().pay(baseFragment, n, o(baseFragment, dVar.b, n, cVar, eVar));
    }

    public void b(BaseFragment baseFragment, com.xunmeng.pinduoduo.pay_core.unipayment.c cVar) {
        List<HuabeiInstallment> list;
        List<com.xunmeng.pinduoduo.pay_core.unipayment.item.d> x = cVar.x();
        if (x != null && !x.isEmpty()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074ig", "0");
            h(baseFragment, cVar, x);
            return;
        }
        com.xunmeng.pinduoduo.pay_core.unipayment.c.a aVar = cVar.d;
        if (aVar != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074ih", "0");
        } else {
            com.xunmeng.pinduoduo.pay_core.channel.b bVar = cVar.f18915a;
            PayMethodInfo payMethodInfo = cVar.b;
            if (payMethodInfo != null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074iw", "0");
                cVar.o(payMethodInfo.getPayTicket()).q(payMethodInfo.getPiccUrl());
                InstallmentInfo installmentInfo = cVar.c;
                if (installmentInfo != null) {
                    list = installmentInfo.alipay;
                } else {
                    list = null;
                }
                aVar = new com.xunmeng.pinduoduo.pay_ui.unipayment.a.a(payMethodInfo.payChannelList, list, cVar);
            } else if (bVar != null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074ix", "0");
                aVar = new com.xunmeng.pinduoduo.pay_ui.unipayment.a.b(baseFragment, bVar, cVar);
            }
        }
        if (aVar != null) {
            g(baseFragment, cVar, aVar);
        } else {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074iy", "0");
        }
    }
}
