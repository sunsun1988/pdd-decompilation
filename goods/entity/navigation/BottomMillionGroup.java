package com.xunmeng.pinduoduo.goods.entity.navigation;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class BottomMillionGroup {
    @SerializedName("avatar_list")
    private List<AvatarData> avatarList;
    @SerializedName("countdown_end_time")
    private long countdownEndTime;
    @SerializedName("purchase_button_desc")
    private String purchaseButtonDesc;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class AvatarData {
        @SerializedName("avatar_url")
        private String avatarUrl;

        public String getAvatarUrl() {
            return this.avatarUrl;
        }
    }

    public List<AvatarData> getAvatarList() {
        return this.avatarList;
    }

    public long getCountdownEndTime() {
        return this.countdownEndTime;
    }

    public String getPurchaseButtonDesc() {
        return this.purchaseButtonDesc;
    }
}
