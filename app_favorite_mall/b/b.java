package com.xunmeng.pinduoduo.app_favorite_mall.b;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    @SerializedName("goods_price_map")
    private Map<String, PriceInfo> d;
    @SerializedName("success")
    private boolean e;
    @SerializedName(Consts.ERRPR_CODE)
    private long f;

    public Map<String, PriceInfo> a() {
        if (this.d == null) {
            this.d = new HashMap();
        }
        return this.d;
    }

    public boolean c() {
        if (this.f == 40002) {
            return true;
        }
        return false;
    }

    public long b() {
        return this.f;
    }
}
