package com.xunmeng.pinduoduo.timeline.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentsMallListResponse {
    @SerializedName("has_more")
    private boolean hasMore;
    @SerializedName("mall_list")
    private List<Moment.Mall> mallList;
    @SerializedName("offset")
    private int offset;

    public List<Moment.Mall> getMallList() {
        if (this.mallList == null) {
            this.mallList = new ArrayList(0);
        }
        return this.mallList;
    }

    public void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public void setMallList(List<Moment.Mall> list) {
        this.mallList = list;
    }

    public void setOffset(int i) {
        this.offset = i;
    }

    public int getOffset() {
        return this.offset;
    }

    public boolean isHasMore() {
        return this.hasMore;
    }
}
