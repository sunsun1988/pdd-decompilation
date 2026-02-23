package com.xunmeng.pinduoduo.favbase.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {
    @SerializedName(Consts.ERRPR_CODE)

    /* renamed from: a  reason: collision with root package name */
    public String f15061a;
    @SerializedName(Consts.ERROR_MSG)
    public String b;
    @SerializedName("opt_items")
    private List<d> d;

    public List<d> c() {
        List<d> list = this.d;
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }
}
