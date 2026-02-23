package com.xunmeng.pinduoduo.personal_center.popup;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.interfaces.n;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b implements n {
    @SerializedName("width")

    /* renamed from: a  reason: collision with root package name */
    public int f19197a;
    @SerializedName("height")
    public int b;
    @SerializedName("image_url")
    public String c;
    @SerializedName("page_url")
    public String d;
    @SerializedName("show_start_time")
    public long e;
    @SerializedName("show_end_time")
    public long f;
    @SerializedName("bottom_margin")
    public int g;
    @SerializedName("scroll_page_ratio")
    public String h;

    public String toString() {
        return "ActivityElementConfigData{'image_url='" + this.c + "', page_url='" + this.d + "'}";
    }

    @Override // com.xunmeng.pinduoduo.interfaces.n
    public boolean checkValid() {
        boolean z;
        long currentTimeMillis = System.currentTimeMillis();
        boolean z2 = false;
        if (currentTimeMillis >= this.e && currentTimeMillis < this.f) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = !TextUtils.isEmpty(this.c);
        if (z && z3) {
            z2 = true;
        }
        Logger.logI("PromotionDataEntity", "checkValid time_ok=" + z + " image_url=" + this.c, "0");
        return z2;
    }
}
