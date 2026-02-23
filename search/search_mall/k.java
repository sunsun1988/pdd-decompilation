package com.xunmeng.pinduoduo.search.search_mall;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class k {
    @SerializedName("point_list")
    private List<d> c;
    @SerializedName("track_data")
    private JsonElement d;

    public List<d> a() {
        List<d> list = this.c;
        if (list != null) {
            if (l.u(list) > 3) {
                this.c = this.c.subList(0, 3);
            }
        } else {
            this.c = Collections.emptyList();
        }
        return this.c;
    }

    public JsonElement b() {
        return this.d;
    }
}
