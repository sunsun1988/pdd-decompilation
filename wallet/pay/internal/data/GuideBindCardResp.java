package com.xunmeng.pinduoduo.wallet.pay.internal.data;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class GuideBindCardResp implements Serializable {
    @SerializedName("promotion_value")
    public String promotionValue;
    @SerializedName("top_main_title")
    public String title;

    public boolean isPromotionStyleInfoValid() {
        if (!TextUtils.isEmpty(this.title) && !TextUtils.isEmpty(this.promotionValue)) {
            return true;
        }
        return false;
    }
}
