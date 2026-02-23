package com.xunmeng.pinduoduo.favbase.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.entity.IconTag;
import com.xunmeng.pinduoduo.favbase.n.n;
import com.xunmeng.pinduoduo.favbase.n.t;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MallInfo {
    @SerializedName("mall_full_back_tag_list")
    private List<MergePayTag> mallFullBackList;
    @SerializedName("mall_icons")
    private List<IconTag> mallIcons;
    @SerializedName("mall_id")
    private String mallId;
    @SerializedName("mall_logo")
    private String mallLogo;
    @SerializedName("mall_name")
    private String mallName;
    @SerializedName("mall_router_info")
    private RouterInfo mallRouterInfo;
    @SerializedName("mall_tag_list")
    private List<MergePayTag> mallTagList;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class RouterInfo {
        @SerializedName("pdd_router")
        public String pddRouter = com.pushsdk.a.d;
        @SerializedName("pdd_router_name")
        public String pddRouterName = com.pushsdk.a.d;

        public RouterInfo() {
        }

        public boolean isBrandStore() {
            if (!TextUtils.isEmpty(this.pddRouter) && !TextUtils.isEmpty(this.pddRouterName)) {
                return true;
            }
            return false;
        }

        public String toString() {
            return "RouterInfo{pddRouter='" + this.pddRouter + "', pddRouterName='" + this.pddRouterName + "'}";
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class MergePayTag implements n.c {
        @SerializedName("tag_desc")
        String tagDesc;

        @Override // com.xunmeng.pinduoduo.favbase.n.n.c
        public String getBackgroundColor() {
            return t.c(this);
        }

        @Override // com.xunmeng.pinduoduo.favbase.n.n.c
        public int getDisplayType() {
            return t.b(this);
        }

        @Override // com.xunmeng.pinduoduo.favbase.n.n.c
        public int getIconHeight() {
            return t.i(this);
        }

        @Override // com.xunmeng.pinduoduo.favbase.n.n.c
        public String getIconUrl() {
            return t.g(this);
        }

        @Override // com.xunmeng.pinduoduo.favbase.n.n.c
        public int getIconWidth() {
            return t.h(this);
        }

        @Override // com.xunmeng.pinduoduo.favbase.n.n.c
        public String getLink() {
            return t.d(this);
        }

        @Override // com.xunmeng.pinduoduo.favbase.n.n.c
        public int getTagType() {
            return t.a(this);
        }

        @Override // com.xunmeng.pinduoduo.favbase.n.n.c
        public String getTextClickColor() {
            return t.f(this);
        }

        @Override // com.xunmeng.pinduoduo.favbase.n.n.c
        public String getTextColor() {
            return t.e(this);
        }

        @Override // com.xunmeng.pinduoduo.favbase.n.n.c
        public String desc() {
            return this.tagDesc;
        }
    }

    public List<MergePayTag> getMallFullBackList() {
        if (this.mallFullBackList == null) {
            this.mallFullBackList = Collections.emptyList();
        }
        return this.mallFullBackList;
    }

    public List<IconTag> getMallIcons() {
        if (this.mallIcons == null) {
            this.mallIcons = Collections.emptyList();
        }
        return this.mallIcons;
    }

    public String getMallId() {
        return StringUtil.getNonNullString(this.mallId);
    }

    public String getMallLogo() {
        return StringUtil.getNonNullString(this.mallLogo);
    }

    public String getMallName() {
        return StringUtil.getNonNullString(this.mallName);
    }

    public RouterInfo getMallRouterInfo() {
        if (this.mallRouterInfo == null) {
            this.mallRouterInfo = new RouterInfo();
        }
        return this.mallRouterInfo;
    }

    public List<MergePayTag> getMallTagList() {
        if (this.mallTagList == null) {
            this.mallTagList = Collections.emptyList();
        }
        return this.mallTagList;
    }
}
