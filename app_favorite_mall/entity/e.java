package com.xunmeng.pinduoduo.app_favorite_mall.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e {
    @SerializedName("success")
    private boolean c;
    @SerializedName("result")
    private a d;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {
        @SerializedName("goods_list")
        private List<c> b;

        public List<c> a() {
            return this.b;
        }
    }

    public boolean a() {
        return this.c;
    }

    public a b() {
        return this.d;
    }
}
