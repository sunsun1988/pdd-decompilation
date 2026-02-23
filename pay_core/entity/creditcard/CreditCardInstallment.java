package com.xunmeng.pinduoduo.pay_core.entity.creditcard;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class CreditCardInstallment implements Serializable {
    @SerializedName("installment_num")
    public int installmentNum;
    @SerializedName("pay_amount_per_installment")
    public String payAmountPerInstallment;
    @SerializedName("promotion_content")
    public String promotionContent;
    @SerializedName("selected")
    public boolean selected;
    @SerializedName("service_amount_content")
    public String serviceAmountContent;
}
