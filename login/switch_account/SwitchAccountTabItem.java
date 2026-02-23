package com.xunmeng.pinduoduo.login.switch_account;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SwitchAccountTabItem {
    @SerializedName("account_type")
    private int accountType;
    @SerializedName("avatar")
    private String avatar;
    @SerializedName("change_login_type")
    private int changeLoginType;
    @SerializedName("ddid")
    private String ddid;
    @SerializedName("current_account")
    private boolean isCurrentAccount;
    @SerializedName("login_type")
    private int loginType;
    @SerializedName("nick_name")
    private String nickName;
    @SerializedName(GroupMemberFTSPO.UID)
    private String uid;

    public String getAvatar() {
        if (this.avatar == null) {
            this.avatar = com.pushsdk.a.d;
        }
        return this.avatar;
    }

    public String getDdid() {
        if (this.ddid == null) {
            this.ddid = com.pushsdk.a.d;
        }
        return this.ddid;
    }

    public String getNickName() {
        if (this.nickName == null) {
            this.nickName = com.pushsdk.a.d;
        }
        return this.nickName;
    }

    public String getUid() {
        if (this.uid == null) {
            this.uid = com.pushsdk.a.d;
        }
        return this.uid;
    }

    public int getChangeLoginType() {
        return this.changeLoginType;
    }

    public int getLoginType() {
        return this.loginType;
    }
}
