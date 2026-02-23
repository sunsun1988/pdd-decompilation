package com.xunmeng.pinduoduo.wallet.a;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.wallet.common.card.CardInfo;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {
    @SerializedName("default_bind_id")

    /* renamed from: a  reason: collision with root package name */
    public String f25289a;
    @SerializedName("pay_pass_word_status")
    public int b;
    @SerializedName("charge_card_list")
    private List<CardInfo> d;

    public List<CardInfo> c() {
        return this.d;
    }
}
