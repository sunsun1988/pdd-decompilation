package com.xunmeng.pinduoduo.app_favorite_mall.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.entity.IconTag;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class FavIconTag extends IconTag {
    @SerializedName("biz_type")
    private int bizType;
    @SerializedName("icon_url")
    private String imageUrl;
    @SerializedName("sub_type")
    private int subType;
    @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
    private String text;
    @SerializedName("type")
    private int type;

    @Override // com.xunmeng.pinduoduo.entity.IconTag
    public String getUrl() {
        if (TextUtils.isEmpty(this.imageUrl)) {
            return super.getUrl();
        }
        return this.imageUrl;
    }

    public void setBizType(int i) {
        this.bizType = i;
    }

    public void setSubType(int i) {
        this.subType = i;
    }

    public void setText(String str) {
        this.text = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    @Override // com.xunmeng.pinduoduo.entity.IconTag
    public void setUrl(String str) {
        this.imageUrl = str;
    }

    public int getBizType() {
        return this.bizType;
    }

    public int getSubType() {
        return this.subType;
    }

    public String getText() {
        return this.text;
    }

    public int getType() {
        return this.type;
    }
}
