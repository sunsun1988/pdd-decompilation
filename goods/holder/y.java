package com.xunmeng.pinduoduo.goods.holder;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class y extends RecyclerView.ViewHolder implements c {
    private final String b;
    private IconSVGView c;
    private IconSVGView d;
    private TextView e;
    private View f;
    private View g;

    public y(View view) {
        super(view);
        this.b = "GoodsDetail.ProductAbnormalBanner";
        this.c = (IconSVGView) view.findViewById(R.id.icon);
        this.d = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f0908fa);
        TextView textView = (TextView) view.findViewById(R.id.tv_content);
        this.e = textView;
        if (textView != null && com.xunmeng.pinduoduo.goods.g.a.a() == 2) {
            this.e.setTag("PageLoadDetectorManager.goods_detail_abnormal");
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073BG", "0");
        }
        this.f = view.findViewById(R.id.pdd_res_0x7f0900de);
        this.g = view.findViewById(R.id.pdd_res_0x7f091580);
    }

    public static y a(ViewGroup viewGroup, LayoutInflater layoutInflater) {
        return new y(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0767, viewGroup, false));
    }

    private boolean h(GoodsResponse goodsResponse) {
        return !TextUtils.isEmpty(goodsResponse.getAbnormalSearchUrl());
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void onBind(com.xunmeng.pinduoduo.goods.model.m mVar, ProductDetailFragment productDetailFragment) {
        int i;
        int i2;
        int i3;
        int i4;
        GoodsResponse a2 = com.xunmeng.pinduoduo.goods.util.ab.a(mVar);
        if (a2 == null) {
            return;
        }
        boolean h = h(a2);
        if (h) {
            i = 17;
        } else {
            i = 0;
        }
        if (h) {
            i2 = 40;
        } else {
            i2 = 50;
        }
        if (h) {
            i3 = 87;
        } else {
            i3 = 96;
        }
        String statusExplain = a2.getStatusExplain();
        if (TextUtils.isEmpty(statusExplain)) {
            statusExplain = ImString.get(R.string.goods_detail_status_abnormal_content);
        }
        TextView textView = this.e;
        if (textView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, statusExplain);
        }
        GoodsViewModel fromContext = GoodsViewModel.fromContext(this.itemView.getContext());
        if (fromContext != null && fromContext.getTitleBarModel() != null) {
            i4 = fromContext.getTitleBarModel().l;
        } else {
            i4 = 0;
        }
        if (this.f.getLayoutParams() != null) {
            this.f.getLayoutParams().height = i4 + ScreenUtil.dip2px(i);
        }
        if (this.g.getLayoutParams() != null) {
            this.g.getLayoutParams().height = ScreenUtil.dip2px(i3);
        }
        Integer statusIcon = a2.getStatusIcon();
        if (statusIcon == null) {
            this.d.setVisibility(8);
            this.c.setVisibility(0);
            this.c.setFontSize(ScreenUtil.dip2px(i2));
            return;
        }
        float f = i2;
        if (this.d.setSVG(com.xunmeng.pinduoduo.aop_defensor.p.b(statusIcon), ScreenUtil.dip2px(f), -3355444)) {
            this.c.setVisibility(8);
            return;
        }
        this.d.setVisibility(8);
        this.c.setVisibility(0);
        this.c.setFontSize(ScreenUtil.dip2px(f));
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void setItemFlex(ItemFlex itemFlex) {
        d.c(this, itemFlex);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void onBind(com.xunmeng.pinduoduo.goods.model.m mVar, ProductDetailFragment productDetailFragment, int i) {
        d.a(this, mVar, productDetailFragment, i);
    }
}
