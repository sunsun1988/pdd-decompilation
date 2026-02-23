package com.xunmeng.pinduoduo.goods.holder.b;

import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.support.v4.app.FragmentActivity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.android_ui.dialog.DialogHelper;
import com.xunmeng.android_ui.dialog.IDialog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.entity.paypart.PayPart;
import com.xunmeng.pinduoduo.goods.entity.paypart.PayPartText;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.goods.widget.SteerableImageView;
import com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ae extends a<com.xunmeng.pinduoduo.goods.model.m> implements View.OnClickListener {
    public static com.android.efix.a m;
    private TextView A;
    private PayPart B;
    private WeakReference<ProductDetailFragment> C;
    private IPaymentService D;
    private int u;
    private int v;
    private String w;
    private com.xunmeng.pinduoduo.goods.v.d x;
    private View y;
    private SteerableImageView z;

    private void E(PayPart payPart) {
        if (com.android.efix.d.c(new Object[]{payPart}, this, m, false, 21967).f1422a) {
            return;
        }
        PayPartText text = payPart.getText();
        if (text != null && !TextUtils.isEmpty(text.getTxt())) {
            this.u = payPart.getType();
            this.v = payPart.getStyle();
            F();
            G(text);
            H(payPart.getIcon());
            I(text);
            return;
        }
        com.xunmeng.pinduoduo.goods.utils.b.j(this.b, 8);
    }

    private void F() {
        int dip2px;
        int i;
        if (com.android.efix.d.c(new Object[0], this, m, false, 21968).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.goods.util.j.cM() && ((i = this.v) == 3 || i == 4)) {
            dip2px = com.xunmeng.pinduoduo.goods.utils.a.F;
        } else if (this.v == 2) {
            dip2px = ScreenUtil.dip2px(26.0f);
        } else {
            dip2px = ScreenUtil.dip2px(21.0f);
        }
        if (com.xunmeng.pinduoduo.goods.service.a.a.f16158a) {
            dip2px = ScreenUtil.dip2px(26.0f);
        }
        ay.l(this.b, dip2px);
    }

    private void G(PayPartText payPartText) {
        int i;
        if (com.android.efix.d.c(new Object[]{payPartText}, this, m, false, 21969).f1422a) {
            return;
        }
        if (this.v != 2 && (!com.xunmeng.pinduoduo.goods.util.j.cM() || ((i = this.v) != 3 && i != 4))) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.y, 8);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.y, 0);
        this.y.setBackgroundDrawable(com.xunmeng.pinduoduo.util.ab.f(com.xunmeng.pinduoduo.util.ab.d(com.xunmeng.pinduoduo.util.r.b(payPartText.getBgColor(), 338015507), com.xunmeng.pinduoduo.goods.utils.a.e), com.xunmeng.pinduoduo.util.ab.d(com.xunmeng.pinduoduo.util.r.b(payPartText.getBgClickColor(), 690337043), com.xunmeng.pinduoduo.goods.utils.a.e)));
    }

    private void H(com.xunmeng.pinduoduo.goods.entity.q qVar) {
        int i;
        if (com.android.efix.d.c(new Object[]{qVar}, this, m, false, 21970).f1422a) {
            return;
        }
        if (qVar == null) {
            this.z.setVisibility(8);
            return;
        }
        if (!com.xunmeng.pinduoduo.goods.entity.q.g(qVar)) {
            this.z.setVisibility(8);
        } else {
            this.z.setVisibility(0);
            int dip2px = ScreenUtil.dip2px(qVar.d);
            int dip2px2 = ScreenUtil.dip2px(qVar.e);
            String str = qVar.f15826a;
            String str2 = qVar.c;
            ay.k(this.z, dip2px, dip2px2);
            this.z.getBuilder().f(dip2px, dip2px2).g(str).h(str2).i();
        }
        this.w = qVar.f;
        if (this.v != 2 && (!com.xunmeng.pinduoduo.goods.util.j.cM() || ((i = this.v) != 3 && i != 4))) {
            com.xunmeng.pinduoduo.goods.utils.b.g(this.b, false);
            this.z.setDuplicateParentStateEnabled(false);
            this.z.setOnClickListener(this);
            ay.o(this.z, 0);
            return;
        }
        this.z.setClickable(false);
        this.z.setDuplicateParentStateEnabled(true);
        com.xunmeng.pinduoduo.goods.utils.b.h(this.b, this);
        if (this.v == 4) {
            ay.o(this.z, com.xunmeng.pinduoduo.goods.utils.a.g);
        } else {
            ay.o(this.z, com.xunmeng.pinduoduo.goods.utils.a.i);
        }
    }

    private void I(PayPartText payPartText) {
        ColorStateList colorStateList;
        int i;
        if (com.android.efix.d.c(new Object[]{payPartText}, this, m, false, 21978).f1422a) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.v != 2 && (!com.xunmeng.pinduoduo.goods.util.j.cM() || ((i = this.v) != 3 && i != 4))) {
            colorStateList = com.xunmeng.pinduoduo.goods.util.e.b(com.xunmeng.pinduoduo.util.r.b(payPartText.getColor(), -16777216));
            com.xunmeng.pinduoduo.goods.utils.b.i(this.b, null);
            this.A.getPaint().setFakeBoldText(false);
            ay.n(this.A, 0);
        } else {
            String k = com.xunmeng.pinduoduo.goods.util.ae.k(payPartText.getPrefixTxt());
            int b = com.xunmeng.pinduoduo.util.r.b(payPartText.getColor(), -14306029);
            int b2 = com.xunmeng.pinduoduo.util.r.b(payPartText.getClickColor(), -14707897);
            if (this.v != 4 || !TextUtils.isEmpty(k)) {
                int m2 = com.xunmeng.pinduoduo.aop_defensor.l.m(k);
                com.xunmeng.pinduoduo.goods.v.d J = J(b, b2);
                spannableStringBuilder.append((CharSequence) k).append((CharSequence) " ").setSpan(J, m2, m2 + 1, 33);
                J.b(this.b);
            }
            ColorStateList a2 = com.xunmeng.pinduoduo.goods.util.e.a(b, b2);
            this.A.getPaint().setFakeBoldText(true);
            int i2 = this.v;
            if (i2 == 3 || i2 == 4) {
                com.xunmeng.pinduoduo.goods.utils.b.v(this.A, 15);
            }
            ay.n(this.A, com.xunmeng.pinduoduo.goods.utils.a.k);
            colorStateList = a2;
        }
        spannableStringBuilder.append((CharSequence) payPartText.getTxt());
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.A, spannableStringBuilder);
        this.A.setTextColor(colorStateList);
    }

    private com.xunmeng.pinduoduo.goods.v.d J(int i, int i2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, m, false, 21985);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.v.d) c.b;
        }
        com.xunmeng.pinduoduo.goods.v.d dVar = this.x;
        if (dVar == null) {
            dVar = new com.xunmeng.pinduoduo.goods.v.d(com.xunmeng.pinduoduo.goods.utils.a.i, com.xunmeng.pinduoduo.goods.utils.a.h, com.xunmeng.pinduoduo.goods.utils.a.d, com.xunmeng.pinduoduo.goods.utils.a.m, i, i2);
            this.x = dVar;
        }
        dVar.a(i, i2);
        return dVar;
    }

    private void K(ProductDetailFragment productDetailFragment, PayPart payPart) {
        if (com.android.efix.d.c(new Object[]{productDetailFragment, payPart}, this, m, false, 21995).f1422a) {
            return;
        }
        PayPart.DialogData dialogData = payPart.getDialogData();
        if (dialogData == null) {
            Logger.logI("GoodsDetail.PayPartSection", "jumpUseFirst with dialogData=null, type=" + this.u + ", style=" + this.v, "0");
            p(null);
            com.xunmeng.pinduoduo.goods.m.a.c.b(this.d, 50000, "GoodsDetail.PayPartSection#jumpUseFirst", "dialogData=null");
            return;
        }
        int jumpType = dialogData.getJumpType();
        Logger.logI("GoodsDetail.PayPartSection", "jumpUseFirst with type=" + this.u + ", style=" + this.v + ", jumpType=" + jumpType, "0");
        if (jumpType != 2 && jumpType != 3) {
            p(dialogData);
        } else if (com.xunmeng.pinduoduo.util.x.c(productDetailFragment)) {
            L(productDetailFragment, dialogData);
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Dt", "0");
            p(dialogData);
            com.xunmeng.pinduoduo.goods.m.a.c.b(this.d, 50000, "GoodsDetail.PayPartSection#jumpUseFirst", "fragment invalid");
        }
    }

    private void L(final PDDFragment pDDFragment, final PayPart.DialogData dialogData) {
        if (com.android.efix.d.c(new Object[]{pDDFragment, dialogData}, this, m, false, 21996).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.pay_core.common.d dVar = new com.xunmeng.pinduoduo.pay_core.common.d();
        dVar.f18896a = "42";
        pDDFragment.showLoading(com.pushsdk.a.d, LoadingType.BLACK);
        o().queryWXCreditSignStatus(dVar, new IPaymentService.d() { // from class: com.xunmeng.pinduoduo.goods.holder.b.ae.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f15919a;

            @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.d
            public void e(boolean z, boolean z2) {
                if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f15919a, false, 21962).f1422a) {
                    return;
                }
                pDDFragment.hideLoading();
                if (!z && z2) {
                    int jumpType = dialogData.getJumpType();
                    if (jumpType != 2) {
                        if (jumpType != 3) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00073D0", "0");
                            ae.this.p(dialogData);
                            return;
                        }
                        String jumpUrl = dialogData.getJumpUrl();
                        Logger.logI("GoodsDetail.PayPartSection", "jumpUseFirst, jumpUrl=" + jumpUrl, "0");
                        if (!TextUtils.isEmpty(jumpUrl)) {
                            RouterService.getInstance().go(ae.this.d, jumpUrl, null);
                            return;
                        }
                        ae.this.p(dialogData);
                        com.xunmeng.pinduoduo.goods.m.a.c.b(ae.this.d, 50000, "GoodsDetail.PayPartSection#jumpUseFirst", "jumpUrl=null");
                        return;
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073CR", "0");
                    com.xunmeng.pinduoduo.pay_core.common.c cVar = new com.xunmeng.pinduoduo.pay_core.common.c();
                    cVar.f18895a = pDDFragment.getView();
                    cVar.b = "42";
                    cVar.c = true;
                    ae.this.o().signWXCredit(pDDFragment, cVar, new IPaymentService.c() { // from class: com.xunmeng.pinduoduo.goods.holder.b.ae.1.1

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f15920a;

                        @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.c
                        public void c() {
                            if (com.android.efix.d.c(new Object[0], this, f15920a, false, 21961).f1422a) {
                                return;
                            }
                            com.xunmeng.pinduoduo.pay_core.interfaces.a.a(this);
                        }

                        @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.c
                        public void d(String str) {
                            if (com.android.efix.d.c(new Object[]{str}, this, f15920a, false, 21963).f1422a) {
                                return;
                            }
                            com.xunmeng.pinduoduo.pay_core.interfaces.a.b(this, str);
                        }

                        @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.c
                        public void b() {
                        }
                    });
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073CQ", "0");
                ae.this.p(dialogData);
            }

            @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.d
            public void f(boolean z, boolean z2, String str) {
                if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), str}, this, f15919a, false, 21964).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.pay_core.interfaces.b.a(this, z, z2, str);
            }
        });
    }

    private void M(String str, final List<PayPart.OrderParams> list) {
        if (com.android.efix.d.c(new Object[]{str, list}, this, m, false, 21999).f1422a) {
            return;
        }
        DialogHelper.showContentWithBottomBtn((FragmentActivity) com.xunmeng.pinduoduo.goods.util.n.c(this.d), true, this.w, str, new IDialog.OnClickListener(this, list) { // from class: com.xunmeng.pinduoduo.goods.holder.b.ag

            /* renamed from: a  reason: collision with root package name */
            private final ae f15922a;
            private final List b;

            @Override // com.xunmeng.android_ui.dialog.IDialog.OnClickListener
            public void onClick(IDialog iDialog, View view) {
                this.f15922a.t(this.b, iDialog, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15922a = this;
                this.b = list;
            }
        }, ah.f15923a, ai.f15924a);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    public void k(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, m, false, 21965).f1422a) {
            return;
        }
        this.y = view.findViewById(R.id.pdd_res_0x7f091ca5);
        this.z = (SteerableImageView) view.findViewById(R.id.pdd_res_0x7f090b9d);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091a37);
        this.A = textView;
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 18.0f, textView);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: n */
    public void l(com.xunmeng.pinduoduo.goods.model.m mVar) {
        if (com.android.efix.d.c(new Object[]{mVar}, this, m, false, 21966).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.goods.util.ag.r(mVar) != 0 && mVar.e()) {
            PayPart payPart = (PayPart) com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.goods.util.ab.d(mVar)).h(af.f15921a).j(null);
            if (payPart == null) {
                com.xunmeng.pinduoduo.goods.utils.b.j(this.b, 8);
                return;
            }
            com.xunmeng.pinduoduo.goods.utils.b.j(this.b, 0);
            E(payPart);
            if (this.B != payPart) {
                com.xunmeng.pinduoduo.goods.utils.track.b.b(this.d).b(2971229).f("wording_type", this.u).f("style", this.v).o().p();
            }
            this.B = payPart;
            return;
        }
        com.xunmeng.pinduoduo.goods.utils.b.j(this.b, 8);
    }

    public IPaymentService o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, m, false, 21989);
        if (c.f1422a) {
            return (IPaymentService) c.b;
        }
        if (this.D == null) {
            this.D = (IPaymentService) Router.build(IPaymentService.NAME).getModuleService(IPaymentService.class);
        }
        return this.D;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, m, false, 21990).f1422a || com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        if (this.B == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073CW", "0");
            com.xunmeng.pinduoduo.goods.m.a.c.b(this.d, 50000, "GoodsDetail.PayPartSection#onClick", "mPayPart is null");
            return;
        }
        com.xunmeng.pinduoduo.goods.utils.track.b.b(this.d).b(2971242).f("icon_type", this.u).f("style", this.v).n().p();
        K(this.C.get(), this.B);
    }

    public void p(PayPart.DialogData dialogData) {
        String jumpOrderText;
        if (com.android.efix.d.c(new Object[]{dialogData}, this, m, false, 21997).f1422a) {
            return;
        }
        if (dialogData == null) {
            jumpOrderText = null;
        } else {
            jumpOrderText = dialogData.getJumpOrderText();
        }
        if (!TextUtils.isEmpty(jumpOrderText)) {
            M(jumpOrderText, dialogData.getJumpOrderParams());
        } else {
            AlertDialogHelper.build(this.d).content(this.w).showCloseBtn(true).confirm(ImString.getString((int) R.string.goods_detail_dialog_normal_confirm_i_known)).show();
        }
    }

    public ae(ProductDetailFragment productDetailFragment) {
        this.C = new WeakReference<>(productDetailFragment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void t(List list, IDialog iDialog, View view) {
        iDialog.dismiss();
        HashMap hashMap = new HashMap(4);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            PayPart.OrderParams orderParams = (PayPart.OrderParams) V.next();
            com.xunmeng.pinduoduo.goods.util.h.c(hashMap, orderParams.getKey(), orderParams.getValue());
        }
        com.xunmeng.pinduoduo.goods.util.am.e(this.c, hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void r(DialogInterface dialogInterface) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void s(IDialog iDialog, View view) {
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: q */
    public com.xunmeng.pinduoduo.goods.model.m j(com.xunmeng.pinduoduo.goods.model.m mVar, GoodsDynamicSection goodsDynamicSection) {
        return mVar;
    }
}
