package com.xunmeng.pinduoduo.goods.entity.bubble;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.goods.entity.l;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    @SerializedName("type")

    /* renamed from: a  reason: collision with root package name */
    public int f15795a;
    @SerializedName("display_element_list")
    private List<C0663a> c;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.goods.entity.bubble.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0663a {
        @SerializedName(PayChannel.IconContentVO.TYPE_ICON)

        /* renamed from: a  reason: collision with root package name */
        public b f15796a;
        @SerializedName("content_rich")
        public l b;
        @SerializedName("count_down")
        public C0664a c;

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.goods.entity.bubble.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static class C0664a {
            @SerializedName("end_time")

            /* renamed from: a  reason: collision with root package name */
            public long f15797a;
            @SerializedName("color")
            public String b;
            @SerializedName("font")
            public int c;
            @SerializedName("prefix")
            public l d;
            @SerializedName("suffix")
            public l e;
        }

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.goods.entity.bubble.a$a$b */
        /* loaded from: classes4.dex */
        public static class b {
            @SerializedName("height")

            /* renamed from: a  reason: collision with root package name */
            public int f15798a;
            @SerializedName("width")
            public int b;
            @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
            public String c;
            @SerializedName("radius")
            public int d;
        }

        public C0663a(b bVar, l lVar, C0664a c0664a) {
            this.f15796a = bVar;
            this.b = lVar;
            this.c = c0664a;
        }
    }

    public List<C0663a> b() {
        return this.c;
    }
}
