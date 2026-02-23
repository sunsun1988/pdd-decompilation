package com.xunmeng.pinduoduo.index.promotion;

import com.google.gson.annotations.SerializedName;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.Serializable;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class PromotionCategoryApi implements Serializable {
    private static final String TAG = "PddHome.PromotionCategoryApi";
    @SerializedName("goods_list")
    private List<PromotionGoodsEntity> goodsList;
    private transient boolean hasMore = true;

    /* renamed from: org  reason: collision with root package name */
    private transient String f16679org;

    public void parseItems() {
        if (this.goodsList == null) {
            this.goodsList = Collections.emptyList();
        }
        if (l.u(this.goodsList) > 0) {
            Iterator V = l.V(this.goodsList);
            while (V.hasNext()) {
                PromotionGoodsEntity promotionGoodsEntity = (PromotionGoodsEntity) V.next();
                if (promotionGoodsEntity == null) {
                    PLog.logI(TAG, "remove item=" + promotionGoodsEntity, "0");
                    V.remove();
                } else {
                    promotionGoodsEntity.parseData();
                    if (!promotionGoodsEntity.isValid()) {
                        PLog.logI(TAG, "remove item=" + promotionGoodsEntity, "0");
                        V.remove();
                    }
                }
            }
        }
    }

    public void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public void setOrg(String str) {
        this.f16679org = str;
    }

    public List<PromotionGoodsEntity> getGoodsList() {
        return this.goodsList;
    }

    public String getOrg() {
        return this.f16679org;
    }

    public boolean isHasMore() {
        return this.hasMore;
    }
}
