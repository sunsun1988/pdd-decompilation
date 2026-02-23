package com.xunmeng.pinduoduo.app_base_category.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.android_ui.entity.d;
import com.xunmeng.pinduoduo.basekit.util.q;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends d implements b {
    @SerializedName("feeds_id")

    /* renamed from: a  reason: collision with root package name */
    private String f6947a;
    @SerializedName("freq_buyer")
    public com.xunmeng.pinduoduo.app_base_category.a.b b;
    @SerializedName("multi_line_goods_name")
    public boolean c;

    @Override // com.xunmeng.pinduoduo.entity.Goods
    public int hashCode() {
        return q.c(Integer.valueOf(super.hashCode()), getFeedsId());
    }

    @Override // com.xunmeng.pinduoduo.entity.Goods
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return a((b) obj);
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_base_category.entity.b
    public String getFeedsId() {
        if (!TextUtils.isEmpty(this.f6947a)) {
            return this.f6947a;
        }
        return this.goods_id;
    }

    public boolean a(b bVar) {
        return c.a(this, bVar);
    }
}
