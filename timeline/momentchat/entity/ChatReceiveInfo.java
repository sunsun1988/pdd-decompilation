package com.xunmeng.pinduoduo.timeline.momentchat.entity;

import android.text.TextUtils;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ChatReceiveInfo {
    @SerializedName("all_opened_duration")
    private long allOpenedDuration;
    @SerializedName("all_opened_time")
    private long allOpenedTime;
    @SerializedName("change_to_received")
    private boolean changeToReceived;
    private String cursor;
    @SerializedName("dispense_type")
    private int dispendsType;
    @SerializedName("forward_type")
    private int forwardType;
    @SerializedName("h5_page_url")
    private String h5PageUrl;
    @SerializedName("has_more")
    private boolean hasMore;
    @SerializedName("invalid_time")
    private long invalidTime;
    @SerializedName("is_all_opened")
    private boolean isAllOpened;
    @SerializedName("is_group_red_envelope")
    private boolean isGroupRedEnvelope;
    @SerializedName("is_owner")
    private boolean isOwner;
    @SerializedName("jump_url_text")
    private String jumpUrlText;
    @SerializedName("max_seq_no")
    private int maxSeqNo;
    @Expose
    private String msgId;
    @SerializedName("user_opened_amount")
    private int openAmount;
    @SerializedName("opened_list")
    private List<ChatOpenedUser> openedUserList;
    @SerializedName("overdue_time_text")
    private String overdueTimeText;
    @SerializedName("red_envelope_owner_info")
    private OwnerInfo ownerInfo;
    @Expose
    private String ownerScid;
    @SerializedName("pre_load_url")
    private String preloadUrl;
    @SerializedName("result")
    private int receiveResult;
    @Expose
    private String redEnvelopeSn;
    @SerializedName("result_text")
    private String resultText;
    @SerializedName("show_jump_url")
    private boolean showJumpUrl;
    private boolean success;
    @SerializedName("total_amount")
    private int totalAmount;
    @SerializedName("total_count")
    private int totalCount;
    @SerializedName("total_opened_amount")
    private int totalOpenedAmount;
    @SerializedName("total_opened_count")
    private int totalOpenedCount;
    private String wish;

    public static boolean forwardRedDetailList(ChatReceiveInfo chatReceiveInfo) {
        return chatReceiveInfo != null && chatReceiveInfo.getForwardType() == 2;
    }

    public static boolean showDialog(ChatReceiveInfo chatReceiveInfo) {
        return chatReceiveInfo != null && chatReceiveInfo.getForwardType() == 1;
    }

    public static boolean showErrorToast(ChatReceiveInfo chatReceiveInfo) {
        if (chatReceiveInfo == null) {
            return true;
        }
        return (chatReceiveInfo.getForwardType() == 1 || chatReceiveInfo.getForwardType() == 2) ? false : true;
    }

    public static boolean checkTypeValid(ChatReceiveInfo chatReceiveInfo) {
        if (chatReceiveInfo == null) {
            return false;
        }
        return true;
    }

    public static String getErrorToastString(ChatReceiveInfo chatReceiveInfo) {
        if (chatReceiveInfo == null) {
            return ImString.getString((int) R.string.app_timeline_red_envelope_detail_error_network_hint);
        }
        if (TextUtils.isEmpty(chatReceiveInfo.getResultText())) {
            return ImString.getString((int) R.string.app_timeline_chat_red_packet_error_default_text);
        }
        return chatReceiveInfo.getResultText();
    }

    public List<ChatOpenedUser> getOpenedUserList() {
        if (this.openedUserList == null) {
            this.openedUserList = new ArrayList(0);
        }
        return this.openedUserList;
    }

    public static boolean showWishDesc(ChatReceiveInfo chatReceiveInfo) {
        if (chatReceiveInfo.getReceiveResult() == 1) {
            return true;
        }
        return false;
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class OwnerInfo {
        private String avatar;
        @SerializedName("display_name")
        private String displayName;
        private String scid;
        @SerializedName("user_info_url")
        private String userInfoUrl;

        public void setAvatar(String str) {
            this.avatar = str;
        }

        public void setDisplayName(String str) {
            this.displayName = str;
        }

        public void setScid(String str) {
            this.scid = str;
        }

        public void setUserInfoUrl(String str) {
            this.userInfoUrl = str;
        }

        public String getAvatar() {
            return this.avatar;
        }

        public String getDisplayName() {
            return this.displayName;
        }

        public String getScid() {
            return this.scid;
        }

        public String getUserInfoUrl() {
            return this.userInfoUrl;
        }
    }

    public void setAllOpened(boolean z) {
        this.isAllOpened = z;
    }

    public void setAllOpenedDuration(long j) {
        this.allOpenedDuration = j;
    }

    public void setAllOpenedTime(long j) {
        this.allOpenedTime = j;
    }

    public void setChangeToReceived(boolean z) {
        this.changeToReceived = z;
    }

    public void setCursor(String str) {
        this.cursor = str;
    }

    public void setDispendsType(int i) {
        this.dispendsType = i;
    }

    public void setForwardType(int i) {
        this.forwardType = i;
    }

    public void setGroupRedEnvelope(boolean z) {
        this.isGroupRedEnvelope = z;
    }

    public void setH5PageUrl(String str) {
        this.h5PageUrl = str;
    }

    public void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public void setInvalidTime(long j) {
        this.invalidTime = j;
    }

    public void setJumpUrlText(String str) {
        this.jumpUrlText = str;
    }

    public void setMaxSeqNo(int i) {
        this.maxSeqNo = i;
    }

    public void setMsgId(String str) {
        this.msgId = str;
    }

    public void setOpenAmount(int i) {
        this.openAmount = i;
    }

    public void setOpenedUserList(List<ChatOpenedUser> list) {
        this.openedUserList = list;
    }

    public void setOverdueTimeText(String str) {
        this.overdueTimeText = str;
    }

    public void setOwner(boolean z) {
        this.isOwner = z;
    }

    public void setOwnerInfo(OwnerInfo ownerInfo) {
        this.ownerInfo = ownerInfo;
    }

    public void setOwnerScid(String str) {
        this.ownerScid = str;
    }

    public void setPreloadUrl(String str) {
        this.preloadUrl = str;
    }

    public void setReceiveResult(int i) {
        this.receiveResult = i;
    }

    public void setRedEnvelopeSn(String str) {
        this.redEnvelopeSn = str;
    }

    public void setResultText(String str) {
        this.resultText = str;
    }

    public void setShowJumpUrl(boolean z) {
        this.showJumpUrl = z;
    }

    public void setSuccess(boolean z) {
        this.success = z;
    }

    public void setTotalAmount(int i) {
        this.totalAmount = i;
    }

    public void setTotalCount(int i) {
        this.totalCount = i;
    }

    public void setTotalOpenedAmount(int i) {
        this.totalOpenedAmount = i;
    }

    public void setTotalOpenedCount(int i) {
        this.totalOpenedCount = i;
    }

    public void setWish(String str) {
        this.wish = str;
    }

    public long getAllOpenedDuration() {
        return this.allOpenedDuration;
    }

    public long getAllOpenedTime() {
        return this.allOpenedTime;
    }

    public String getCursor() {
        return this.cursor;
    }

    public int getDispendsType() {
        return this.dispendsType;
    }

    public int getForwardType() {
        return this.forwardType;
    }

    public String getH5PageUrl() {
        return this.h5PageUrl;
    }

    public long getInvalidTime() {
        return this.invalidTime;
    }

    public String getJumpUrlText() {
        return this.jumpUrlText;
    }

    public int getMaxSeqNo() {
        return this.maxSeqNo;
    }

    public String getMsgId() {
        return this.msgId;
    }

    public int getOpenAmount() {
        return this.openAmount;
    }

    public String getOverdueTimeText() {
        return this.overdueTimeText;
    }

    public OwnerInfo getOwnerInfo() {
        return this.ownerInfo;
    }

    public String getOwnerScid() {
        return this.ownerScid;
    }

    public String getPreloadUrl() {
        return this.preloadUrl;
    }

    public int getReceiveResult() {
        return this.receiveResult;
    }

    public String getRedEnvelopeSn() {
        return this.redEnvelopeSn;
    }

    public String getResultText() {
        return this.resultText;
    }

    public int getTotalAmount() {
        return this.totalAmount;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public int getTotalOpenedAmount() {
        return this.totalOpenedAmount;
    }

    public int getTotalOpenedCount() {
        return this.totalOpenedCount;
    }

    public String getWish() {
        return this.wish;
    }

    public boolean isAllOpened() {
        return this.isAllOpened;
    }

    public boolean isChangeToReceived() {
        return this.changeToReceived;
    }

    public boolean isGroupRedEnvelope() {
        return this.isGroupRedEnvelope;
    }

    public boolean isHasMore() {
        return this.hasMore;
    }

    public boolean isOwner() {
        return this.isOwner;
    }

    public boolean isShowJumpUrl() {
        return this.showJumpUrl;
    }

    public boolean isSuccess() {
        return this.success;
    }
}
