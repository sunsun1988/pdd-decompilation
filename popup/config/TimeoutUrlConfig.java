package com.xunmeng.pinduoduo.popup.config;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class TimeoutUrlConfig {
    @SerializedName("timeout")
    public int timeout = 5000;
    @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
    public String url;
}
