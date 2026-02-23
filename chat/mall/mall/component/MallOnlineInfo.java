package com.xunmeng.pinduoduo.chat.mall.mall.component;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MallOnlineInfo {
    @SerializedName("conv_uid")
    public String convUid;
    @SerializedName("show_text")
    public String showText;
    @SerializedName("time_stamp")
    public String timeStamp;

    public MallOnlineInfo(String str, String str2, String str3) {
        this.convUid = str;
        this.showText = str2;
        this.timeStamp = str3;
    }
}
