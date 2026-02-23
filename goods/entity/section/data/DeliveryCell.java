package com.xunmeng.pinduoduo.goods.entity.section.data;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class DeliveryCell {
    @SerializedName("delivery_time_rich")
    private List<JsonElement> deliveryTimeRich;
    @SerializedName("dialog")
    private JsonElement dialog;
    @SerializedName("dialog_title")
    private String dialogTitle;
    @SerializedName(PayChannel.IconContentVO.TYPE_ICON)
    private String icon;
    @SerializedName("main_text")
    private String mainText;
    @SerializedName("sub_text")
    private String subText;
    @SerializedName("sub_text_small")
    private String subTextSmall;

    public List<JsonElement> getDeliveryTimeRich() {
        return this.deliveryTimeRich;
    }

    public JsonElement getDialog() {
        return this.dialog;
    }

    public String getDialogTitle() {
        return this.dialogTitle;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getMainText() {
        return this.mainText;
    }

    public String getSubText() {
        return this.subText;
    }

    public String getSubTextSmall() {
        return this.subTextSmall;
    }
}
