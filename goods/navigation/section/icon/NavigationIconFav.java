package com.xunmeng.pinduoduo.goods.navigation.section.icon;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.m.a.c;
import com.xunmeng.pinduoduo.goods.model.b;
import com.xunmeng.pinduoduo.goods.model.m;
import com.xunmeng.pinduoduo.goods.navigation.b;
import com.xunmeng.pinduoduo.goods.service.a.a;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.goods.util.e;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class NavigationIconFav extends BaseNavigationIcon implements View.OnClickListener, b.a {
    private b i;
    private boolean j;
    private b.a k;

    @Override // com.xunmeng.pinduoduo.goods.model.b.a
    public void a(boolean z, Object obj) {
        int i;
        int i2;
        if (this.j == z) {
            return;
        }
        this.j = z;
        if (this.c != null) {
            IconSVGView iconSVGView = this.c;
            if (z) {
                i2 = R.string.goods_detail_nav_icon_has_fav;
            } else {
                i2 = R.string.goods_detail_nav_icon_fav;
            }
            iconSVGView.setText(ImString.get(i2));
            if (z) {
                this.c.setTextColor(e.a(-2085340, -3858924));
            } else {
                this.c.setTextColor(-6513508);
            }
        }
        if (z) {
            i = R.string.goods_detail_nav_has_fav;
        } else {
            i = R.string.goods_detail_nav_fav;
        }
        String str = ImString.get(i);
        ay.j(this, str);
        l.O(this.b, str);
        setClipChildren(false);
        int x = ay.x(this.b);
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = x;
            this.b.setLayoutParams(layoutParams);
        }
    }

    public void f(ProductDetailFragment productDetailFragment, m mVar, b.a aVar) {
        this.k = aVar;
        g(productDetailFragment, mVar);
    }

    public void g(ProductDetailFragment productDetailFragment, m mVar) {
        if (mVar != null && productDetailFragment != null) {
            if (this.i == null) {
                com.xunmeng.pinduoduo.goods.model.b bVar = new com.xunmeng.pinduoduo.goods.model.b(productDetailFragment, mVar, this.k);
                this.i = bVar;
                bVar.b = this;
            } else if (!TextUtils.equals(mVar.u(), this.i.f16059a)) {
                this.i.onCleared();
                com.xunmeng.pinduoduo.goods.model.b bVar2 = new com.xunmeng.pinduoduo.goods.model.b(productDetailFragment, mVar, this.k);
                this.i = bVar2;
                bVar2.b = this;
            }
            a.h(Float.NaN, 16.0f, this.b);
        }
    }

    public void h() {
        com.xunmeng.pinduoduo.goods.model.b bVar = this.i;
        if (bVar != null) {
            bVar.c();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073DN", "0");
        if (aa.a()) {
            return;
        }
        com.xunmeng.pinduoduo.goods.model.b bVar = this.i;
        if (bVar != null) {
            bVar.d(this.j);
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073El", "0");
        c.a(50000, "GoodsDetail.NavigationIconFav#click", "model is empty");
    }

    public NavigationIconFav(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.j = false;
    }

    public NavigationIconFav(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.j = false;
    }

    @Override // com.xunmeng.pinduoduo.goods.navigation.section.icon.BaseNavigationIcon
    protected void e() {
        this.d = LayoutInflater.from(getContext()).inflate(R.layout.pdd_res_0x7f0c07c0, (ViewGroup) this, true);
        this.b = (TextView) findViewById(R.id.pdd_res_0x7f091872);
        this.c = (IconSVGView) findViewById(R.id.pdd_res_0x7f090a82);
        this.d.setOnClickListener(this);
    }
}
