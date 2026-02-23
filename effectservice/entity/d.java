package com.xunmeng.pinduoduo.effectservice.entity;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    @SerializedName("datas")
    private List<VideoEffectData> d;
    @SerializedName("has_more")
    private boolean e;

    public List<VideoEffectData> a() {
        if (this.d == null) {
            this.d = new ArrayList();
        }
        return this.d;
    }

    public void b(List<VideoEffectData> list) {
        this.d = list;
    }

    public void c(boolean z) {
        this.e = z;
    }
}
