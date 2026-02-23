package com.xunmeng.pinduoduo.wallet.common.card.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.wallet.common.util.j;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends c {
    @SerializedName("icon_url")

    /* renamed from: a  reason: collision with root package name */
    public String f25485a;
    @SerializedName("support_card_type_list")
    public List<Integer> b;
    @SerializedName("support_flag")
    public String c;
    @SerializedName("un_support_msg")
    public String d;
    @SerializedName("card_type_list")
    public List<CardTypeStatus> e;
    @SerializedName("is_fold")
    public boolean f;
    @SerializedName("new_promotion_list")
    public List<String> g;
    @SerializedName("one_key_flag")
    public String h;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (this.l == null ? aVar.l != null : !l.R(this.l, aVar.l)) {
            return false;
        }
        if (this.m != null) {
            return l.R(this.m, aVar.m);
        }
        return aVar.m == null;
    }

    public int hashCode() {
        int i;
        int i2 = 0;
        if (this.l != null) {
            i = l.i(this.l);
        } else {
            i = 0;
        }
        int i3 = i * 31;
        if (this.m != null) {
            i2 = l.i(this.m);
        }
        return i3 + i2;
    }

    public boolean i() {
        if (!l.R("0", this.c) && !TextUtils.isEmpty(this.c)) {
            return false;
        }
        return true;
    }

    public boolean j() {
        return l.R("1", this.h);
    }

    public boolean k() {
        if (!l.R("0", this.h) && !TextUtils.isEmpty(this.h)) {
            return false;
        }
        return true;
    }

    public String toString() {
        return "BankInfo{bankCode='" + j.b(this.l, 4) + "', bankShort='" + this.m + "', iconUrl='" + this.f25485a + "', isFold=" + this.f + '}';
    }
}
