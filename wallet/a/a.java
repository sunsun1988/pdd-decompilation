package com.xunmeng.pinduoduo.wallet.a;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends com.xunmeng.pinduoduo.wallet.common.card.entity.c {
    @SerializedName("bank_icon_url")

    /* renamed from: a  reason: collision with root package name */
    public String f25288a;
    @SerializedName("promotion_balance")
    public String b;
    @SerializedName("support_fast_bind")
    public boolean c;
    @SerializedName("card_type")
    public String d;
    @SerializedName("card_scene")
    public int e;
    @SerializedName("card_short")
    private String g;
    @SerializedName("card_short_ignore")
    private boolean h;

    public String f() {
        if (this.h) {
            return " ";
        }
        return this.g;
    }
}
