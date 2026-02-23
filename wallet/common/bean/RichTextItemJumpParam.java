package com.xunmeng.pinduoduo.wallet.common.bean;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class RichTextItemJumpParam implements Serializable {
    @SerializedName("biz_type")
    public String bizType;
    @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
    public String url;
}
