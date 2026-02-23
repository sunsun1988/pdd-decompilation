package com.xunmeng.pinduoduo.sku.l;

import android.view.View;
import android.view.Window;
import com.xunmeng.pinduoduo.drag.EasyTransitionOptions;
import com.xunmeng.pinduoduo.goods.model.aa;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface a {
    void D_(String str, String str2);

    Window O();

    View P();

    void aG(int i);

    aa aa();

    void ae(Boolean bool, boolean z, SkuItem... skuItemArr);

    String af(SkuItem skuItem);

    String ag(SkuItem skuItem);

    void ah(Map<String, EasyTransitionOptions.ViewAttrs> map, SkuItem skuItem);

    boolean ai();

    String aq();

    String ar();

    String as();
}
