package com.xunmeng.pinduoduo.classification.entity;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class TabListResponse implements Serializable {
    private static final long serialVersionUID = -8047246979545395768L;
    @SerializedName("activity_list")
    private List<k> bannerList;
    @SerializedName("link_id")
    private String linkId;
    @SerializedName("opt_abstract")
    private List<PrimaryClassification> list;

    public static boolean isValid(TabListResponse tabListResponse) {
        if (tabListResponse != null && !tabListResponse.getList().isEmpty()) {
            return true;
        }
        return false;
    }

    public List<PrimaryClassification> getList() {
        List<PrimaryClassification> list = this.list;
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }

    public void setList(List<PrimaryClassification> list) {
        this.list = list;
    }

    public List<k> getBannerList() {
        return this.bannerList;
    }

    public String getLinkId() {
        return this.linkId;
    }
}
