package com.xunmeng.pinduoduo.search.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20125a;
    @SerializedName("coupon_id")
    private String f;
    @SerializedName("coupon_id_list")
    private List<String> g;
    @SerializedName("coupon_icon")
    private a h;
    @SerializedName("coupon_text")
    private b i;
    @SerializedName("coupon_end_time")
    private C0827c j;

    public List<String> b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f20125a, false, 22703);
        if (c.f1422a) {
            return (List) c.b;
        }
        List<String> list = this.g;
        if ((list == null || list.isEmpty()) && this.f != null) {
            ArrayList arrayList = new ArrayList(1);
            this.g = arrayList;
            arrayList.add(this.f);
        }
        return this.g;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
        private String d;
        @SerializedName("height")
        private int e;
        @SerializedName("width")
        private int f;

        public String a() {
            return this.d;
        }

        public int b() {
            return this.e;
        }

        public int c() {
            return this.f;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b {
        @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
        private String c;
        @SerializedName("color")
        private String d;

        public String a() {
            return this.c;
        }

        public String b() {
            return this.d;
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.search.entity.c$c  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0827c {
        @SerializedName("color")
        private String c;
        @SerializedName("time")
        private long d;

        public long a() {
            return this.d;
        }

        public String b() {
            return this.c;
        }
    }

    public a c() {
        return this.h;
    }

    public b d() {
        return this.i;
    }

    public C0827c e() {
        return this.j;
    }
}
