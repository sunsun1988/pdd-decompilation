package com.xunmeng.pinduoduo.goods.h.b;

import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.holder.av;
import com.xunmeng.pinduoduo.goods.holder.c;
import com.xunmeng.pinduoduo.goods.holder.d;
import com.xunmeng.pinduoduo.goods.model.m;
import com.xunmeng.pinduoduo.goods.utils.b;
import com.xunmeng.pinduoduo.util.ItemFlex;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends av implements c {

    /* renamed from: a  reason: collision with root package name */
    public static final int f15882a = ScreenUtil.dip2px(42.0f);
    public static final int b = ScreenUtil.dip2px(38.0f);
    public static final int c = ScreenUtil.dip2px(26.0f);
    public static final int d = ScreenUtil.dip2px(12.0f);
    public static final int e = ScreenUtil.dip2px(80.0f);
    public static final int f = ScreenUtil.dip2px(62.0f);
    private ItemFlex h;
    private com.xunmeng.pinduoduo.goods.holder.b.a i;
    private View j;

    public static View g(Context context, int i, int i2) {
        LinearLayout linearLayout = new LinearLayout(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        linearLayout.setBackgroundColor(-1);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        View view = new View(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, ScreenUtil.dip2px(0.5f));
        layoutParams2.leftMargin = d;
        view.setLayoutParams(layoutParams2);
        view.setBackgroundColor(218103808);
        view.setId(R.id.pdd_res_0x7f09082b);
        l.T(view, 8);
        linearLayout.addView(view);
        ViewStub viewStub = new ViewStub(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, i2);
        viewStub.setId(R.id.pdd_res_0x7f09082f);
        viewStub.setInflatedId(-1);
        viewStub.setLayoutResource(i);
        viewStub.setLayoutParams(layoutParams3);
        linearLayout.addView(viewStub);
        return linearLayout;
    }

    private void p(JsonObject jsonObject, boolean z) {
        if (!z) {
            l.T(this.j, 8);
            return;
        }
        boolean z2 = true;
        if (com.xunmeng.pinduoduo.basekit.util.l.q(com.xunmeng.pinduoduo.basekit.util.l.g(jsonObject, "control"), "top_line") != 1) {
            z2 = false;
        }
        l.T(this.j, z2 ? 0 : 8);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void onBind(m mVar, ProductDetailFragment productDetailFragment, int i) {
        GoodsDynamicSection a2;
        ItemFlex itemFlex = this.h;
        if (itemFlex == null) {
            return;
        }
        ItemFlex.d extra = itemFlex.getExtra(i);
        if (!(extra instanceof com.xunmeng.pinduoduo.goods.dynamic.c.a) || (a2 = ((com.xunmeng.pinduoduo.goods.dynamic.c.a) extra).a()) == null) {
            return;
        }
        this.i.i(mVar, a2);
        com.xunmeng.pinduoduo.goods.holder.b.a aVar = this.i;
        if (aVar instanceof com.xunmeng.pinduoduo.goods.i.a) {
            ((com.xunmeng.pinduoduo.goods.i.a) aVar).C(false);
        }
        p(a2.getData(), b.l(this.i.b));
    }

    public a(View view, com.xunmeng.pinduoduo.goods.holder.b.a aVar, String str) {
        super(view);
        this.i = aVar;
        this.j = view.findViewById(R.id.pdd_res_0x7f09082b);
        this.i.g(view, R.id.pdd_res_0x7f09082c, R.id.pdd_res_0x7f09082f, str);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void setItemFlex(ItemFlex itemFlex) {
        this.h = itemFlex;
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void onBind(m mVar, ProductDetailFragment productDetailFragment) {
        d.b(this, mVar, productDetailFragment);
    }
}
