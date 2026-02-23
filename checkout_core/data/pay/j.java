package com.xunmeng.pinduoduo.checkout_core.data.pay;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.checkout_core.data.pay.PayGroupStatus;
import com.xunmeng.pinduoduo.pay_core.paycheck.PayCheckReq;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j {
    @SerializedName("picc_image_url")

    /* renamed from: a  reason: collision with root package name */
    public String f13202a;
    @SerializedName(PayCheckReq.EXTRA_INFO_KEY_PAY_TICKET)
    public String b;
    @SerializedName("lego_template")
    public b c;
    @SerializedName("additional")
    public a d;
    @SerializedName("forbidden_display_bubble")
    public boolean e;
    @SerializedName("pay_button_append_content_vo")
    public f f;
    @SerializedName("button_prefix_vo")
    public c g;
    @SerializedName("pay_channel_list")
    private List<PayChannel> q;
    @SerializedName("group_status_list")
    private List<PayGroupStatus> r;
    @SerializedName("pay_detain_content_list")
    private List<PayGroupStatus.GroupContent> s;
    @SerializedName("channel_list_tips")
    private List<PayGroupStatus.GroupContent> t;
    @SerializedName("pay_button_tip_list")
    private List<g> u;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName("pay_detain_refresh")

        /* renamed from: a  reason: collision with root package name */
        public String f13203a;
        @SerializedName("expand_sku_panel_recommend_credit_toast")
        public String b;
        @SerializedName("expand_sku_panel_refresh")
        public String c;
        @SerializedName("expand_sku_panel_switch_selected_channel")
        public String d;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b {
        @SerializedName("bundle_hash")

        /* renamed from: a  reason: collision with root package name */
        public String f13204a;
        @SerializedName("template")
        public String b;
    }

    public void i(List<PayChannel> list) {
        this.q = list;
    }

    public void k(List<PayGroupStatus.GroupContent> list) {
        this.t = list;
    }

    public void m(List<PayGroupStatus.GroupContent> list) {
        this.s = list;
    }

    public void p(List<g> list) {
        this.u = list;
    }

    public List<PayChannel> h() {
        return this.q;
    }

    public List<PayGroupStatus.GroupContent> j() {
        return this.t;
    }

    public List<PayGroupStatus.GroupContent> l() {
        return this.s;
    }

    public List<PayGroupStatus> n() {
        return this.r;
    }

    public List<g> o() {
        return this.u;
    }
}
