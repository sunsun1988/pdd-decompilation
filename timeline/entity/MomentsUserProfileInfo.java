package com.xunmeng.pinduoduo.timeline.entity;

import android.text.TextUtils;
import android.util.Pair;
import com.android.efix.a;
import com.android.efix.d;
import com.android.efix.e;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.foundation.b.f;
import com.xunmeng.pinduoduo.basekit.util.q;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.entity.GoodsEntity;
import com.xunmeng.pinduoduo.social.common.entity.Medal;
import com.xunmeng.pinduoduo.timeline.b.bc;
import com.xunmeng.pinduoduo.timeline.entity.ExtUserInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentsUserProfileInfo extends MomentsProfileMessage {
    public static final int MAX_FLOWER_COUNT = 999999;
    private static final int MYSELF_NOT_FRIEND_NOT = 2;
    private static final int MYSELF_NOT_FRIEND_OPENED = 3;
    private static final int MYSELF_OPENED_FRIEND_NOT = 1;
    private static final int MYSELF_OPENED_FRIEND_OPENED = 4;
    public static final int SMALL_MAX_FLOWER_COUNT = 99999;
    public static final int TOP_REC_GOODS_VALID_COUNT = 4;
    public static final int TYPE_NEW_REC_BOTTOM_FRIEND = 2;
    public static a efixTag;
    @SerializedName("block")
    private boolean block;
    @SerializedName("bottom_empty_state_module")
    private BottomEmptyModule bottomEmptyModule;
    @SerializedName("broadcast_jump_url")
    private String broadcastJumpUrl;
    @SerializedName("broadcast_time_range_sn")
    private String broadcastTimeRangeSn;
    @SerializedName("broadcast_time_stamp")
    private long broadcastTimeStamp;
    @SerializedName("broadcast_time_text")
    private String broadcastTimeText;
    @SerializedName("close_account")
    private boolean closeAccount;
    @SerializedName("timeline_count_text")
    private String footerText;
    @SerializedName("friend_source_detail")
    private List<FriendSource> friendSourceDetail;
    @SerializedName("interest_cell")
    private InterestCellInfo interestCellInfo;
    @SerializedName("invite_open_pxq_module")
    private InviteOpenModule inviteOpenModule;
    @SerializedName("low_active_cell_vo")
    private LowActiveCellVo lowActiveCellVo;
    @SerializedName("upgraded_medal_info")
    private ProfileMedal medal;
    @SerializedName("other_scid")
    private String otherScid;
    @SerializedName("publish_broadcast_module")
    private PublishBroadcastModuleData publishBroadcastModuleData;
    @SerializedName(Consts.PUBLISH_STATUS)
    private int publishStatus;
    @SerializedName("enable_blocking")
    private boolean pxqBlockEnable;
    @SerializedName("rec_friend_module_style")
    private int recFriendModuleStyle;
    @SerializedName("rec_friend_info")
    private RecFriendsListInfo recFriendsListInfo;
    @SerializedName("multi_relation_tag")
    private RelatedInfo relatedInfo;
    @SerializedName("self_introduction_info")
    private SelfIntroductionEntity selfIntroductionEntity;
    @SerializedName("show_filter")
    private boolean showFilter;
    @SerializedName("show_medal_wall_entrance")
    private boolean showMedalWallEntrance;
    @SerializedName("star_friend_vo")
    private StarFriendInfo starFriendVo;
    @SerializedName("stranger_broadcast_count_text")
    private String strangerBroadcastCountText;
    @SerializedName("timeline_pic_list")
    private List<PicItem> timelinePicList;
    @SerializedName("top_module_list")
    private List<TopModel> topModels;
    @SerializedName("top_rec_goods_module")
    private TopRecGoodsModule topRecGoodsModule;
    @SerializedName("topic_entrance")
    private TopicEntrance topicEntrance;
    @SerializedName("user_info")
    private ExtUserInfo userInfo;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class PicItem implements Serializable {
        public static a efixTag;
        public int height;
        @SerializedName("pic_url")
        public String picUrl;
        public String text;
        public int width;

        public boolean equals(Object obj) {
            e c = d.c(new Object[]{obj}, this, efixTag, false, 16107);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            PicItem picItem = (PicItem) obj;
            return this.width == picItem.width && this.height == picItem.height && q.a(this.picUrl, picItem.picUrl) && q.a(this.text, picItem.text);
        }

        public int hashCode() {
            e c = d.c(new Object[0], this, efixTag, false, 16111);
            if (c.f1422a) {
                return ((Integer) c.b).intValue();
            }
            return q.c(this.picUrl, Integer.valueOf(this.width), Integer.valueOf(this.height), this.text);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class RecFriendsListInfo {
        public static a efixTag;
        @SerializedName("rec_user_list")
        public List<FriendInfo> recUserList;
        @SerializedName("show")
        public boolean show;
        @SerializedName("style_type")
        public int styleType;

        public List<FriendInfo> getRecUserList() {
            e c = d.c(new Object[0], this, efixTag, false, 16105);
            if (c.f1422a) {
                return (List) c.b;
            }
            if (this.recUserList == null) {
                this.recUserList = new ArrayList();
            }
            return this.recUserList;
        }

        public boolean isNewStyle() {
            if (this.styleType == 1) {
                return true;
            }
            return false;
        }

        public void setRecUserList(List<FriendInfo> list) {
            this.recUserList = list;
        }

        public void setShow(boolean z) {
            this.show = z;
        }

        public void setStyleType(int i) {
            this.styleType = i;
        }

        public int getStyleType() {
            return this.styleType;
        }

        public boolean isShow() {
            return this.show;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class StarFriendInfo {
        public static a efixTag;
        @SerializedName("his_star_friend")
        private boolean isHistorySubscribeFriend;
        @SerializedName("show_star_friend_button")
        private boolean showStarFriendButton;
        @SerializedName("star_friend")
        private boolean starFriend;
        @SerializedName("star_friend_push_enable")
        private boolean starFriendPushEnable;
        @SerializedName("unread_broadcast_num")
        private int starFriendUnreadNum;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StarFriendInfo)) {
                return false;
            }
            StarFriendInfo starFriendInfo = (StarFriendInfo) obj;
            return this.starFriend == starFriendInfo.starFriend && this.starFriendPushEnable == starFriendInfo.starFriendPushEnable && this.showStarFriendButton == starFriendInfo.showStarFriendButton && this.starFriendUnreadNum == starFriendInfo.starFriendUnreadNum && this.isHistorySubscribeFriend == starFriendInfo.isHistorySubscribeFriend;
        }

        public int hashCode() {
            return ((((((((this.starFriend ? 1 : 0) * 31) + (this.starFriendPushEnable ? 1 : 0)) * 31) + (this.showStarFriendButton ? 1 : 0)) * 31) + this.starFriendUnreadNum) * 31) + (this.isHistorySubscribeFriend ? 1 : 0);
        }

        public void setShowStarFriendButton(boolean z) {
            this.showStarFriendButton = z;
        }

        public void setStarFriend(boolean z) {
            this.starFriend = z;
        }

        public void setStarFriendPushEnable(boolean z) {
            this.starFriendPushEnable = z;
        }

        public int getStarFriendUnreadNum() {
            return this.starFriendUnreadNum;
        }

        public boolean isHistorySubscribeFriend() {
            return this.isHistorySubscribeFriend;
        }

        public boolean isShowStarFriendButton() {
            return this.showStarFriendButton;
        }

        public boolean isStarFriend() {
            return this.starFriend;
        }

        public boolean isStarFriendPushEnable() {
            return this.starFriendPushEnable;
        }
    }

    public String getAddress() {
        e c = d.c(new Object[0], this, efixTag, false, 16129);
        if (c.f1422a) {
            return (String) c.b;
        }
        ExtUserInfo.Address address = getUserInfo().getAddress();
        if (address == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(address.province)) {
            sb.append(address.province);
            sb.append(" ");
        }
        if (!TextUtils.isEmpty(address.city)) {
            sb.append(address.city);
            sb.append(" ");
        }
        if (!TextUtils.isEmpty(address.district)) {
            sb.append(address.district);
            sb.append(" ");
        }
        if (!TextUtils.isEmpty(address.country) && (!TextUtils.equals("中国", address.country) || sb.length() == 0)) {
            sb.insert(0, " ").insert(0, address.country);
        }
        if (sb.length() <= 0) {
            return null;
        }
        return sb.substring(0, sb.length() - 1);
    }

    public List<FriendSource> getFriendSourceDetail() {
        e c = d.c(new Object[0], this, efixTag, false, 16116);
        if (c.f1422a) {
            return (List) c.b;
        }
        List<FriendSource> list = this.friendSourceDetail;
        if (list != null) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                FriendSource friendSource = (FriendSource) V.next();
                if (friendSource == null || friendSource.time <= 0 || TextUtils.isEmpty(friendSource.desc)) {
                    V.remove();
                }
            }
        }
        return this.friendSourceDetail;
    }

    public List<ExtUserInfo.HistoryPhotoItem> getHistoryAvatarList() {
        e c = d.c(new Object[0], this, efixTag, false, 16120);
        if (c.f1422a) {
            return (List) c.b;
        }
        ExtUserInfo extUserInfo = this.userInfo;
        if (extUserInfo == null) {
            return new ArrayList();
        }
        return extUserInfo.getAvatarList();
    }

    public List<String> getHistoryHdAvatars() {
        e c = d.c(new Object[0], this, efixTag, false, 16123);
        if (c.f1422a) {
            return (List) c.b;
        }
        List<ExtUserInfo.HistoryPhotoItem> historyAvatarList = getHistoryAvatarList();
        if (historyAvatarList.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(historyAvatarList);
        while (V.hasNext()) {
            arrayList.add(((ExtUserInfo.HistoryPhotoItem) V.next()).getHdAvatar());
        }
        return arrayList;
    }

    public ProfileMedal getMedal() {
        e c = d.c(new Object[0], this, efixTag, false, 16133);
        if (c.f1422a) {
            return (ProfileMedal) c.b;
        }
        if (this.medal == null) {
            this.medal = new ProfileMedal();
        }
        return this.medal;
    }

    public SelfIntroductionEntity getSelfIntroductionEntity() {
        e c = d.c(new Object[0], this, efixTag, false, 16117);
        if (c.f1422a) {
            return (SelfIntroductionEntity) c.b;
        }
        if (this.selfIntroductionEntity == null) {
            this.selfIntroductionEntity = new SelfIntroductionEntity();
        }
        return this.selfIntroductionEntity;
    }

    public TopRecGoodsModule getTopRecGoodsModule() {
        e c = d.c(new Object[0], this, efixTag, false, 16142);
        if (c.f1422a) {
            return (TopRecGoodsModule) c.b;
        }
        TopRecGoodsModule topRecGoodsModule = this.topRecGoodsModule;
        if (topRecGoodsModule == null) {
            return new TopRecGoodsModule();
        }
        return topRecGoodsModule;
    }

    public ExtUserInfo getUserInfo() {
        e c = d.c(new Object[0], this, efixTag, false, 16127);
        if (c.f1422a) {
            return (ExtUserInfo) c.b;
        }
        if (this.userInfo == null) {
            this.userInfo = new ExtUserInfo();
        }
        return this.userInfo;
    }

    public boolean hasAddFriendCell() {
        e c = d.c(new Object[0], this, efixTag, false, 16138);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (bc.a(getOtherScid(), this) || getUserInfo().isFriend()) ? false : true;
    }

    public boolean hasMedalEntranceCell() {
        e c = d.c(new Object[0], this, efixTag, false, 16136);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return getMedal().isHitUpgradedMedalGray() && this.showMedalWallEntrance;
    }

    public boolean hasTopRecGoods() {
        e c = d.c(new Object[0], this, efixTag, false, 16151);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        TopRecGoodsModule topRecGoodsModule = this.topRecGoodsModule;
        return (topRecGoodsModule == null || TextUtils.isEmpty(topRecGoodsModule.getTitle()) || TextUtils.isEmpty(this.topRecGoodsModule.getJumpUrl()) || l.u(this.topRecGoodsModule.getGoodsList()) != 4) ? false : true;
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class FriendSource {
        public static a efixTag;
        @SerializedName("desc")
        private String desc;
        @SerializedName("time")
        private long time;

        public FriendSource(long j, String str) {
            this.time = j;
            this.desc = str;
        }

        public String getDesc() {
            return this.desc;
        }

        public long getTime() {
            return this.time;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class RelatedInfo {
        public static a efixTag;
        @SerializedName("common_interests")
        private List<TextTag> commonInterests;
        @SerializedName("interaction")
        private List<TextTag> interactions;
        @SerializedName("preview_tags")
        private List<TextTag> previewTags;
        @SerializedName("relation")
        private List<TextTag> relations;

        public Pair<String, String> getPreviewText() {
            e c = d.c(new Object[0], this, efixTag, false, 16106);
            if (c.f1422a) {
                return (Pair) c.b;
            }
            List<TextTag> list = this.previewTags;
            if (list == null || list.isEmpty()) {
                return null;
            }
            if (l.u(this.previewTags) == 1) {
                return new Pair<>((String) f.c((TextTag) l.y(this.previewTags, 0)).h(MomentsUserProfileInfo$RelatedInfo$$Lambda$0.$instance).j(null), null);
            }
            return new Pair<>((String) f.c((TextTag) l.y(this.previewTags, 0)).h(MomentsUserProfileInfo$RelatedInfo$$Lambda$1.$instance).j(null), (String) f.c((TextTag) l.y(this.previewTags, 1)).h(MomentsUserProfileInfo$RelatedInfo$$Lambda$2.$instance).j(null));
        }

        public List<TextTag> getCommonInterests() {
            return this.commonInterests;
        }

        public List<TextTag> getInteractions() {
            return this.interactions;
        }

        public List<TextTag> getRelations() {
            return this.relations;
        }
    }

    public boolean hasCommonInterestCell() {
        if (this.interestCellInfo != null) {
            return true;
        }
        return false;
    }

    public boolean isSelfTimelineClose() {
        int i = this.publishStatus;
        if (i != 2 && i != 3) {
            return false;
        }
        return true;
    }

    public boolean isSelfTimelineOpened() {
        int i = this.publishStatus;
        if (i == 1 || i == 4) {
            return true;
        }
        return false;
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class InterestCellInfo {
        public static a efixTag;
        @SerializedName("interest_example")
        private String interestExample;
        @SerializedName("jump_url")
        private String jumpUrl;
        private String tip;
        private int total;
        private int type;

        public void setInterestExample(String str) {
            this.interestExample = str;
        }

        public void setJumpUrl(String str) {
            this.jumpUrl = str;
        }

        public void setTip(String str) {
            this.tip = str;
        }

        public void setTotal(int i) {
            this.total = i;
        }

        public void setType(int i) {
            this.type = i;
        }

        public String getInterestExample() {
            return this.interestExample;
        }

        public String getJumpUrl() {
            return this.jumpUrl;
        }

        public String getTip() {
            return this.tip;
        }

        public int getTotal() {
            return this.total;
        }

        public int getType() {
            return this.type;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class ProfileMedal {
        public static a efixTag;
        @SerializedName("hit_upgraded_medal_gray")
        private boolean hitUpgradedMedalGray;
        @SerializedName("medal_list")
        private List<Medal> medalList;
        @SerializedName("module_name")
        private String moduleName;
        @SerializedName("total_medal_count")
        private int totalMedalCount;

        public List<Medal> getMedalList() {
            e c = d.c(new Object[0], this, efixTag, false, 16103);
            if (c.f1422a) {
                return (List) c.b;
            }
            if (this.medalList == null) {
                this.medalList = new ArrayList(0);
            }
            return this.medalList;
        }

        public void setHitUpgradedMedalGray(boolean z) {
            this.hitUpgradedMedalGray = z;
        }

        public void setMedalList(List<Medal> list) {
            this.medalList = list;
        }

        public void setModuleName(String str) {
            this.moduleName = str;
        }

        public void setTotalMedalCount(int i) {
            this.totalMedalCount = i;
        }

        public String getModuleName() {
            return this.moduleName;
        }

        public int getTotalMedalCount() {
            return this.totalMedalCount;
        }

        public boolean isHitUpgradedMedalGray() {
            return this.hitUpgradedMedalGray;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class SelfIntroductionEntity {
        public static a efixTag;
        @SerializedName("display_self_introduction")
        private String displaySelfIntroduction;
        @SerializedName("permanent_address")
        private String selfAddress;
        @SerializedName("self_introduction")
        private String selfName;

        public void setDisplaySelfIntroduction(String str) {
            this.displaySelfIntroduction = str;
        }

        public void setSelfAddress(String str) {
            this.selfAddress = str;
        }

        public void setSelfName(String str) {
            this.selfName = str;
        }

        public String getDisplaySelfIntroduction() {
            return this.displaySelfIntroduction;
        }

        public String getSelfAddress() {
            return this.selfAddress;
        }

        public String getSelfName() {
            return this.selfName;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class TextTag {
        public static a efixTag;
        @SerializedName("bg_color")
        private String bgColor;
        @SerializedName("color")
        private String color;
        @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
        private String text;

        public String getBgColor() {
            return this.bgColor;
        }

        public String getColor() {
            return this.color;
        }

        public String getText() {
            return this.text;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class TopModel {
        public static a efixTag;
        @SerializedName("friend_hide_module")
        private boolean friendHideModule;
        @SerializedName("recommend_goods_list")
        private List<GoodsEntity> recommendGoodsList;
        @SerializedName("show_follow_buy_title")
        private boolean showFollowBuyTitle;
        private int type;

        public List<GoodsEntity> getRecommendGoodsList() {
            e c = d.c(new Object[0], this, efixTag, false, 16108);
            if (c.f1422a) {
                return (List) c.b;
            }
            if (this.recommendGoodsList == null) {
                this.recommendGoodsList = new ArrayList();
            }
            return this.recommendGoodsList;
        }

        public void setFriendHideModule(boolean z) {
            this.friendHideModule = z;
        }

        public void setRecommendGoodsList(List<GoodsEntity> list) {
            this.recommendGoodsList = list;
        }

        public void setShowFollowBuyTitle(boolean z) {
            this.showFollowBuyTitle = z;
        }

        public int getType() {
            return this.type;
        }

        public boolean isFriendHideModule() {
            return this.friendHideModule;
        }

        public boolean isShowFollowBuyTitle() {
            return this.showFollowBuyTitle;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class TopicEntrance {
        public static a efixTag;
        @SerializedName("guide_images")
        private List<String> guideImage;
        @SerializedName("landing_url")
        private String landUrl;
        @SerializedName("module_name")
        private String moduleName;

        public List<String> getGuideImage() {
            e c = d.c(new Object[0], this, efixTag, false, 16113);
            if (c.f1422a) {
                return (List) c.b;
            }
            if (this.guideImage == null) {
                this.guideImage = new ArrayList(0);
            }
            return this.guideImage;
        }

        public void setGuideImage(List<String> list) {
            this.guideImage = list;
        }

        public void setLandUrl(String str) {
            this.landUrl = str;
        }

        public void setModuleName(String str) {
            this.moduleName = str;
        }

        public String getLandUrl() {
            return this.landUrl;
        }

        public String getModuleName() {
            return this.moduleName;
        }
    }

    public void setBlock(boolean z) {
        this.block = z;
    }

    public void setCloseAccount(boolean z) {
        this.closeAccount = z;
    }

    public void setInterestCellInfo(InterestCellInfo interestCellInfo) {
        this.interestCellInfo = interestCellInfo;
    }

    public void setLowActiveCellVo(LowActiveCellVo lowActiveCellVo) {
        this.lowActiveCellVo = lowActiveCellVo;
    }

    public void setMedal(ProfileMedal profileMedal) {
        this.medal = profileMedal;
    }

    public void setOtherScid(String str) {
        this.otherScid = str;
    }

    public void setPublishBroadcastModuleData(PublishBroadcastModuleData publishBroadcastModuleData) {
        this.publishBroadcastModuleData = publishBroadcastModuleData;
    }

    public void setPublishStatus(int i) {
        this.publishStatus = i;
    }

    public void setPxqBlockEnable(boolean z) {
        this.pxqBlockEnable = z;
    }

    public void setRecFriendModuleStyle(int i) {
        this.recFriendModuleStyle = i;
    }

    public void setRecFriendsListInfo(RecFriendsListInfo recFriendsListInfo) {
        this.recFriendsListInfo = recFriendsListInfo;
    }

    public void setShowMedalWallEntrance(boolean z) {
        this.showMedalWallEntrance = z;
    }

    public void setStarFriendVo(StarFriendInfo starFriendInfo) {
        this.starFriendVo = starFriendInfo;
    }

    public void setStrangerBroadcastCountText(String str) {
        this.strangerBroadcastCountText = str;
    }

    public void setTagList(List<UserTag> list) {
    }

    public void setTopRecGoodsModule(TopRecGoodsModule topRecGoodsModule) {
        this.topRecGoodsModule = topRecGoodsModule;
    }

    public void setUserInfo(ExtUserInfo extUserInfo) {
        this.userInfo = extUserInfo;
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class BottomEmptyModule {
        public static a efixTag;
        @SerializedName("empty_desc")
        private String emptyDesc;

        public String getEmptyDesc() {
            return this.emptyDesc;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class InviteOpenModule {
        public static a efixTag;
        @SerializedName("button_text")
        private String buttonText;
        private String desc;
        private int type;

        public String getButtonText() {
            return this.buttonText;
        }

        public String getDesc() {
            return this.desc;
        }

        public int getType() {
            return this.type;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class LowActiveCellVo {
        public static a efixTag;
        @SerializedName("avatar")
        private String avatar;
        @SerializedName("display_name")
        private String displayName;
        @SerializedName("jump_url")
        private String jumpUrl;
        @SerializedName("left_text")
        private String leftText;
        @SerializedName("right_text")
        private String rightText;

        public String getAvatar() {
            return this.avatar;
        }

        public String getDisplayName() {
            return this.displayName;
        }

        public String getJumpUrl() {
            return this.jumpUrl;
        }

        public String getLeftText() {
            return this.leftText;
        }

        public String getRightText() {
            return this.rightText;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class TopRecGoodsModule {
        public static a efixTag;
        @SerializedName("button_text")
        private String btnText;
        @SerializedName("coupon_icon")
        private String couponIconUrl;
        @SerializedName("goods_list")
        private List<GoodsEntity> goodsList;
        @SerializedName("jump_url")
        private String jumpUrl;
        @SerializedName("title")
        private String title;

        public List<GoodsEntity> getGoodsList() {
            e c = d.c(new Object[0], this, efixTag, false, 16110);
            if (c.f1422a) {
                return (List) c.b;
            }
            if (this.goodsList == null) {
                this.goodsList = new ArrayList();
            }
            return this.goodsList;
        }

        public String getBtnText() {
            return this.btnText;
        }

        public String getCouponIconUrl() {
            return this.couponIconUrl;
        }

        public String getJumpUrl() {
            return this.jumpUrl;
        }

        public String getTitle() {
            return this.title;
        }
    }

    public BottomEmptyModule getBottomEmptyModule() {
        return this.bottomEmptyModule;
    }

    public String getBroadcastTimeRangeSn() {
        return this.broadcastTimeRangeSn;
    }

    public long getBroadcastTimeStamp() {
        return this.broadcastTimeStamp;
    }

    public String getBroadcastTimeText() {
        return this.broadcastTimeText;
    }

    public String getFooterText() {
        return this.footerText;
    }

    public InterestCellInfo getInterestCellInfo() {
        return this.interestCellInfo;
    }

    public InviteOpenModule getInviteOpenModule() {
        return this.inviteOpenModule;
    }

    public String getJumpUrl() {
        return this.broadcastJumpUrl;
    }

    public LowActiveCellVo getLowActiveCellVo() {
        return this.lowActiveCellVo;
    }

    public String getOtherScid() {
        return this.otherScid;
    }

    public PublishBroadcastModuleData getPublishBroadcastModuleData() {
        return this.publishBroadcastModuleData;
    }

    public int getPublishStatus() {
        return this.publishStatus;
    }

    public int getRecFriendModuleStyle() {
        return this.recFriendModuleStyle;
    }

    public RecFriendsListInfo getRecFriendsListInfo() {
        return this.recFriendsListInfo;
    }

    public RelatedInfo getRelatedInfo() {
        return this.relatedInfo;
    }

    public StarFriendInfo getStarFriendVo() {
        return this.starFriendVo;
    }

    public String getStrangerBroadcastCountText() {
        return this.strangerBroadcastCountText;
    }

    public List<TopModel> getTopModels() {
        return this.topModels;
    }

    public TopicEntrance getTopicEntrance() {
        return this.topicEntrance;
    }

    public boolean isBlock() {
        return this.block;
    }

    public boolean isCloseAccount() {
        return this.closeAccount;
    }

    public boolean isPxqBlockEnable() {
        return this.pxqBlockEnable;
    }

    public boolean isShowFilter() {
        return this.showFilter;
    }

    public boolean isShowMedalWallEntrance() {
        return this.showMedalWallEntrance;
    }
}
