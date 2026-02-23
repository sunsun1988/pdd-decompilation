package com.xunmeng.pinduoduo.chat.service.chatInfo;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.MallRecordInfo;
import java.io.Serializable;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ChatInfo implements Serializable {
    @SerializedName("banner_text_hint")
    private List<Object> bannerTextHint;
    @SerializedName("function_control")
    private FunctionControl functionControl;
    @SerializedName("group_info")
    private GroupInfo groupInfo;
    @SerializedName("mall_id")
    private String mallId;
    @SerializedName("mall_info")
    private ChatMallInfo mallInfo;
    @SerializedName("page_title")
    private String pageTitle;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class FunctionControl implements Serializable {
        @SerializedName("action_bubbles")
        private boolean actionBubbles;
        @SerializedName("action_complain")
        private boolean actionComplain;
        @SerializedName("action_order")
        private boolean actionOrder;
        @SerializedName("action_service_progress")
        private boolean actionServiceProgress;
        @SerializedName("action_to_mall")
        private boolean action_to_mall;
        @SerializedName("combine_payment")
        private boolean combinePayment;
        @SerializedName("forward")
        private boolean forward;
        @SerializedName("location")
        private boolean location;
        @SerializedName("red_envolope")
        private boolean redEnvolope;
        @SerializedName("right_nav_item")
        private boolean rightNavItem;
        @SerializedName("video_call")
        private boolean videoCall;
        @SerializedName("videotape")
        private boolean videotape;
        @SerializedName("voice_call")
        private boolean voiceCall;
        @SerializedName("withdraw")
        private boolean withdraw;

        public String toString() {
            return "FunctionControl{combinePayment=" + this.combinePayment + ", redEnvolope=" + this.redEnvolope + ", actionBubbles=" + this.actionBubbles + ", rightNavItem=" + this.rightNavItem + ", actionOrder=" + this.actionOrder + ", actionComplain=" + this.actionComplain + ", videotape=" + this.videotape + ", voiceCall=" + this.voiceCall + ", action_to_mall=" + this.action_to_mall + ", location=" + this.location + ", forward=" + this.forward + ", actionServiceProgress=" + this.actionServiceProgress + '}';
        }

        public boolean forward() {
            return this.forward;
        }

        public boolean isActionBubbles() {
            return this.actionBubbles;
        }

        public boolean isActionComplain() {
            return this.actionComplain;
        }

        public boolean isActionOrder() {
            return this.actionOrder;
        }

        public boolean isActionServiceProgress() {
            return this.actionServiceProgress;
        }

        public boolean isAction_to_mall() {
            return this.action_to_mall;
        }

        public boolean isCombinePayment() {
            return this.combinePayment;
        }

        public boolean isLocation() {
            return this.location;
        }

        public boolean isRedEnvolope() {
            return this.redEnvolope;
        }

        public boolean isRightNavItem() {
            return this.rightNavItem;
        }

        public boolean isVideoCall() {
            return this.videoCall;
        }

        public boolean isVideotape() {
            return this.videotape;
        }

        public boolean isVoiceCall() {
            return this.voiceCall;
        }

        public boolean isWithdraw() {
            return this.withdraw;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class GroupInfo implements Serializable {
        @SerializedName("avatar")
        public String avatar;
        @SerializedName("contains_logistic")
        public boolean containsLogistic;
        @SerializedName("name")
        public String name;

        public String toString() {
            return "GroupInfo{containsLogistic=" + this.containsLogistic + ", name='" + this.name + "', avatar='" + this.avatar + "'}";
        }
    }

    public static ChatInfo fromMallRecord(MallRecordInfo mallRecordInfo) {
        if (mallRecordInfo == null) {
            return null;
        }
        ChatInfo chatInfo = new ChatInfo();
        chatInfo.setMallId(mallRecordInfo.getMallId());
        ChatMallInfo chatMallInfo = (ChatMallInfo) com.xunmeng.pinduoduo.chat.api.foundation.f.a(mallRecordInfo.getExtInfo(), ChatMallInfo.class);
        if (chatMallInfo == null) {
            chatMallInfo = new ChatMallInfo();
        }
        if (TextUtils.isEmpty(chatMallInfo.getMallId())) {
            chatMallInfo.setMall_id(mallRecordInfo.getMallId());
        }
        if (TextUtils.isEmpty(chatMallInfo.getMallName())) {
            chatMallInfo.setMallName(mallRecordInfo.getMallName());
        }
        if (TextUtils.isEmpty(chatMallInfo.getLogo())) {
            chatMallInfo.setLogo(mallRecordInfo.getMallAvatar());
        }
        chatInfo.setMallInfo(chatMallInfo);
        chatInfo.setFunctionControl((FunctionControl) com.xunmeng.pinduoduo.chat.api.foundation.f.a(mallRecordInfo.getFunctionControl(), FunctionControl.class));
        return chatInfo;
    }

    public String getMallId() {
        if (!TextUtils.isEmpty(this.mallId)) {
            return this.mallId;
        }
        ChatMallInfo chatMallInfo = this.mallInfo;
        if (chatMallInfo != null && !TextUtils.isEmpty(chatMallInfo.getMallId())) {
            return this.mallInfo.getMallId();
        }
        return com.pushsdk.a.d;
    }

    public MallRecordInfo toMallRecord() {
        MallRecordInfo mallRecordInfo = new MallRecordInfo();
        mallRecordInfo.setMallName((String) m.b.a(getMallInfo()).g(a.f12790a).c(com.pushsdk.a.d));
        mallRecordInfo.setMallId((String) m.b.a(getMallId()).c(com.pushsdk.a.d));
        mallRecordInfo.setMallAvatar((String) m.b.a(getMallInfo()).g(b.f12800a).c(com.pushsdk.a.d));
        mallRecordInfo.setExtInfo(com.xunmeng.pinduoduo.chat.api.foundation.f.e(getMallInfo()));
        mallRecordInfo.setFunctionControl(com.xunmeng.pinduoduo.chat.api.foundation.f.e(getFunctionControl()));
        return mallRecordInfo;
    }

    public void setFunctionControl(FunctionControl functionControl) {
        this.functionControl = functionControl;
    }

    public void setMallId(String str) {
        this.mallId = str;
    }

    public void setMallInfo(ChatMallInfo chatMallInfo) {
        this.mallInfo = chatMallInfo;
    }

    public List<Object> getBannerTextHint() {
        return this.bannerTextHint;
    }

    public FunctionControl getFunctionControl() {
        return this.functionControl;
    }

    public GroupInfo getGroupInfo() {
        return this.groupInfo;
    }

    public ChatMallInfo getMallInfo() {
        return this.mallInfo;
    }

    public String getPageTitle() {
        return this.pageTitle;
    }
}
