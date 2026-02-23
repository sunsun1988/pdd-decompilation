package com.xunmeng.pinduoduo.wallet.pay.internal.data;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class DeductIncreaseParam implements Serializable {
    @SerializedName("contract_id")
    public String contractId;
    @SerializedName("target_amount")
    public long targetAmount;
    @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
    public String text;
}
