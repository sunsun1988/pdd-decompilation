package com.xunmeng.pinduoduo.timeline.redenvelope.entity;

import com.android.efix.d;
import com.android.efix.e;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.timeline.entity.Mall;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ReceiveRedEnvelopeInfo {
    public static com.android.efix.a efixTag;
    @SerializedName("opened_amount")
    private int amount;
    @SerializedName("bubble_text")
    private String bubbleText;
    @SerializedName("deduct_type")
    private int deductType;
    @SerializedName("follow_buy_user")
    private BaseUser followBuyUser;
    @SerializedName("double_amount_re")
    private boolean isDoubleAmountRe;
    @SerializedName("lego_detail_page")
    private boolean legoDetailPage;
    @SerializedName("mall_info")
    private Mall mall;
    @SerializedName("medal_guide_info")
    private a medalGuideInfo;
    @SerializedName("opened_count")
    private int openedCount;
    @SerializedName("opened_list")
    private List<OpenedUser> openedUserList;
    @SerializedName("owner_info")
    private BaseUser owner;
    @SerializedName("pxq_algos")
    private String pxqAlgos;
    @SerializedName("pxq_jump_page")
    private String pxqJumpPage;
    @SerializedName("quick_comment_list")
    private List<String> quickCommentList;
    @SerializedName("has_like")
    private boolean quote;
    @SerializedName(alternate = {"open_result"}, value = "receive_result")
    private int receiveResult = -1;
    @SerializedName("red_envelope_type")
    private int redEnvelopeType;
    @SerializedName("source_info")
    private SourceInfo sourceInfo;
    @SerializedName("source_storage_type")
    private int sourceStorageType;
    @SerializedName("top_card_info")
    private TopCardInfo topCardInfo;
    @SerializedName("total_count")
    private int totalCount;

    public static boolean checkTypeValid(ReceiveRedEnvelopeInfo receiveRedEnvelopeInfo) {
        e c = d.c(new Object[]{receiveRedEnvelopeInfo}, null, efixTag, true, 17425);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (receiveRedEnvelopeInfo == null || receiveRedEnvelopeInfo.getReceiveResult() == 6 || receiveRedEnvelopeInfo.getReceiveResult() == 7 || receiveRedEnvelopeInfo.getReceiveResult() == 11 || receiveRedEnvelopeInfo.getReceiveResult() == -1) ? false : true;
    }

    public List<OpenedUser> getOpenedUserList() {
        e c = d.c(new Object[0], this, efixTag, false, 17426);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this.openedUserList == null) {
            this.openedUserList = new ArrayList(0);
        }
        return this.openedUserList;
    }

    public BaseUser getOwner() {
        e c = d.c(new Object[0], this, efixTag, false, 17427);
        if (c.f1422a) {
            return (BaseUser) c.b;
        }
        if (this.owner == null) {
            this.owner = new BaseUser();
        }
        return this.owner;
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class RedGoods extends Moment.Goods {
        public static com.android.efix.a efixTag;
        @SerializedName("button_red_envelope")
        private boolean buttonHasRedEnvelope;
        @SerializedName("button_text_v2")
        private String buttonText;
        @SerializedName("link_url")
        private String linkUrl;

        public void setButtonHasRedEnvelope(boolean z) {
            this.buttonHasRedEnvelope = z;
        }

        public void setButtonText(String str) {
            this.buttonText = str;
        }

        public void setLinkUrl(String str) {
            this.linkUrl = str;
        }

        public String getButtonText() {
            return this.buttonText;
        }

        public String getLinkUrl() {
            return this.linkUrl;
        }

        public boolean isButtonHasRedEnvelope() {
            return this.buttonHasRedEnvelope;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class SourceInfo {
        public static com.android.efix.a efixTag;
        @SerializedName("broadcast_sn")
        private String sourceBroadcastSn;

        public void setSourceBroadcastSn(String str) {
            this.sourceBroadcastSn = str;
        }

        public String getSourceBroadcastSn() {
            return this.sourceBroadcastSn;
        }
    }

    public void setAmount(int i) {
        this.amount = i;
    }

    public void setBubbleText(String str) {
        this.bubbleText = str;
    }

    public void setDeductType(int i) {
        this.deductType = i;
    }

    public void setDoubleAmountRe(boolean z) {
        this.isDoubleAmountRe = z;
    }

    public void setFollowBuyUser(BaseUser baseUser) {
        this.followBuyUser = baseUser;
    }

    public void setLegoDetailPage(boolean z) {
        this.legoDetailPage = z;
    }

    public void setMall(Mall mall) {
        this.mall = mall;
    }

    public void setMedalGuideInfo(a aVar) {
        this.medalGuideInfo = aVar;
    }

    public void setOpenedCount(int i) {
        this.openedCount = i;
    }

    public void setOpenedUserList(List<OpenedUser> list) {
        this.openedUserList = list;
    }

    public void setOwner(BaseUser baseUser) {
        this.owner = baseUser;
    }

    public void setPxqAlgos(String str) {
        this.pxqAlgos = str;
    }

    public void setPxqJumpPage(String str) {
        this.pxqJumpPage = str;
    }

    public void setQuickCommentList(List<String> list) {
        this.quickCommentList = list;
    }

    public void setQuote(boolean z) {
        this.quote = z;
    }

    public void setReceiveResult(int i) {
        this.receiveResult = i;
    }

    public void setRedEnvelopeType(int i) {
        this.redEnvelopeType = i;
    }

    public void setSourceInfo(SourceInfo sourceInfo) {
        this.sourceInfo = sourceInfo;
    }

    public void setSourceStorageType(int i) {
        this.sourceStorageType = i;
    }

    public void setTopCardInfo(TopCardInfo topCardInfo) {
        this.topCardInfo = topCardInfo;
    }

    public void setTotalCount(int i) {
        this.totalCount = i;
    }

    public int getAmount() {
        return this.amount;
    }

    public String getBubbleText() {
        return this.bubbleText;
    }

    public int getDeductType() {
        return this.deductType;
    }

    public BaseUser getFollowBuyUser() {
        return this.followBuyUser;
    }

    public Mall getMall() {
        return this.mall;
    }

    public a getMedalGuideInfo() {
        return this.medalGuideInfo;
    }

    public int getOpenedCount() {
        return this.openedCount;
    }

    public String getPxqAlgos() {
        return this.pxqAlgos;
    }

    public String getPxqJumpPage() {
        return this.pxqJumpPage;
    }

    public List<String> getQuickCommentList() {
        return this.quickCommentList;
    }

    public int getReceiveResult() {
        return this.receiveResult;
    }

    public int getRedEnvelopeType() {
        return this.redEnvelopeType;
    }

    public SourceInfo getSourceInfo() {
        return this.sourceInfo;
    }

    public int getSourceStorageType() {
        return this.sourceStorageType;
    }

    public TopCardInfo getTopCardInfo() {
        return this.topCardInfo;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public boolean isDoubleAmountRe() {
        return this.isDoubleAmountRe;
    }

    public boolean isLegoDetailPage() {
        return this.legoDetailPage;
    }

    public boolean isQuote() {
        return this.quote;
    }
}
