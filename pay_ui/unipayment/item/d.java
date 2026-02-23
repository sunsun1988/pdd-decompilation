package com.xunmeng.pinduoduo.pay_ui.unipayment.item;

import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.pay_core.entity.HuabeiInstallment;
import com.xunmeng.pinduoduo.pay_core.unipayment.item.InstallmentItemInfo;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends e {
    public static InstallmentItemInfo A(HuabeiInstallment huabeiInstallment) {
        boolean z;
        int i;
        int i2;
        InstallmentItemInfo installmentItemInfo = new InstallmentItemInfo();
        installmentItemInfo.selected = huabeiInstallment.selected;
        installmentItemInfo.term = huabeiInstallment.term;
        if (huabeiInstallment.rate <= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = R.string.app_pay_installment_terms_desc_with_rate;
        } else {
            i = R.string.app_pay_installment_terms_desc_zero_rate;
        }
        installmentItemInfo.descriptionContentOrigin = ImString.format(i, Integer.valueOf(huabeiInstallment.term));
        if (z) {
            i2 = R.string.app_pay_installment_terms_desc_with_rate_small;
        } else {
            i2 = R.string.app_pay_installment_terms_desc_zero_rate_small;
        }
        installmentItemInfo.descriptionContentSmall = ImString.format(i2, Integer.valueOf(huabeiInstallment.term));
        installmentItemInfo.costContent = ImString.getString(R.string.app_pay_installment_cost_desc, SourceReFormat.regularFormatPrice(huabeiInstallment.cost));
        return installmentItemInfo;
    }

    public d(int i, String str, boolean z) {
        super(i, str, z);
    }
}
