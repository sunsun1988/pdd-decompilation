package com.xunmeng.pinduoduo.index.promotion;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.app_dynamic_view.e.e;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.q;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class PromotionGoodsEntity implements Serializable {
    public static final int TYPE_DYNAMIC = 1;
    public static final int TYPE_GOODS = 0;
    private JsonElement data;
    private JsonElement dy_template;
    public transient DynamicViewEntity dynamicViewEntity;
    @SerializedName("feeds_id")
    private String feedsId;
    public transient com.xunmeng.pinduoduo.app_base_category.entity.a goods;
    public int type;

    private boolean equals(PromotionGoodsEntity promotionGoodsEntity) {
        if (promotionGoodsEntity == null) {
            return false;
        }
        return isSameFeedsId(promotionGoodsEntity);
    }

    private boolean isSameFeedsId(PromotionGoodsEntity promotionGoodsEntity) {
        if (promotionGoodsEntity != null && !TextUtils.isEmpty(getFeedsId()) && !TextUtils.isEmpty(promotionGoodsEntity.getFeedsId())) {
            return TextUtils.equals(getFeedsId(), promotionGoodsEntity.getFeedsId());
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return equals((PromotionGoodsEntity) obj);
        }
        return false;
    }

    public String getFeedsId() {
        if (!TextUtils.isEmpty(this.feedsId)) {
            return this.feedsId;
        }
        com.xunmeng.pinduoduo.app_base_category.entity.a aVar = this.goods;
        if (aVar != null) {
            return aVar.getGoodsId();
        }
        DynamicViewEntity dynamicViewEntity = this.dynamicViewEntity;
        if (dynamicViewEntity != null) {
            return String.valueOf(q.c(dynamicViewEntity.getData(), this.dynamicViewEntity.getDyTemplate()));
        }
        return null;
    }

    public int hashCode() {
        DynamicViewEntity dynamicViewEntity = this.dynamicViewEntity;
        if (dynamicViewEntity != null) {
            return dynamicViewEntity.hashCode();
        }
        com.xunmeng.pinduoduo.app_base_category.entity.a aVar = this.goods;
        if (aVar == null) {
            return super.hashCode();
        }
        return aVar.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isValid() {
        int i = this.type;
        if (i == 0) {
            if (this.goods == null) {
                return false;
            }
            return true;
        } else if (i != 1 || this.dynamicViewEntity == null) {
            return false;
        } else {
            return true;
        }
    }

    public void parseData() {
        int i = this.type;
        if (i == 0) {
            this.goods = (com.xunmeng.pinduoduo.app_base_category.entity.a) JSONFormatUtils.fromJson(this.data, com.xunmeng.pinduoduo.app_base_category.entity.a.class);
        } else if (i == 1) {
            DynamicViewEntity dynamicViewEntity = new DynamicViewEntity();
            dynamicViewEntity.setData(this.data);
            dynamicViewEntity.setDyTemplate(this.dy_template);
            if (e.b(dynamicViewEntity) && com.xunmeng.pinduoduo.app_dynamic_view.a.a.b(dynamicViewEntity.getDynamicTemplateEntity())) {
                this.dynamicViewEntity = dynamicViewEntity;
            }
        }
    }
}
