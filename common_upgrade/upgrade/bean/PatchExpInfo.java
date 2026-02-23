package com.xunmeng.pinduoduo.common_upgrade.upgrade.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PatchExpInfo implements Serializable {
    @SerializedName("ab_clear")
    public boolean abClear;
    @SerializedName("ab_exp_vids")
    public List<Long> abExpVids;
    @SerializedName("ab_hit_vid")
    public long abHitVid;
    @SerializedName("ab_key")
    public String abKey;
    @SerializedName("ab_ref_vids")
    public List<Long> abRefVids;

    public String toString() {
        return "PatchExp{abKey='" + this.abKey + "', abHitVid=" + this.abHitVid + ", abClear=" + this.abClear + ", abExpVids=" + this.abExpVids + ", abRefVids=" + this.abRefVids + '}';
    }
}
