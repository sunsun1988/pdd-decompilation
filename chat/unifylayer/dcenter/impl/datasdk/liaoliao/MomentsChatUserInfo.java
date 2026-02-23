package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.liaoliao;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.timeline.extension.friends.TimelineFriend;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MomentsChatUserInfo {
    private boolean applied;
    private String avatar;
    @SerializedName("be_applied")
    private boolean beApplied;
    @SerializedName("be_blocked")
    private boolean beBlocked;
    private boolean blocked;
    @SerializedName("broadcast_timestamp")
    private String broadcastTimestamp;
    @SerializedName("button_text")
    private String buttonText;
    @SerializedName("contact_name")
    private String contactName;
    @SerializedName("display_name")
    private String displayName;
    @SerializedName("display_name_pinyin")
    private List<TimelineFriend.PinyinEntity> displayNamePinyin;
    private boolean friend;
    @SerializedName("impr_cell_max_time")
    private int imprCellMaxTime;
    @SerializedName("new_broadcast_jump_text")
    private String newBroadcastJumpText;
    @SerializedName("new_broadcast_text")
    private String newBroadcastText;
    @SerializedName(LiveChatRichSpan.CONTENT_TYPE_NICKNAME)
    private String nickName;
    @SerializedName("operate_type")
    private int operateType;
    private String scid;
    private boolean self;
    @SerializedName("show_tip_avatar")
    private boolean showTipAvatar;
    @SerializedName("tip_text")
    private String tipText;

    public boolean hasEnoughInfoForShow() {
        return !TextUtils.isEmpty(this.avatar);
    }

    public void setApplied(boolean z) {
        this.applied = z;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setBeApplied(boolean z) {
        this.beApplied = z;
    }

    public void setBeBlocked(boolean z) {
        this.beBlocked = z;
    }

    public void setBlocked(boolean z) {
        this.blocked = z;
    }

    public void setBroadcastTimestamp(String str) {
        this.broadcastTimestamp = str;
    }

    public void setButtonText(String str) {
        this.buttonText = str;
    }

    public void setContactName(String str) {
        this.contactName = str;
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public void setDisplayNamePinyin(List<TimelineFriend.PinyinEntity> list) {
        this.displayNamePinyin = list;
    }

    public void setFriend(boolean z) {
        this.friend = z;
    }

    public void setImprCellMaxTime(int i) {
        this.imprCellMaxTime = i;
    }

    public void setNewBroadcastJumpText(String str) {
        this.newBroadcastJumpText = str;
    }

    public void setNewBroadcastText(String str) {
        this.newBroadcastText = str;
    }

    public void setNickName(String str) {
        this.nickName = str;
    }

    public void setOperateType(int i) {
        this.operateType = i;
    }

    public void setScid(String str) {
        this.scid = str;
    }

    public void setShowTipAvatar(boolean z) {
        this.showTipAvatar = z;
    }

    public void setTipText(String str) {
        this.tipText = str;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public String getBroadcastTimestamp() {
        return this.broadcastTimestamp;
    }

    public String getButtonText() {
        return this.buttonText;
    }

    public String getContactName() {
        return this.contactName;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public List<TimelineFriend.PinyinEntity> getDisplayNamePinyin() {
        return this.displayNamePinyin;
    }

    public int getImprCellMaxTime() {
        return this.imprCellMaxTime;
    }

    public String getNewBroadcastJumpText() {
        return this.newBroadcastJumpText;
    }

    public String getNewBroadcastText() {
        return this.newBroadcastText;
    }

    public String getNickName() {
        return this.nickName;
    }

    public int getOperateType() {
        return this.operateType;
    }

    public String getScid() {
        return this.scid;
    }

    public boolean getSelf() {
        return this.self;
    }

    public String getTipText() {
        return this.tipText;
    }

    public boolean isApplied() {
        return this.applied;
    }

    public boolean isBeApplied() {
        return this.beApplied;
    }

    public boolean isBeBlocked() {
        return this.beBlocked;
    }

    public boolean isBlocked() {
        return this.blocked;
    }

    public boolean isFriend() {
        return this.friend;
    }

    public boolean isShowTipAvatar() {
        return this.showTipAvatar;
    }
}
