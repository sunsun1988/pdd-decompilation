package com.xunmeng.pinduoduo.deprecated.chat.entity;

import com.google.gson.annotations.SerializedName;
import com.pushsdk.a;
import com.xunmeng.pinduoduo.chat.api.entity.chat.BaseInfo;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ServiceCountDownEntity implements BaseInfo {
    @SerializedName("avatar")
    private String avatarUrl;
    private List<CommonCardButton> btns;
    @SerializedName("cs_name")
    private String csName;
    @SerializedName("page_el_sn")
    private int pageElSn;
    @SerializedName("pop_count_down")
    private int popCountDown;
    @SerializedName("post_text")
    private String postText;
    @SerializedName("pre_text")
    private String preText;
    @SerializedName("remain_time")
    private int remainTime;

    public List<CommonCardButton> getBtns() {
        if (this.btns == null) {
            this.btns = new ArrayList(0);
        }
        return this.btns;
    }

    public String getPreText() {
        if (this.preText == null) {
            this.preText = a.d;
        }
        return this.preText;
    }

    public void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public void setBtns(List<CommonCardButton> list) {
        this.btns = list;
    }

    public void setCsName(String str) {
        this.csName = str;
    }

    public void setPopCountDown(int i) {
        this.popCountDown = i;
    }

    public void setPostText(String str) {
        this.postText = str;
    }

    public void setPreText(String str) {
        this.preText = str;
    }

    public void setRemainTime(int i) {
        this.remainTime = i;
    }

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public String getCsName() {
        return this.csName;
    }

    public int getPageElSn() {
        return this.pageElSn;
    }

    public int getPopCountDown() {
        return this.popCountDown;
    }

    public String getPostText() {
        return this.postText;
    }

    public int getRemainTime() {
        return this.remainTime;
    }
}
