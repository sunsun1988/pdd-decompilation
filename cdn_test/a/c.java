package com.xunmeng.pinduoduo.cdn_test.a;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c extends b {
    @SerializedName("auth")
    public int b;
    @SerializedName("ticket")
    public String c;
    @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
    public String d;
    @SerializedName("params")
    public Map<String, String> e;
}
