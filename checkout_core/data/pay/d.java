package com.xunmeng.pinduoduo.checkout_core.data.pay;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.sku_service.entity.PayButtonContent;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    @SerializedName("max_free_installment_num")

    /* renamed from: a  reason: collision with root package name */
    public int f13193a;
    @SerializedName("extra")
    public JsonElement b;
    @SerializedName("recommend_card_vo")
    public b c;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName("installment_num")

        /* renamed from: a  reason: collision with root package name */
        public int f13194a;
        @SerializedName("service_amount_content")
        public String b;
        @SerializedName("pay_amount_per_installment")
        public String c;
        @SerializedName("selected")
        public boolean d;
        @SerializedName("promotion_content")
        public String e;
        @SerializedName("order_vo")
        public com.xunmeng.pinduoduo.checkout_core.data.h f;
        @SerializedName("sku_pay_description")
        private List<PayButtonContent> i;
        @SerializedName("pay_button_content")
        private List<PayButtonContent> j;

        public List<PayButtonContent> g() {
            return this.i;
        }

        public List<PayButtonContent> h() {
            return this.j;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b {
        @SerializedName("virtual_card")

        /* renamed from: a  reason: collision with root package name */
        public boolean f13195a;
        @SerializedName("virtual_card_title")
        public String b;
        @SerializedName("bank_short")
        public String c;
        @SerializedName("bind_id")
        public String d;
        @SerializedName("card_enc")
        public String e;
        @SerializedName(PayChannel.IconContentVO.TYPE_ICON)
        public String f;
        @SerializedName("allow_modify")
        public boolean g;
        @SerializedName("remove_lock")
        public boolean h;
        @SerializedName("credit_installments")
        private List<a> j;

        public List<a> i() {
            return this.j;
        }
    }
}
