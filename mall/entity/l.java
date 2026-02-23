package com.xunmeng.pinduoduo.mall.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.mall.entity.Comment;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class l {
    @SerializedName("goods_info")

    /* renamed from: a  reason: collision with root package name */
    public b f17604a;
    @SerializedName("buyer_info")
    public a b;
    @SerializedName("review_info")
    public c c;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        @SerializedName("nick_name")

        /* renamed from: a  reason: collision with root package name */
        public String f17605a;
        @SerializedName("avatar")
        public String b;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b {
        @SerializedName("goods_id")

        /* renamed from: a  reason: collision with root package name */
        public long f17606a;
        @SerializedName("goods_price")
        public String b;
        @SerializedName("price_type")
        public int c;
        @SerializedName("goods_img_url")
        public String d;
        @SerializedName("link_url")
        public String e;
        @SerializedName("goods_name")
        public String f;
        @SerializedName("spec_info")
        public String g;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class c {
        @SerializedName("review_id")

        /* renamed from: a  reason: collision with root package name */
        public String f17607a;
        @SerializedName("review_text")
        public String b;
        @SerializedName("buyer_recommend_tip")
        public String c;
        @SerializedName("review_img_list")
        public List<Comment.PicturesEntity> d;
        @SerializedName("review_video")
        public Comment.VideoEntity e;
    }
}
