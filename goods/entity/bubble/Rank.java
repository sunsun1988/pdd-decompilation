package com.xunmeng.pinduoduo.goods.entity.bubble;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.entity.StyleTextEntity;
import com.xunmeng.pinduoduo.goods.entity.h;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.io.Serializable;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class Rank implements Serializable {
    @SerializedName(PayChannel.IconContentVO.TYPE_ICON)
    private String icon;
    @SerializedName("imp_tracks")
    private List<h> impTracks;
    @SerializedName("rank_desc_v2")
    private List<StyleTextEntity> rankDescList;

    public String getIcon() {
        return this.icon;
    }

    public List<h> getImpTracks() {
        return this.impTracks;
    }

    public List<StyleTextEntity> getRankDescList() {
        return this.rankDescList;
    }
}
