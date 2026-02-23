package com.xunmeng.pinduoduo.mall.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.api_router.PageUrlJoint;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallRecommendMallInfo {
    private int index;
    @SerializedName("jump_tip")
    private String jumpTip;
    @SerializedName("jump_tip_with_user_num")
    private String jumpTipWithNum;
    @SerializedName("link")
    private String link;
    @SerializedName("mall_list")
    private List<RecommendMallInfo> mallInfos;
    @SerializedName("rec_item_type")
    private int recItemType;
    @SerializedName("recommend_user_image_list")
    private List<String> userImageList;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class RecommendMallInfo {
        @SerializedName("mall_goods")
        private List<MallGoods> mallGoods;

        public RecommendMallInfo() {
        }

        public void setMallGoods(List<MallGoods> list) {
            this.mallGoods = list;
        }

        public List<MallGoods> getMallGoods() {
            return this.mallGoods;
        }
    }

    public String getLink(String str) {
        String str2 = this.link;
        if (!TextUtils.isEmpty(str) && !this.link.contains("msn")) {
            return PageUrlJoint.pageUrlWithSuffix(this.link) + "msn=" + str;
        }
        return str2;
    }

    public void setIndex(int i) {
        this.index = i;
    }

    public void setJumpTip(String str) {
        this.jumpTip = str;
    }

    public void setJumpTipWithNum(String str) {
        this.jumpTipWithNum = str;
    }

    public void setLink(String str) {
        this.link = str;
    }

    public void setMallInfos(List<RecommendMallInfo> list) {
        this.mallInfos = list;
    }

    public void setRecItemType(int i) {
        this.recItemType = i;
    }

    public void setUserImageList(List<String> list) {
        this.userImageList = list;
    }

    public int getIndex() {
        return this.index;
    }

    public String getJumpTip() {
        return this.jumpTip;
    }

    public String getJumpTipWithNum() {
        return this.jumpTipWithNum;
    }

    public List<RecommendMallInfo> getMallInfos() {
        return this.mallInfos;
    }

    public int getRecItemType() {
        return this.recItemType;
    }

    public List<String> getUserImageList() {
        return this.userImageList;
    }
}
