package com.xunmeng.pinduoduo.goods.bottom.section;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class aa extends a {
    /* JADX INFO: Access modifiers changed from: protected */
    public final double C(com.xunmeng.pinduoduo.goods.model.m mVar) {
        if (com.xunmeng.pinduoduo.goods.model.n.j(mVar) != null) {
            return Math.ceil(ScreenUtil.getDisplayWidth(this.f15692a) * 0.356f);
        }
        return Math.ceil(ScreenUtil.getDisplayWidth(this.f15692a) * 0.64f);
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.a
    public void l(View view) {
        super.l(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 5;
            view.setLayoutParams(layoutParams);
        }
    }

    public aa(ProductDetailFragment productDetailFragment) {
        super(productDetailFragment);
    }
}
