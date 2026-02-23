package com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.c;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    @SerializedName("settle_tips")
    private List<C0874a> b;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0874a {
        @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)

        /* renamed from: a  reason: collision with root package name */
        public String f21500a;
        @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
        public String b;
        @SerializedName("type")
        public int c;
    }

    public List<C0874a> a() {
        return this.b;
    }
}
