package com.xunmeng.pinduoduo.social.mall.entity;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallMomentListData {
    @SerializedName("broadcast_list")
    private List<RecMallMoment> broadcastList;
    @SerializedName("has_more")
    private boolean hasMore;
    private transient boolean isFold;
    private transient int pageIndex;

    public List<RecMallMoment> getBroadcastList() {
        if (this.broadcastList == null) {
            this.broadcastList = new ArrayList(0);
        }
        return this.broadcastList;
    }

    public void setBroadcastList(List<RecMallMoment> list) {
        this.broadcastList = list;
    }

    public void setFold(boolean z) {
        this.isFold = z;
    }

    public void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public void setPageIndex(int i) {
        this.pageIndex = i;
    }

    public int getPageIndex() {
        return this.pageIndex;
    }

    public boolean isFold() {
        return this.isFold;
    }

    public boolean isHasMore() {
        return this.hasMore;
    }
}
