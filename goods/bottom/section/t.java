package com.xunmeng.pinduoduo.goods.bottom.section;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class t extends s {
    private boolean D;
    private boolean E;
    private final int F;
    private final int G;

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.s, com.xunmeng.pinduoduo.goods.j.c.a
    public void onLegoRenderWithDataEnd(GoodsDynamicSection goodsDynamicSection) {
        if (this.w != null && goodsDynamicSection != null) {
            int i = this.w.b;
            if (i == 1 && !this.D) {
                this.D = true;
                com.xunmeng.pinduoduo.goods.dynamic.b.b.d(this.f15692a, goodsDynamicSection.getTrackList());
                return;
            } else if (i == 2 && !this.E) {
                this.E = true;
                com.xunmeng.pinduoduo.goods.dynamic.b.b.d(this.f15692a, goodsDynamicSection.getTrackList());
                return;
            } else {
                return;
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073A2", "0");
    }

    public t(ProductDetailFragment productDetailFragment, String str) {
        super(productDetailFragment, str);
        this.D = false;
        this.E = false;
        this.F = 1;
        this.G = 2;
    }
}
