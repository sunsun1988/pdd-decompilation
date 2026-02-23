package com.xunmeng.pinduoduo.favbase.entity;

import com.google.gson.annotations.SerializedName;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g {
    @SerializedName("back_ground")

    /* renamed from: a  reason: collision with root package name */
    public String f15064a;
    @SerializedName("link")
    private String c;
    @SerializedName("display_items")
    private List<f> d;

    public List<f> b() {
        List<f> list = this.d;
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }
}
