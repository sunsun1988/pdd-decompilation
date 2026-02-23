package com.xunmeng.pinduoduo.sku_checkout.j;

import android.view.View;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i {
    private final com.xunmeng.pinduoduo.sku.l.a c;
    private View d;
    private TagCloudLayout e;
    private com.xunmeng.pinduoduo.sku_checkout.a.c f;

    public void a(List<SkuItem> list, boolean z) {
        this.f.b = z;
        this.f.c(list, 1);
    }

    public void b(int i) {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.d, i);
    }

    public i(View view, com.xunmeng.pinduoduo.sku.l.a aVar) {
        this.c = aVar;
        this.d = view;
        this.e = (TagCloudLayout) view.findViewById(R.id.pdd_res_0x7f091636);
        com.xunmeng.pinduoduo.sku_checkout.a.c cVar = new com.xunmeng.pinduoduo.sku_checkout.a.c(view.getContext(), aVar, true);
        this.f = cVar;
        this.e.setAdapter(cVar);
    }
}
