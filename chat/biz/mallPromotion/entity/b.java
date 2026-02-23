package com.xunmeng.pinduoduo.chat.biz.mallPromotion.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.mallsdk.entity.ChatIcon;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    @SerializedName("type")

    /* renamed from: a  reason: collision with root package name */
    public int f9564a;
    @SerializedName("goods_info_list")
    public List<PromotionEntity> b;
    @SerializedName("title")
    public a c;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {
        @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)

        /* renamed from: a  reason: collision with root package name */
        public String f9565a;
        @SerializedName(PayChannel.IconContentVO.TYPE_ICON)
        public ChatIcon b;
    }

    public boolean d() {
        List<PromotionEntity> list = this.b;
        if (list != null && l.u(list) > 0 && this.f9564a == 5) {
            return true;
        }
        return false;
    }
}
