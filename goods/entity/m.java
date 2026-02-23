package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.entity.IconTag;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class m {
    @SerializedName("prefix_tag")

    /* renamed from: a  reason: collision with root package name */
    public IconTag f15813a;
    @SerializedName(PayChannel.IconContentVO.TYPE_ICON)
    public String b;
    @SerializedName("title")
    private List<l> d;

    public List<l> c() {
        return this.d;
    }
}
