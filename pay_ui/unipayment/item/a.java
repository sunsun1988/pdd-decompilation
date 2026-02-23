package com.xunmeng.pinduoduo.pay_ui.unipayment.item;

import com.xunmeng.pinduoduo.pay_core.common.PayParam;
import com.xunmeng.pinduoduo.pay_core.entity.creditcard.CreditCardInstallment;
import com.xunmeng.pinduoduo.pay_core.entity.creditcard.a;
import com.xunmeng.pinduoduo.pay_core.unipayment.item.InstallmentItemInfo;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends e {
    public boolean A;
    public String B;
    public String C;
    public boolean D;
    public long E;
    public com.xunmeng.pinduoduo.pay_core.entity.creditcard.a F;
    public com.xunmeng.pinduoduo.pay_core.unipayment.item.a G;
    private com.xunmeng.pinduoduo.pay_ui.unipayment.item.behavior.a U;

    public static InstallmentItemInfo K(CreditCardInstallment creditCardInstallment) {
        InstallmentItemInfo installmentItemInfo = new InstallmentItemInfo();
        installmentItemInfo.selected = creditCardInstallment.selected;
        installmentItemInfo.term = creditCardInstallment.installmentNum;
        installmentItemInfo.promotionContent = creditCardInstallment.promotionContent;
        installmentItemInfo.descriptionContentOrigin = ImString.getString(R.string.app_pay_credit_installment_desc, Integer.valueOf(creditCardInstallment.installmentNum), creditCardInstallment.serviceAmountContent);
        installmentItemInfo.descriptionContentSmall = ImString.getString(R.string.app_pay_credit_installment_desc_small, Integer.valueOf(creditCardInstallment.installmentNum), creditCardInstallment.serviceAmountContent);
        installmentItemInfo.costContent = ImString.getString(R.string.app_pay_installment_cost_desc, creditCardInstallment.payAmountPerInstallment);
        return installmentItemInfo;
    }

    @Override // com.xunmeng.pinduoduo.pay_ui.unipayment.item.e
    public void H() {
        if (!this.A) {
            super.H();
        }
    }

    public String I() {
        a.C0768a c0768a;
        com.xunmeng.pinduoduo.pay_core.entity.creditcard.a aVar = this.F;
        if (aVar != null) {
            c0768a = aVar.c;
        } else {
            c0768a = null;
        }
        if (!this.D || c0768a == null) {
            return null;
        }
        return c0768a.d;
    }

    @Override // com.xunmeng.pinduoduo.pay_ui.unipayment.item.e, com.xunmeng.pinduoduo.pay_core.unipayment.item.d
    /* renamed from: J */
    public com.xunmeng.pinduoduo.pay_ui.unipayment.item.behavior.a u() {
        if (this.U == null) {
            this.U = new com.xunmeng.pinduoduo.pay_ui.unipayment.item.behavior.a(this);
        }
        return this.U;
    }

    @Override // com.xunmeng.pinduoduo.pay_core.unipayment.item.d
    public boolean w() {
        if (this.F != null && this.G != null) {
            return true;
        }
        return false;
    }

    public a(int i, String str, boolean z) {
        super(i, str, z);
        this.A = false;
    }

    @Override // com.xunmeng.pinduoduo.pay_ui.unipayment.item.e, com.xunmeng.pinduoduo.pay_core.unipayment.item.d
    public void v(PayParam payParam) {
        super.v(payParam);
        payParam.addExtra("bind_id", I());
    }
}
