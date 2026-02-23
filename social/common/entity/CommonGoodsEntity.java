package com.xunmeng.pinduoduo.social.common.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.q;
import com.xunmeng.pinduoduo.entity.IconTag;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class CommonGoodsEntity {
    @SerializedName("ad")
    private String ad;
    private transient boolean descriptionAdapted;
    @SerializedName("description_text")
    private String descriptionText;
    @SerializedName("goods_card_info")
    private Moment.Goods goodsInfo;
    private transient int index;
    @SerializedName("middle_tag_list")
    private List<MiddleIconTag> middleIconTagList;
    @SerializedName(alternate = {"i_rec"}, value = "p_rec")
    private String pRec;
    @SerializedName("recommend_btn_text")
    private String recommendBtnText;
    @SerializedName("tag_info")
    private TagInfo tagInfo;
    @SerializedName("bought_user_info_list")
    private List<User> userList;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class MiddleIconTag extends IconTag {
        @SerializedName("font_color")
        private String fontColor;
        @SerializedName("font_size")
        private int fontSize;
        @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
        private String text;

        public boolean hasTextTag() {
            if (!TextUtils.isEmpty(this.text) && this.fontSize != 0 && !TextUtils.isEmpty(this.fontColor)) {
                return true;
            }
            return false;
        }

        public boolean hasImageTag() {
            if (!TextUtils.isEmpty(getUrl()) && getWidth() != 0 && getHeight() != 0) {
                return true;
            }
            return false;
        }

        public void setFontColor(String str) {
            this.fontColor = str;
        }

        public void setFontSize(int i) {
            this.fontSize = i;
        }

        public void setText(String str) {
            this.text = str;
        }

        public String getFontColor() {
            return this.fontColor;
        }

        public int getFontSize() {
            return this.fontSize;
        }

        public String getText() {
            return this.text;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class TagInfo {
        @SerializedName("avatar_list")
        private List<String> avatarList;
        @SerializedName("can_follow_buy")
        private boolean canFollowBuy;
        @SerializedName("first_scid")
        private String firstScid;
        @SerializedName("review_text")
        private String reviewText;
        @SerializedName("tag_text")
        private String tagText;

        public List<String> getAvatarList() {
            if (this.avatarList == null) {
                this.avatarList = new ArrayList(0);
            }
            return this.avatarList;
        }

        public void setAvatarList(List<String> list) {
            this.avatarList = list;
        }

        public void setCanFollowBuy(boolean z) {
            this.canFollowBuy = z;
        }

        public void setFirstScid(String str) {
            this.firstScid = str;
        }

        public void setReviewText(String str) {
            this.reviewText = str;
        }

        public void setTagText(String str) {
            this.tagText = str;
        }

        public String getFirstScid() {
            return this.firstScid;
        }

        public String getReviewText() {
            return this.reviewText;
        }

        public String getTagText() {
            return this.tagText;
        }

        public boolean isCanFollowBuy() {
            return this.canFollowBuy;
        }
    }

    private String getGoodsId() {
        Moment.Goods goods = this.goodsInfo;
        if (goods != null) {
            return goods.getGoodsId();
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return q.a(getGoodsId(), ((CommonGoodsEntity) obj).getGoodsId());
        }
        return false;
    }

    public String getAd() {
        String str = this.ad;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public List<MiddleIconTag> getMiddleIconTagList() {
        if (this.middleIconTagList == null) {
            this.middleIconTagList = new ArrayList(0);
        }
        return this.middleIconTagList;
    }

    public List<User> getUserList() {
        if (this.userList == null) {
            this.userList = new ArrayList(0);
        }
        return this.userList;
    }

    public String getpRec() {
        String str = this.pRec;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public void setAd(String str) {
        this.ad = str;
    }

    public void setDescriptionAdapted(boolean z) {
        this.descriptionAdapted = z;
    }

    public void setDescriptionText(String str) {
        this.descriptionText = str;
    }

    public void setGoodsInfo(Moment.Goods goods) {
        this.goodsInfo = goods;
    }

    public void setIndex(int i) {
        this.index = i;
    }

    public void setMiddleIconTagList(List<MiddleIconTag> list) {
        this.middleIconTagList = list;
    }

    public void setRecommendBtnText(String str) {
        this.recommendBtnText = str;
    }

    public void setTagInfo(TagInfo tagInfo) {
        this.tagInfo = tagInfo;
    }

    public void setUserList(List<User> list) {
        this.userList = list;
    }

    public void setpRec(String str) {
        this.pRec = str;
    }

    public String getDescriptionText() {
        return this.descriptionText;
    }

    public Moment.Goods getGoodsInfo() {
        return this.goodsInfo;
    }

    public int getIndex() {
        return this.index;
    }

    public String getRecommendBtnText() {
        return this.recommendBtnText;
    }

    public TagInfo getTagInfo() {
        return this.tagInfo;
    }

    public boolean isDescriptionAdapted() {
        return this.descriptionAdapted;
    }
}
