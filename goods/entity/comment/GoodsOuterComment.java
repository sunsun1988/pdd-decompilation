package com.xunmeng.pinduoduo.goods.entity.comment;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.deprecated.chat.entity.CommentInfo;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GoodsOuterComment {
    @SerializedName("avatar")
    private String avatar;
    @SerializedName(CommentInfo.CARD_COMMENT)
    private String comment;
    @SerializedName("name")
    private String name;
    @SerializedName("time")
    private String time;

    public String getAvatar() {
        return this.avatar;
    }

    public String getComment() {
        return this.comment;
    }

    public String getName() {
        return this.name;
    }

    public String getTime() {
        return this.time;
    }
}
