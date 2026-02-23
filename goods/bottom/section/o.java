package com.xunmeng.pinduoduo.goods.bottom.section;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.BottomSection;
import com.xunmeng.pinduoduo.goods.entity.OrderGrowthTip;
import com.xunmeng.pinduoduo.goods.util.ay;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class o extends aa {
    private ImageView D;
    private TextView b;
    private ImageView w;

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.a
    protected View k(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c07c7, viewGroup, false);
        this.b = (TextView) inflate.findViewById(R.id.tv_content);
        this.D = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f09268c);
        this.w = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090c5a);
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.a
    public void n(com.xunmeng.pinduoduo.goods.model.m mVar, com.xunmeng.pinduoduo.goods.entity.section.a.b bVar) {
        double d;
        BottomSection f = com.xunmeng.pinduoduo.goods.util.ab.f(mVar);
        if (f == null) {
            r(8);
            return;
        }
        OrderGrowthTip orderGrowthTip = f.getOrderGrowthTip();
        if (orderGrowthTip == null) {
            r(8);
            return;
        }
        com.xunmeng.pinduoduo.goods.utils.b.s(this.b, com.xunmeng.pinduoduo.goods.service.a.b.a(orderGrowthTip.getContents(), -1), TextView.BufferType.SPANNABLE);
        OrderGrowthTip.Icon icon = orderGrowthTip.getIcon();
        if (icon != null && !TextUtils.isEmpty(icon.getPictureUrl())) {
            ay.k(this.D, ScreenUtil.dip2px(icon.getWidth()), ScreenUtil.dip2px(icon.getHeight()));
            com.xunmeng.pinduoduo.goods.utils.b.j(this.D, 0);
            GlideUtils.with(this.f15692a).load(icon.getPictureUrl()).into(this.D);
        } else {
            com.xunmeng.pinduoduo.goods.utils.b.j(this.D, 8);
        }
        Double.isNaN(com.xunmeng.pinduoduo.goods.utils.a.t);
        com.xunmeng.pinduoduo.goods.utils.b.d(this.w, (int) (d - (C(mVar) / 2.0d)));
    }

    public o(ProductDetailFragment productDetailFragment) {
        super(productDetailFragment);
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.h, com.xunmeng.pinduoduo.goods.bottom.section.p
    public int x() {
        return com.xunmeng.pinduoduo.goods.utils.a.Y;
    }
}
