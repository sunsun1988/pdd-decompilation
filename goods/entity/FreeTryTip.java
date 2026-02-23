package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class FreeTryTip {
    @SerializedName("desc")
    private String desc;
    @SerializedName(PayChannel.IconContentVO.TYPE_ICON)
    private String icon;
    @SerializedName("jump_order_params")
    private Map<String, String> jumpOrderParams;
    @SerializedName("jump_order_text")
    private String jumpOrderText;

    public String getDesc() {
        return this.desc;
    }

    public String getIcon() {
        return this.icon;
    }

    public Map<String, String> getJumpOrderParams() {
        return this.jumpOrderParams;
    }

    public String getJumpOrderText() {
        return this.jumpOrderText;
    }
}
