package com.xunmeng.pinduoduo.review.entity;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.api_review.entity.Comment;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j {
    @SerializedName("id")

    /* renamed from: a  reason: collision with root package name */
    public String f19784a;
    @SerializedName("goods_name")
    public String b;
    @SerializedName("goods_id")
    public String c;
    @SerializedName("avatar")
    public String d;
    @SerializedName("nick_name")
    public String e;
    @SerializedName("review_id")
    public String f;
    @SerializedName("expert_status")
    public int g;
    @SerializedName("expert_categories_text")
    public String h;
    @SerializedName("expert_jump_url")
    public String i;
    @SerializedName("expert_icon_url")
    public String j;
    @SerializedName("title")
    public String k;
    @SerializedName(LiveChatRichSpan.CONTENT_TYPE_CONTENT)
    public String l;
    @SerializedName("first_picture")
    public Comment.PicturesEntity m;
    @SerializedName("detail_url")
    public String n;
    @SerializedName("show_pgc_detail_text")
    public String o;
    @SerializedName("pgc_detail_title_text")
    public String p;
    @SerializedName("goods_thumb_url")
    public String q;
    @SerializedName("goods_jump_url")
    public String r;
    @SerializedName("is_favored")
    public boolean s;
    @SerializedName("favor_count")
    public int t;
    @SerializedName("prec_json")
    public JsonElement u;
    @SerializedName("show_expert_info")
    public boolean v;
    @SerializedName("picture_list")
    private List<Comment.PicturesEntity> w;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (!TextUtils.equals(jVar.f19784a, this.f19784a) || !TextUtils.equals(jVar.b, this.b) || !TextUtils.equals(jVar.f, this.f) || !TextUtils.equals(jVar.c, this.c) || !TextUtils.equals(jVar.e, this.e)) {
            return false;
        }
        String str = this.l;
        return TextUtils.equals(str, str);
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        String str = this.f19784a;
        int i5 = 0;
        if (str != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        } else {
            i = 0;
        }
        int i6 = i * 31;
        String str2 = this.b;
        if (str2 != null) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
        } else {
            i2 = 0;
        }
        int i7 = (i6 + i2) * 31;
        String str3 = this.l;
        if (str3 != null) {
            i3 = com.xunmeng.pinduoduo.aop_defensor.l.i(str3);
        } else {
            i3 = 0;
        }
        int i8 = (i7 + i3) * 31;
        String str4 = this.f;
        if (str4 != null) {
            i4 = com.xunmeng.pinduoduo.aop_defensor.l.i(str4);
        } else {
            i4 = 0;
        }
        int i9 = (i8 + i4) * 31;
        String str5 = this.c;
        if (str5 != null) {
            i5 = com.xunmeng.pinduoduo.aop_defensor.l.i(str5);
        }
        return i9 + i5;
    }
}
