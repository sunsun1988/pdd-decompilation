package com.xunmeng.pinduoduo.popup.highlayer.model;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddlivescene.view.manager.h;
import com.xunmeng.pinduoduo.favbase.n.w;
import com.xunmeng.pinduoduo.pddplaycontrol.data.LivePlayUrlEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ViewInfoModel {
    @SerializedName(h.f5246a)
    public int h;
    @SerializedName(w.f15212a)
    public int w;
    @SerializedName(LivePlayUrlEntity.PLUS_SIGN)
    public int x;
    @SerializedName("y")
    public int y;

    public String toString() {
        return "ViewInfoModel{x=" + this.x + ", y=" + this.y + ", w=" + this.w + ", h=" + this.h + '}';
    }
}
