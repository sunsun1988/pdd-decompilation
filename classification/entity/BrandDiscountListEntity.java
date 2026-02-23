package com.xunmeng.pinduoduo.classification.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.q;
import java.util.ArrayList;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class BrandDiscountListEntity extends BaseChildData {
    @SerializedName("children")
    private ArrayList<BrandDiscountEntity> children;

    @Override // com.xunmeng.pinduoduo.classification.entity.TitleHeaderEntity
    public boolean equals(Object obj) {
        if (obj instanceof BrandDiscountListEntity) {
            return TextUtils.equals(((BrandDiscountListEntity) obj).getLinkUrl(), getLinkUrl());
        }
        return false;
    }

    public ArrayList<BrandDiscountEntity> getChildren() {
        ArrayList<BrandDiscountEntity> arrayList = this.children;
        if (arrayList == null) {
            return new ArrayList<>();
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.classification.entity.TitleHeaderEntity
    public int hashCode() {
        return q.b(getLinkUrl());
    }
}
