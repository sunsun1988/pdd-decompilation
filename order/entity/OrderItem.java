package com.xunmeng.pinduoduo.order.entity;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.entity.AfterSales;
import com.xunmeng.pinduoduo.pay_core.entity.InstallmentInfo;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayMethodInfo;
import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OrderItem {
    @SerializedName("installment_info")
    public InstallmentInfo A;
    @SerializedName("after_sales")
    public AfterSales B;
    @SerializedName("biz_type")
    public int C;
    @SerializedName("order_buttons")
    public List<l> D;
    @SerializedName("order_tags")
    public List<com.xunmeng.pinduoduo.order.entity.m> E;
    @SerializedName("goods_tags")
    public List<f> F;
    @SerializedName("tabs_belong")
    public List<String> H;
    @SerializedName("order_link_url")
    public String I;
    @SerializedName("extra_info")
    public e J;
    @SerializedName("offset")
    public String K;
    @SerializedName("express_hint")
    public d L;
    @SerializedName("pay_method")
    public PayMethodInfo M;
    @SerializedName("sort_id")
    public String N;
    @SerializedName("bottom_left_content")
    public a O;
    public int P;
    public long Q;
    public String R;
    public String S;
    public boolean U;
    public boolean V;
    @SerializedName("bottom_content")
    public JsonElement W;
    public transient JSONObject X;
    @SerializedName("type")

    /* renamed from: a  reason: collision with root package name */
    public int f18725a;
    @SerializedName("orders")
    public List<k> b;
    public transient boolean c;
    @SerializedName("order_sn")
    public String d;
    @SerializedName("parent_order_sn")
    public String e;
    @SerializedName("display_amount")
    public long f;
    @SerializedName("used_coupons")
    public boolean g;
    @SerializedName("pay_status")
    public int h;
    @SerializedName("activity_type")
    public int i;
    @SerializedName("status")
    public int j;
    @SerializedName("group_order_id")
    public String k;
    @SerializedName("group_id")
    public String l;
    @SerializedName("address_id")
    public String m;
    @SerializedName("order_time")
    public long n;
    @SerializedName("charge_mobile")
    public String o;
    @SerializedName("price_desc")
    public String p;
    @SerializedName("price_desc_v2")
    public m q;
    @SerializedName("price_desc_extra")
    public n r;
    @SerializedName("order_status_prompt_with_count_down")
    public String s;
    @SerializedName("count_down")
    public long t;
    @SerializedName("order_status_prompt")
    public String u;
    @SerializedName("group_order")
    public com.xunmeng.pinduoduo.order.entity.e v;
    @SerializedName("live_stream")
    public com.xunmeng.pinduoduo.order.entity.i w;
    @SerializedName("order_goods")
    public List<com.xunmeng.pinduoduo.order.entity.l> x;
    public int y;
    @SerializedName("mall")
    public com.xunmeng.pinduoduo.order.entity.j z;
    @SerializedName("combined_order_status")
    @Deprecated
    public int G = -1;
    public transient boolean T = false;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class ExtraInfoValue {
        @SerializedName("required_actions")
        public int action;
        public transient boolean endRequest = true;
        @SerializedName("ertracking_number")
        public String erTrackingNumber;
        @SerializedName("ershipping_id")
        public String ershippingId;
        @SerializedName("extra_map")
        public JsonElement extra;
        public transient boolean hasRequest;
        @SerializedName("message")
        public String message;
        @SerializedName("pointer")
        public String pointer;
        @SerializedName("type")
        public String type;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        @SerializedName("type")

        /* renamed from: a  reason: collision with root package name */
        public int f18726a;
        @SerializedName("components")
        public List<c> b;
        @SerializedName("click_url")
        public String c;
        @SerializedName("metric_info")
        public String d;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b {
        @SerializedName("type")

        /* renamed from: a  reason: collision with root package name */
        public int f18727a;
        @SerializedName("buttonPrompt")
        public String b;
        @SerializedName("color")
        public int c;
        @SerializedName("typeValue")
        public String d;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class c {
        @SerializedName("type")

        /* renamed from: a  reason: collision with root package name */
        public int f18728a;
        @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
        public String b;
        @SerializedName("size")
        public int c;
        @SerializedName("color")
        public String d;
        @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
        public String e;
        @SerializedName("width")
        public int f;
        @SerializedName("height")
        public int g;
        @SerializedName("extend_map")
        public JsonElement h;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class d {
        @SerializedName("type")

        /* renamed from: a  reason: collision with root package name */
        public String f18729a;
        @SerializedName("message")
        public String b;
        @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
        public String c;
        @SerializedName("icon_image")
        public String d;
        @SerializedName("pointer")
        public String e;
        @SerializedName("extra_map")
        public Map<String, String> f;
        @SerializedName("style_type")
        public int g;
        @SerializedName("rich_context")
        public o h;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class e {
        @SerializedName("order_hint")

        /* renamed from: a  reason: collision with root package name */
        public ExtraInfoValue f18730a;
        @SerializedName("spilt_main_order_sn")
        public String b;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class f {
        @SerializedName("height")

        /* renamed from: a  reason: collision with root package name */
        public int f18731a;
        @SerializedName("width")
        public int b;
        @SerializedName("image_url")
        public String c;
        @SerializedName("type")
        public int d;
        @SerializedName("type_value")
        public String e;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class g {
        @SerializedName("tip_type")

        /* renamed from: a  reason: collision with root package name */
        public String f18732a;
        @SerializedName("contents")
        public List<h> b;
        @SerializedName(PayChannel.IconContentVO.TYPE_ICON)
        public i c;
        @SerializedName("metric_info")
        public String d;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class h {
        @SerializedName("color")

        /* renamed from: a  reason: collision with root package name */
        public String f18733a;
        @SerializedName(LiveChatRichSpan.CONTENT_TYPE_CONTENT)
        public String b;
        @SerializedName("font_size")
        public int c;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class i {
        @SerializedName("height")

        /* renamed from: a  reason: collision with root package name */
        public int f18734a;
        @SerializedName("width")
        public int b;
        @SerializedName("picture_url")
        public String c;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class j {
        @SerializedName("height")

        /* renamed from: a  reason: collision with root package name */
        public int f18735a;
        @SerializedName("width")
        public int b;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class k {
        @SerializedName("order_sn")

        /* renamed from: a  reason: collision with root package name */
        public String f18736a;
        @SerializedName("order_goods")
        public List<com.xunmeng.pinduoduo.order.entity.l> b;
        @SerializedName("price_desc")
        public m c;
        @SerializedName("order_tags")
        public List<com.xunmeng.pinduoduo.order.entity.m> d;
        @SerializedName("goods_tags")
        public List<f> e;
        @SerializedName("order_status_prompt")
        public String f;
        @SerializedName("order_status_prompt_color")
        public String g;
        @SerializedName("order_link_url")
        public String h;
        @SerializedName("extra_info")
        public e i;
        @SerializedName("tabs_belong")
        public List<String> j;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class l {
        @SerializedName("type")

        /* renamed from: a  reason: collision with root package name */
        public int f18737a;
        @SerializedName("id")
        public int b;
        @SerializedName("type_value")
        public q c;
        @SerializedName("style")
        public p d;
        @SerializedName("brief_prompt")
        public String e;
        @SerializedName("support_version")
        public String f;
        @SerializedName("metric_info")
        public String g;
        @SerializedName("icon_url")
        public String h;
        @SerializedName("icon_style")
        public j i;
        @SerializedName("order_growth_tip")
        public g j;
        @SerializedName("pop_up_vo")
        public JsonElement k;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class m {
        @SerializedName("prefix")

        /* renamed from: a  reason: collision with root package name */
        public String f18738a;
        @SerializedName("suffix")
        public String b;
        @SerializedName("suffix_style")
        public int c;
        @SerializedName("prefix_style")
        public int d;
        @SerializedName("hide_price")
        public boolean e;
        @SerializedName("suffix_fold")
        public boolean f;
        @SerializedName("pay_promotion_desc")
        public String g;
        @SerializedName("coupon_suffix")
        public boolean h;
        @SerializedName("extra_info")
        public JsonElement i;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class n {
        @SerializedName("goods_desc")

        /* renamed from: a  reason: collision with root package name */
        public String f18739a;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class o {
        @SerializedName("style")

        /* renamed from: a  reason: collision with root package name */
        public int f18740a;
        @SerializedName(LiveChatRichSpan.CONTENT_TYPE_CONTENT)
        public List<com.xunmeng.pinduoduo.api.order.a.a> b;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class p {
        @SerializedName("color")

        /* renamed from: a  reason: collision with root package name */
        public int f18741a;
        @SerializedName("click_type")
        public int b;
        @SerializedName("width")
        public int c;
        @SerializedName("height")
        public int d;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class q {
        @SerializedName("path")

        /* renamed from: a  reason: collision with root package name */
        public String f18742a;
        @SerializedName("param")
        public String b;
        @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
        public String c;
        @SerializedName("msg")
        public String d;
        @SerializedName(ErrorPayload.STYLE_TOAST)
        public String e;
    }

    public boolean Y() {
        if (this.f18725a == 2) {
            return true;
        }
        return false;
    }

    public String Z() {
        com.xunmeng.pinduoduo.order.entity.j jVar = this.z;
        if (jVar != null && jVar.f18761a != null) {
            return this.z.f18761a;
        }
        return com.pushsdk.a.d;
    }

    public int aa() {
        com.xunmeng.pinduoduo.order.entity.e eVar = this.v;
        if (eVar != null && eVar.c != null) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.v.c) >= 4 && this.v.f18753a > 4) {
                return 5;
            }
            return Math.min(com.xunmeng.pinduoduo.aop_defensor.l.u(this.v.c), 4);
        }
        return 0;
    }

    public boolean ab() {
        com.xunmeng.pinduoduo.order.entity.i iVar = this.w;
        if (iVar != null && iVar.b != null) {
            return true;
        }
        return false;
    }

    public String ac() {
        com.xunmeng.pinduoduo.order.entity.i iVar = this.w;
        if (iVar != null && !TextUtils.isEmpty(iVar.b)) {
            if (TextUtils.isEmpty(this.w.h)) {
                return this.w.b;
            }
            return this.w.b + this.w.h;
        }
        return com.pushsdk.a.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return TextUtils.equals(((OrderItem) obj).d, this.d);
        }
        return false;
    }

    public int hashCode() {
        int i2;
        int i3;
        String str = this.d;
        int i4 = 0;
        if (str == null) {
            i2 = 0;
        } else {
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        }
        int i5 = i2 * 31;
        String str2 = this.k;
        if (str2 != null) {
            i3 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
        } else {
            i3 = 0;
        }
        int i6 = (i5 + i3) * 31;
        String str3 = this.d;
        if (str3 != null) {
            i4 = com.xunmeng.pinduoduo.aop_defensor.l.i(str3);
        }
        return i6 + i4;
    }
}
