package com.xunmeng.pinduoduo.mall.entity.combinedOrder;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.mall.c.ac;
import com.xunmeng.pinduoduo.mall.entity.ai;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    @SerializedName("shop_promotion_display_list")

    /* renamed from: a  reason: collision with root package name */
    public List<j> f17585a;
    @SerializedName("best_discount_detail")
    public a b;
    @SerializedName("simply_promotion_dto")
    public JsonObject c;
    @SerializedName("success")
    private boolean l;
    @SerializedName("order_vo")
    private i m;
    @SerializedName("mall_price_map")
    private Map<String, d> n;
    @SerializedName("coupon_prompt_vo")
    private C0724b o;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        @SerializedName("discount_detail_display_list")

        /* renamed from: a  reason: collision with root package name */
        public List<e> f17586a;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class c {
        @SerializedName("amount_text")

        /* renamed from: a  reason: collision with root package name */
        public String f17588a;
        @SerializedName("promotion_name_text")
        public String b;
        @SerializedName("description_text")
        public String c;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class d {
        @SerializedName("batch_sn")

        /* renamed from: a  reason: collision with root package name */
        public String f17589a;
        @SerializedName("promotion_take_info_dto_list")
        public JsonElement b;
        @SerializedName("goods_price")
        private long c;
        @SerializedName("coupon_price")
        private long d;
        @SerializedName("shipping_price")
        private long e;
        @SerializedName("pay_price")
        private long f;
        @SerializedName("can_collect_bills")
        private int g;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class e {
        @SerializedName("detail_text")

        /* renamed from: a  reason: collision with root package name */
        public c f17590a;
        @SerializedName("child_texts")
        public List<c> b;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class f {
        @SerializedName("display_items")

        /* renamed from: a  reason: collision with root package name */
        public List<g> f17591a;

        public List<ai.a> b() {
            if (this.f17591a == null) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            Iterator V = l.V(this.f17591a);
            while (V.hasNext()) {
                g gVar = (g) V.next();
                String str = gVar.f17592a;
                String str2 = gVar.b;
                arrayList.add(new ai.a(str, str2, gVar.c + com.pushsdk.a.d, gVar.d));
            }
            return arrayList;
        }

        public SpannableStringBuilder c(TextView textView, float f) {
            int i;
            SpannableStringBuilder k = b.k(this.f17591a, -1);
            if (textView != null) {
                List<g> list = this.f17591a;
                if (list != null && l.u(list) > 0) {
                    i = ((g) l.y(this.f17591a, 0)).c;
                } else {
                    i = -1;
                }
                textView.setTextSize(1, i);
                float b = com.xunmeng.pinduoduo.aop_defensor.h.b(textView.getPaint(), k.toString());
                while (b > f) {
                    i--;
                    k = b.k(this.f17591a, i);
                    textView.setTextSize(1, i);
                    b = com.xunmeng.pinduoduo.aop_defensor.h.b(textView.getPaint(), k.toString());
                }
            }
            return k;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class g {
        @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)

        /* renamed from: a  reason: collision with root package name */
        public String f17592a;
        @SerializedName("font_color")
        public String b;
        @SerializedName("font_size")
        public int c;
        @SerializedName("display_type")
        public int d;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class h {
        @SerializedName("goods_id")

        /* renamed from: a  reason: collision with root package name */
        public long f17593a;
        @SerializedName("discount_rich_text")
        public f b;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class i {
        @SerializedName("pay_price")
        private long c;
        @SerializedName("coupon_total_discount_display")
        private f d;

        public f b() {
            if (this.d == null) {
                this.d = new f();
            }
            return this.d;
        }

        public long a() {
            return this.c;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class j {
        @SerializedName("mall_id")

        /* renamed from: a  reason: collision with root package name */
        public int f17594a;
        @SerializedName("goods_promotion_display_list")
        public List<h> b;
    }

    public static SpannableStringBuilder j(f fVar) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (fVar == null) {
            return spannableStringBuilder;
        }
        return k(fVar.f17591a, -1);
    }

    public static SpannableStringBuilder k(List<g> list, int i2) {
        int i3;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (list != null && l.u(list) != 0) {
            Iterator V = l.V(list);
            int i4 = 0;
            int i5 = 0;
            while (V.hasNext()) {
                g gVar = (g) V.next();
                if (gVar != null) {
                    String str = gVar.f17592a;
                    String str2 = gVar.b;
                    if (i2 > -1) {
                        i3 = i2;
                    } else {
                        i3 = gVar.c;
                    }
                    if (str != null && str2 != null) {
                        if (i4 == 0) {
                            str = str + " ";
                        }
                        spannableStringBuilder.append((CharSequence) str);
                        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(i3)), i5, l.m(str) + i5, 17);
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(ac.b(str2)), i5, l.m(str) + i5, 33);
                        i5 += l.m(str);
                        i4++;
                    }
                }
            }
        }
        return spannableStringBuilder;
    }

    public String d() {
        Map<String, d> map = this.n;
        if (map != null) {
            for (Map.Entry<String, d> entry : map.entrySet()) {
                if (entry != null && entry.getValue() != null && !TextUtils.isEmpty(entry.getValue().f17589a)) {
                    return entry.getValue().f17589a;
                }
            }
            return null;
        }
        return null;
    }

    public JSONArray e() {
        Map<String, d> map = this.n;
        if (map != null) {
            for (Map.Entry<String, d> entry : map.entrySet()) {
                if (entry != null && entry.getValue() != null) {
                    return JSONFormatUtils.d(entry.getValue().b);
                }
            }
            return null;
        }
        return null;
    }

    public i i() {
        if (this.m == null) {
            this.m = new i();
        }
        return this.m;
    }

    public boolean h() {
        if (g()) {
            return true;
        }
        return false;
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.mall.entity.combinedOrder.b$b  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0724b {
        @SerializedName("buy_more_amount")

        /* renamed from: a  reason: collision with root package name */
        public long f17587a;
        @SerializedName("discount_vo")
        private f c;

        public f b() {
            return this.c;
        }
    }

    public C0724b f() {
        return this.o;
    }

    public boolean g() {
        return this.l;
    }
}
