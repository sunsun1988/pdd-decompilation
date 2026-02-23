package com.xunmeng.pinduoduo.timeline.moment_list.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    @SerializedName("detail_timelines")

    /* renamed from: a  reason: collision with root package name */
    List<Moment> f23754a;
    @SerializedName("cursor")
    public String b;
    @SerializedName("has_more")
    public boolean c;

    public List<Moment> d() {
        if (this.f23754a == null) {
            this.f23754a = new ArrayList(0);
        }
        return this.f23754a;
    }
}
