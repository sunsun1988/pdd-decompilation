package com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.platform;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.foundation.b.f;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PlatformPromotionsVo implements Serializable {
    @SerializedName("not_use")
    private boolean notUse;
    @SerializedName("platform_promotion_consult_vos")
    private List<PlatformPromotionVo> platformPromotionVoList;

    public PlatformPromotionVo getOldForNewPlatformPromotionVo() {
        List<PlatformPromotionVo> list = this.platformPromotionVoList;
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(this.platformPromotionVoList);
            while (V.hasNext()) {
                PlatformPromotionVo platformPromotionVo = (PlatformPromotionVo) V.next();
                if (getTradeInInfo(platformPromotionVo) != null) {
                    platformPromotionVo.setNotUse(this.notUse);
                    return platformPromotionVo;
                }
            }
        }
        return null;
    }

    public PlatformPromotionVo getPlatformPromotionVo() {
        List<PlatformPromotionVo> list = this.platformPromotionVoList;
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(this.platformPromotionVoList);
            while (V.hasNext()) {
                PlatformPromotionVo platformPromotionVo = (PlatformPromotionVo) V.next();
                if (getTradeInInfo(platformPromotionVo) == null) {
                    platformPromotionVo.setNotUse(this.notUse);
                    return platformPromotionVo;
                }
            }
        }
        return null;
    }

    public List<JsonElement> getUsablePlatformPromotionIdentityList() {
        List<PlatformPromotionVo> list = this.platformPromotionVoList;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator V = l.V(this.platformPromotionVoList);
            while (V.hasNext()) {
                PlatformPromotionVo platformPromotionVo = (PlatformPromotionVo) V.next();
                if (platformPromotionVo.getPromotionStatus() == 1) {
                    arrayList.add(platformPromotionVo.getPromotionIdentityVo());
                }
            }
            return arrayList;
        }
        return null;
    }

    public com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.c.b getTradeInInfo(PlatformPromotionVo platformPromotionVo) {
        return (com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.c.b) f.c(platformPromotionVo).h(a.f21523a).h(b.f21524a).j(null);
    }

    public void setNotUse(boolean z) {
        this.notUse = z;
    }

    public boolean getNotUse() {
        return this.notUse;
    }
}
