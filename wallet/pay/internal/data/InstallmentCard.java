package com.xunmeng.pinduoduo.wallet.pay.internal.data;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.wallet.common.card.CardInfo;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class InstallmentCard extends CardInfo {
    @SerializedName("display_msg_list")
    public List<String> displayMsgList;
    @SerializedName(PayChannel.IconContentVO.TYPE_ICON)
    private String icon;
    @SerializedName("selected")
    private int selected;

    public boolean isSelected() {
        if (this.selected == 1) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.CardInfo
    public String toString() {
        return JSONFormatUtils.toJson(this);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.CardInfo
    public String getIconUrl() {
        return this.icon;
    }
}
