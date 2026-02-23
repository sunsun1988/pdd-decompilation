package com.xunmeng.pinduoduo.effectservice.entity;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class VideoEffectTabResult {
    @SerializedName("result")
    private List<VideoEffectTabData> result;

    public List<VideoEffectTabData> getResult() {
        if (this.result == null) {
            this.result = new ArrayList(0);
        }
        return this.result;
    }

    public void setResult(List<VideoEffectTabData> list) {
        this.result = list;
    }
}
