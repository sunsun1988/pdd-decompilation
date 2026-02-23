package com.xunmeng.pinduoduo.market_base_page.bean;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    @SerializedName("red_packet_trans")

    /* renamed from: a  reason: collision with root package name */
    public String f18087a;
    @SerializedName("origin_text")
    public String b;
    @SerializedName("render_text")
    public String c;
    @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
    public String d;

    public boolean e() {
        String str = this.c;
        if (str != null && !TextUtils.isEmpty(str) && this.c.startsWith("==")) {
            return true;
        }
        return false;
    }

    public boolean f() {
        if (!TextUtils.isEmpty(this.b) && !TextUtils.isEmpty(this.c)) {
            return false;
        }
        return true;
    }
}
