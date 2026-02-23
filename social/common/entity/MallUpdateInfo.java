package com.xunmeng.pinduoduo.social.common.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallUpdateInfo {
    @SerializedName("goods_list")
    private List<Moment.Goods> goodsList;
    @SerializedName("guide_type")
    private int guideType;
    @SerializedName("is_fav")
    private Boolean isFav;
    @SerializedName("jump_url")
    private String jumpUrl;
    @SerializedName("mall_id")
    private long mallId;
    @SerializedName("multi_media_list")
    private List<MediaBrief> multiMediaList;
    @SerializedName("share_timestamp")
    private long shareTimeStamp;
    @SerializedName("share_time_style")
    private int shareTimeStyle;

    public List<Moment.Goods> getGoodsList() {
        if (this.goodsList == null) {
            this.goodsList = new ArrayList(0);
        }
        return this.goodsList;
    }

    public List<MediaBrief> getMultiMediaList() {
        if (this.multiMediaList == null) {
            this.multiMediaList = new ArrayList(0);
        }
        return this.multiMediaList;
    }

    public void setFav(Boolean bool) {
        this.isFav = bool;
    }

    public void setGoodsList(List<Moment.Goods> list) {
        this.goodsList = list;
    }

    public void setJumpUrl(String str) {
        this.jumpUrl = str;
    }

    public void setMallId(long j) {
        this.mallId = j;
    }

    public void setMultiMediaList(List<MediaBrief> list) {
        this.multiMediaList = list;
    }

    public void setShareTimeStamp(long j) {
        this.shareTimeStamp = j;
    }

    public Boolean getFav() {
        return this.isFav;
    }

    public int getGuideType() {
        return this.guideType;
    }

    public String getJumpUrl() {
        return this.jumpUrl;
    }

    public long getMallId() {
        return this.mallId;
    }

    public long getShareTimeStamp() {
        return this.shareTimeStamp;
    }

    public int getShareTimeStyle() {
        return this.shareTimeStyle;
    }
}
