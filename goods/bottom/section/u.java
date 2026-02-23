package com.xunmeng.pinduoduo.goods.bottom.section;

import android.text.TextUtils;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class u extends ab {
    @Override // com.xunmeng.pinduoduo.goods.bottom.section.ab
    protected void w() {
        if (!this.G && this.F != null) {
            this.G = true;
            com.xunmeng.pinduoduo.goods.dynamic.b.b.d(this.f15692a, this.F.f());
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.ab
    protected com.xunmeng.pinduoduo.goods.entity.n b(com.xunmeng.pinduoduo.goods.model.m mVar) {
        return com.xunmeng.pinduoduo.goods.model.n.r(mVar);
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.ab, android.view.View.OnClickListener
    public void onClick(View view) {
        if (!com.xunmeng.pinduoduo.util.aa.a() && this.F != null) {
            com.xunmeng.pinduoduo.goods.dynamic.b.b.f(this.f15692a, this.F.d);
            String str = this.F.c;
            Logger.logI("GoodsDetail.MpuPayBottomSection", "onClick, jumpUrl=" + str, "0");
            if (!TextUtils.isEmpty(str)) {
                RouterService.getInstance().go(this.f15692a, str, null);
            }
        }
    }

    public u(ProductDetailFragment productDetailFragment) {
        super(productDetailFragment);
    }
}
