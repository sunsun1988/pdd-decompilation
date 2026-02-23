package com.xunmeng.pinduoduo.deprecated.chat.entity;

import com.xunmeng.pinduoduo.apollo.a;
import com.xunmeng.pinduoduo.chat.api.entity.chat.BaseInfo;
import com.xunmeng.pinduoduo.deprecated.commonChat.common.entity.CommonCardState;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ChatPaySuccess implements BaseInfo {
    private String color;
    private String openColor;
    private boolean showWithdrawalButton;
    private CommonCardState state;

    public boolean isShowWithdrawalButton() {
        if (a.l().s("app_chat_show_withdraw_5570", true)) {
            return this.showWithdrawalButton;
        }
        return false;
    }

    public void setColor(String str) {
        this.color = str;
    }

    public void setOpenColor(String str) {
        this.openColor = str;
    }

    public void setShowWithdrawalButton(boolean z) {
        this.showWithdrawalButton = z;
    }

    public void setState(CommonCardState commonCardState) {
        this.state = commonCardState;
    }

    public String getColor() {
        return this.color;
    }

    public String getOpenColor() {
        return this.openColor;
    }

    public CommonCardState getState() {
        return this.state;
    }
}
