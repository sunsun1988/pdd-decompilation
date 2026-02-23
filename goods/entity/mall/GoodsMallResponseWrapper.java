package com.xunmeng.pinduoduo.goods.entity.mall;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GoodsMallResponseWrapper {
    @SerializedName("mall_data")
    private GoodsMallEntity mMallResponse;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        GoodsMallEntity goodsMallEntity = this.mMallResponse;
        GoodsMallEntity goodsMallEntity2 = ((GoodsMallResponseWrapper) obj).mMallResponse;
        if (goodsMallEntity != null) {
            return goodsMallEntity.equals(goodsMallEntity2);
        }
        return goodsMallEntity2 == null;
    }

    public int hashCode() {
        GoodsMallEntity goodsMallEntity = this.mMallResponse;
        if (goodsMallEntity != null) {
            return goodsMallEntity.hashCode();
        }
        return 0;
    }

    public void setMallResponse(GoodsMallEntity goodsMallEntity) {
        this.mMallResponse = goodsMallEntity;
    }

    public GoodsMallEntity getMallResponse() {
        return this.mMallResponse;
    }
}
