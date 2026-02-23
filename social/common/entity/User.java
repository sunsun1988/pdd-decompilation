package com.xunmeng.pinduoduo.social.common.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class User {
    private boolean apply;
    @SerializedName("avatar")
    private String avatar;
    @SerializedName("be_applied")
    private boolean beApplied;
    private int chatType;
    @SerializedName("contact_name")
    private String contactName;
    @SerializedName("display_name")
    private String displayName;
    @SerializedName("end_time")
    private long endTime;
    private int gender;
    private int groupMemberCount;
    @SerializedName("friend")
    public boolean isFriend;
    @SerializedName("user_info_url")
    private String jumpUrl;
    @SerializedName("link_url")
    private String linkUrl;
    @SerializedName("mall_id")
    private Long mallId;
    @SerializedName(LiveChatRichSpan.CONTENT_TYPE_NICKNAME)
    private String nickname;
    @SerializedName("is_post_owner")
    public boolean postOwner;
    @SerializedName("quote_time")
    private long quoteTime;
    @SerializedName("scid")
    private String scid;
    private boolean selected;
    @SerializedName(alternate = {"is_self"}, value = "self")
    public boolean self;
    private boolean sent;
    @SerializedName("tag")
    private String tag;
    @SerializedName("user_tag")
    private List<String> userTagList;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        String str = this.scid;
        String str2 = ((User) obj).scid;
        if (str != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.R(str, str2);
        }
        return str2 == null;
    }

    public String getAvatar() {
        String str = this.avatar;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public String getContactName() {
        String str = this.contactName;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public String getDisplayName() {
        String str = this.displayName;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public String getJumpUrl() {
        String str = this.jumpUrl;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public String getLinkUrl() {
        String str = this.linkUrl;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public String getScid() {
        String str = this.scid;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public List<String> getUserTagList() {
        if (this.userTagList == null) {
            this.userTagList = new ArrayList(0);
        }
        return this.userTagList;
    }

    public int hashCode() {
        String str = this.scid;
        if (str != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        }
        return 0;
    }

    public String toString() {
        return "User{scid='" + this.scid + "', avatar='" + this.avatar + "', nickname='" + this.nickname + "', gender=" + this.gender + "', display_name=" + this.displayName + '}';
    }

    public void setApply(boolean z) {
        this.apply = z;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setBeApplied(boolean z) {
        this.beApplied = z;
    }

    public void setChatType(int i) {
        this.chatType = i;
    }

    public void setContactName(String str) {
        this.contactName = str;
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public void setEndTime(long j) {
        this.endTime = j;
    }

    public void setFriend(boolean z) {
        this.isFriend = z;
    }

    public void setGender(int i) {
        this.gender = i;
    }

    public void setGroupMemberCount(int i) {
        this.groupMemberCount = i;
    }

    public void setJumpUrl(String str) {
        this.jumpUrl = str;
    }

    public void setLinkUrl(String str) {
        this.linkUrl = str;
    }

    public void setMallId(Long l) {
        this.mallId = l;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setPostOwner(boolean z) {
        this.postOwner = z;
    }

    public void setQuoteTime(long j) {
        this.quoteTime = j;
    }

    public void setScid(String str) {
        this.scid = str;
    }

    public void setSelected(boolean z) {
        this.selected = z;
    }

    public void setSelf(boolean z) {
        this.self = z;
    }

    public void setSent(boolean z) {
        this.sent = z;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public void setUserTagList(List<String> list) {
        this.userTagList = list;
    }

    public int getChatType() {
        return this.chatType;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public int getGender() {
        return this.gender;
    }

    public int getGroupMemberCount() {
        return this.groupMemberCount;
    }

    public Long getMallId() {
        return this.mallId;
    }

    public String getNickname() {
        return this.nickname;
    }

    public long getQuoteTime() {
        return this.quoteTime;
    }

    public String getTag() {
        return this.tag;
    }

    public boolean isApply() {
        return this.apply;
    }

    public boolean isBeApplied() {
        return this.beApplied;
    }

    public boolean isFriend() {
        return this.isFriend;
    }

    public boolean isPostOwner() {
        return this.postOwner;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public boolean isSelf() {
        return this.self;
    }

    public boolean isSent() {
        return this.sent;
    }
}
