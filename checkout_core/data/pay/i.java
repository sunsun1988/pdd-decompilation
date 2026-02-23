package com.xunmeng.pinduoduo.checkout_core.data.pay;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.sku_service.entity.DisplayItem;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i {
    @SerializedName("channel")

    /* renamed from: a  reason: collision with root package name */
    public String f13201a;
    @SerializedName("default_selected")
    public boolean b;
    @SerializedName("pay_channel_protocol_vo")
    public h c;
    @SerializedName("group_bottom_content")
    private List<DisplayItem> e;
    @SerializedName("group_sub_content")
    private List<DisplayItem> f;

    public List<DisplayItem> d() {
        return this.e;
    }
}
