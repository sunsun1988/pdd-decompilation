package com.xunmeng.pinduoduo.favbase.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    @SerializedName("discount_detail_display_list")

    /* renamed from: a  reason: collision with root package name */
    public List<a> f15056a;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName("detail_text")

        /* renamed from: a  reason: collision with root package name */
        public C0641a f15057a;
        @SerializedName("child_texts")
        public List<C0641a> b;

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.favbase.entity.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static class C0641a {
            @SerializedName("promotion_name_text")

            /* renamed from: a  reason: collision with root package name */
            public String f15058a;
            @SerializedName("description_text")
            public String b;
            @SerializedName("amount_text")
            public String c;
        }
    }
}
