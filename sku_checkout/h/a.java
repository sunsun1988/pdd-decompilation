package com.xunmeng.pinduoduo.sku_checkout.h;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends Trackable<SkuItem> implements com.xunmeng.pinduoduo.sku.g.a {
    @Override // com.xunmeng.pinduoduo.sku.g.a
    public void a(Context context) {
        if (TextUtils.equals("sku_item_place_holder_invisible", ((SkuItem) this.t).desc)) {
            return;
        }
        EventTrackSafetyUtils.with(context).pageElSn(432196).pageSection("sku_selector").pageElement("show_mode_btn").appendSafely("idx", (Object) Integer.valueOf(((SkuItem) this.t).realPos)).impr().track();
    }

    public a(SkuItem skuItem) {
        super(skuItem);
    }
}
