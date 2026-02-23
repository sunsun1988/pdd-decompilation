package com.xunmeng.pinduoduo.timeline.remindlist.entity;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.q;
import com.xunmeng.pinduoduo.rich.entity.Content;
import com.xunmeng.pinduoduo.social.common.entity.User;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class Remind {
    @SerializedName("broadcast_sn")
    private String broadcastSn;
    @SerializedName("show_btn")
    private boolean btnOrigin;
    @SerializedName("button_style")
    private boolean buttonStyle;
    @SerializedName("comment_info")
    private QuickCommentInfo commentInfo;
    @SerializedName(alternate = {"post_comment_sn"}, value = "comment_sn")
    private String commentSn;
    @SerializedName("content_related_user")
    private User contentRelatedUser;
    @SerializedName("from_topic")
    private boolean fromTopic;
    @SerializedName("from_user")
    private User fromUser;
    private int gender;
    @Expose
    private boolean hasSection;
    @SerializedName("hide_quick_comment_btn")
    private boolean hideQuickCommentBtn;
    @SerializedName("bottom_guide_info")
    private HideRemindInfo hideRemindInfo;
    @SerializedName(alternate = {"post_remind_type"}, value = "interaction_storage_type")
    private int interactionStorageType;
    @SerializedName(alternate = {"post_remind_time"}, value = "interaction_time")
    private long interactionTime;
    @SerializedName("interaction_type")
    private int interactionType;
    @SerializedName(alternate = {"is_deleted_post_comment"}, value = "is_deleted_comment")
    private int isDeletedComment;
    @SerializedName("is_deleted_post")
    private int isDeletedPost;
    @SerializedName("is_deleted_timeline")
    private int isDeletedTimeline;
    @SerializedName("jump_url")
    private String jumpUrl;
    @SerializedName("left_area")
    private LeftModuleData lefArea;
    @SerializedName("mid_area")
    private MiddleModuleData midArea;
    @SerializedName("nano_time")
    private String nanoTime;
    @SerializedName("need_recommend_goods_info")
    private RecGoodsModuleInfo needRecommendGoodsInfo;
    @SerializedName("new_style_mid_area_mid_content")
    private Content newStyleOfFriendPassedContent;
    private int quickCommentState;
    private int quickCommentStateV2;
    @SerializedName("broadcast_list")
    private List<QuickPraiseMoment> quickPraiseMomentList;
    @SerializedName("quote_jump_url")
    private String quoteJumpUrl;
    @SerializedName("quote_scene")
    private int quoteScene;
    @SerializedName("quote_source")
    private int quoteSource;
    @SerializedName(alternate = {"post_remind_sn"}, value = "remind_sn")
    private String remindSn;
    @SerializedName("reply_btn_jump_url")
    private String replyBtnJumpUrl;
    @SerializedName("right_area")
    private RightModuleData rightArea;
    @SerializedName("after_style")
    private RightModuleData rightAreaAfterClick;
    private String scid;
    @SerializedName("show_new_style")
    private boolean showNewStyleOfFriendPassed;
    @SerializedName("show_reply_button")
    private boolean showReplyButton;
    private long timestamp;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Remind remind = (Remind) obj;
        if (!q.a(this.remindSn, remind.remindSn)) {
            return false;
        }
        return q.a(this.nanoTime, remind.nanoTime);
    }

    public int hashCode() {
        int i;
        String str = this.remindSn;
        int i2 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i3 = i * 31;
        String str2 = this.nanoTime;
        if (str2 != null) {
            i2 = l.i(str2);
        }
        return i3 + i2;
    }

    public String toString() {
        return "remind{fromUser=" + this.fromUser + ", remindSn=" + this.remindSn + ", interactionStorageType=" + this.interactionStorageType + ", interactionTime=" + this.interactionTime + ", hasSection=" + this.hasSection + '}';
    }

    public void setBroadcastSn(String str) {
        this.broadcastSn = str;
    }

    public void setBtnOrigin(boolean z) {
        this.btnOrigin = z;
    }

    public void setButtonStyle(boolean z) {
        this.buttonStyle = z;
    }

    public void setCommentInfo(QuickCommentInfo quickCommentInfo) {
        this.commentInfo = quickCommentInfo;
    }

    public Remind setCommentSn(String str) {
        this.commentSn = str;
        return this;
    }

    public void setContentRelatedUser(User user) {
        this.contentRelatedUser = user;
    }

    public void setFromTopic(boolean z) {
        this.fromTopic = z;
    }

    public void setFromUser(User user) {
        this.fromUser = user;
    }

    public Remind setGender(int i) {
        this.gender = i;
        return this;
    }

    public void setHasSection(boolean z) {
        this.hasSection = z;
    }

    public void setHideQuickCommentBtn(boolean z) {
        this.hideQuickCommentBtn = z;
    }

    public void setHideRemindInfo(HideRemindInfo hideRemindInfo) {
        this.hideRemindInfo = hideRemindInfo;
    }

    public void setInteractionStorageType(int i) {
        this.interactionStorageType = i;
    }

    public void setInteractionTime(long j) {
        this.interactionTime = j;
    }

    public void setInteractionType(int i) {
        this.interactionType = i;
    }

    public void setIsDeletedComment(int i) {
        this.isDeletedComment = i;
    }

    public void setIsDeletedPost(int i) {
        this.isDeletedPost = i;
    }

    public void setIsDeletedTimeline(int i) {
        this.isDeletedTimeline = i;
    }

    public void setJumpUrl(String str) {
        this.jumpUrl = str;
    }

    public void setLefArea(LeftModuleData leftModuleData) {
        this.lefArea = leftModuleData;
    }

    public void setMidArea(MiddleModuleData middleModuleData) {
        this.midArea = middleModuleData;
    }

    public void setNanoTime(String str) {
        this.nanoTime = str;
    }

    public void setNeedRecommendGoodsInfo(RecGoodsModuleInfo recGoodsModuleInfo) {
        this.needRecommendGoodsInfo = recGoodsModuleInfo;
    }

    public void setNewStyleOfFriendPassedContent(Content content) {
        this.newStyleOfFriendPassedContent = content;
    }

    public void setQuickCommentState(int i) {
        this.quickCommentState = i;
    }

    public void setQuickCommentStateV2(int i) {
        this.quickCommentStateV2 = i;
    }

    public void setQuickPraiseMomentList(List<QuickPraiseMoment> list) {
        this.quickPraiseMomentList = list;
    }

    public void setQuoteJumpUrl(String str) {
        this.quoteJumpUrl = str;
    }

    public void setQuoteScene(int i) {
        this.quoteScene = i;
    }

    public void setQuoteSource(int i) {
        this.quoteSource = i;
    }

    public void setRemindSn(String str) {
        this.remindSn = str;
    }

    public Remind setReplyBtnJumpUrl(String str) {
        this.replyBtnJumpUrl = str;
        return this;
    }

    public void setRightArea(RightModuleData rightModuleData) {
        this.rightArea = rightModuleData;
    }

    public void setRightAreaAfterClick(RightModuleData rightModuleData) {
        this.rightAreaAfterClick = rightModuleData;
    }

    public void setScid(String str) {
        this.scid = str;
    }

    public void setShowNewStyleOfFriendPassed(boolean z) {
        this.showNewStyleOfFriendPassed = z;
    }

    public Remind setShowReplyButton(boolean z) {
        this.showReplyButton = z;
        return this;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    public String getBroadcastSn() {
        return this.broadcastSn;
    }

    public QuickCommentInfo getCommentInfo() {
        return this.commentInfo;
    }

    public String getCommentSn() {
        return this.commentSn;
    }

    public User getContentRelatedUser() {
        return this.contentRelatedUser;
    }

    public User getFromUser() {
        return this.fromUser;
    }

    public int getGender() {
        return this.gender;
    }

    public HideRemindInfo getHideRemindInfo() {
        return this.hideRemindInfo;
    }

    public int getInteractionStorageType() {
        return this.interactionStorageType;
    }

    public long getInteractionTime() {
        return this.interactionTime;
    }

    public int getInteractionType() {
        return this.interactionType;
    }

    public int getIsDeletedComment() {
        return this.isDeletedComment;
    }

    public int getIsDeletedPost() {
        return this.isDeletedPost;
    }

    public int getIsDeletedTimeline() {
        return this.isDeletedTimeline;
    }

    public String getJumpUrl() {
        return this.jumpUrl;
    }

    public LeftModuleData getLefArea() {
        return this.lefArea;
    }

    public MiddleModuleData getMidArea() {
        return this.midArea;
    }

    public String getNanoTime() {
        return this.nanoTime;
    }

    public RecGoodsModuleInfo getNeedRecommendGoodsInfo() {
        return this.needRecommendGoodsInfo;
    }

    public Content getNewStyleOfFriendPassedContent() {
        return this.newStyleOfFriendPassedContent;
    }

    public int getQuickCommentState() {
        return this.quickCommentState;
    }

    public int getQuickCommentStateV2() {
        return this.quickCommentStateV2;
    }

    public List<QuickPraiseMoment> getQuickPraiseMomentList() {
        return this.quickPraiseMomentList;
    }

    public String getQuoteJumpUrl() {
        return this.quoteJumpUrl;
    }

    public int getQuoteScene() {
        return this.quoteScene;
    }

    public int getQuoteSource() {
        return this.quoteSource;
    }

    public String getRemindSn() {
        return this.remindSn;
    }

    public String getReplyBtnJumpUrl() {
        return this.replyBtnJumpUrl;
    }

    public RightModuleData getRightArea() {
        return this.rightArea;
    }

    public RightModuleData getRightAreaAfterClick() {
        return this.rightAreaAfterClick;
    }

    public String getScid() {
        return this.scid;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public boolean isBtnOrigin() {
        return this.btnOrigin;
    }

    public boolean isButtonStyle() {
        return this.buttonStyle;
    }

    public boolean isFromTopic() {
        return this.fromTopic;
    }

    public boolean isHasSection() {
        return this.hasSection;
    }

    public boolean isHideQuickCommentBtn() {
        return this.hideQuickCommentBtn;
    }

    public boolean isShowNewStyleOfFriendPassed() {
        return this.showNewStyleOfFriendPassed;
    }

    public boolean isShowReplyButton() {
        return this.showReplyButton;
    }
}
