package com.xunmeng.pinduoduo.order.entity;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.deprecated.chat.entity.CommentInfo;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class o {
    @SerializedName("goods_id")

    /* renamed from: a  reason: collision with root package name */
    public String f18772a;
    @SerializedName("price")
    public long b;
    @SerializedName(CommentInfo.CARD_COMMENT)
    public String c;
    @SerializedName("image_url")
    public String d;
    @SerializedName("link_url")
    public String e;
    @SerializedName("p_rec")
    public JsonElement f;

    public boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        return TextUtils.equals(this.f18772a, ((o) obj).f18772a);
    }

    public int hashCode() {
        String str = this.f18772a;
        if (str != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        }
        return 0;
    }
}
