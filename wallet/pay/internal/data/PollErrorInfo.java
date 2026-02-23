package com.xunmeng.pinduoduo.wallet.pay.internal.data;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PollErrorInfo implements Serializable {
    @SerializedName("banner_error_msg")
    public String bannerErrorMsg;
    @SerializedName("error_code_list")
    public List<PollError> errorCodeList;
}
