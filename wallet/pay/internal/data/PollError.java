package com.xunmeng.pinduoduo.wallet.pay.internal.data;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PollError implements Serializable {
    @SerializedName("bind_id")
    public String bindId;
    @SerializedName(Consts.ERROR_MSG)
    public String errorMsg;
    @SerializedName("jump_type")
    public int jumpType;
    @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
    public String url;
}
