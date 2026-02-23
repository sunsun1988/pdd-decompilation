package com.xunmeng.pinduoduo.mall.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class aj {
    @SerializedName("category_list")
    private List<GoodsCategoryEntity> c;
    @SerializedName("cat_url_flag")
    private boolean d;

    public List<GoodsCategoryEntity> a() {
        return this.c;
    }

    public boolean b() {
        return this.d;
    }
}
