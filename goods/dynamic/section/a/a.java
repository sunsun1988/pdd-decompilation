package com.xunmeng.pinduoduo.goods.dynamic.section.a;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.entity.section.data.b;
import com.xunmeng.pinduoduo.goods.holder.av;
import com.xunmeng.pinduoduo.goods.holder.c;
import com.xunmeng.pinduoduo.goods.model.m;
import com.xunmeng.pinduoduo.goods.util.ae;
import com.xunmeng.pinduoduo.goods.util.ao;
import com.xunmeng.pinduoduo.goods.util.d;
import com.xunmeng.pinduoduo.goods.util.q;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.aa;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends av implements View.OnClickListener, c, ao {
    private Context b;
    private View c;
    private TextView d;
    private TextView e;
    private ItemFlex f;
    private b g;
    private boolean h;

    @Override // com.xunmeng.pinduoduo.goods.util.ao
    public void C(boolean z) {
        if (z && !this.h && this.g != null) {
            this.h = true;
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.b).b(7437653).h("title", this.g.f15836a).o().p();
        }
    }

    public a(View view) {
        super(view);
        this.b = view.getContext();
        this.c = view.findViewById(R.id.pdd_res_0x7f090e2f);
        this.d = (TextView) view.findViewById(R.id.tv_content);
        this.e = (TextView) view.findViewById(R.id.tv_title);
        com.xunmeng.pinduoduo.goods.utils.b.h(this.c, this);
    }

    public static int a(m mVar) {
        com.xunmeng.pinduoduo.goods.entity.section.data.a aVar;
        GoodsDynamicSection b = com.xunmeng.pinduoduo.goods.dynamic.b.b.b(mVar, 16454657);
        if (b == null || (aVar = (com.xunmeng.pinduoduo.goods.entity.section.data.a) b.getSectionData(com.xunmeng.pinduoduo.goods.entity.section.data.a.class)) == null) {
            return 0;
        }
        return d.c(aVar.a());
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void onBind(m mVar, ProductDetailFragment productDetailFragment, int i) {
        GoodsDynamicSection b = com.xunmeng.pinduoduo.goods.dynamic.b.b.b(mVar, getItemViewType());
        if (b == null) {
            l.T(this.itemView, 8);
            return;
        }
        com.xunmeng.pinduoduo.goods.entity.section.data.a aVar = (com.xunmeng.pinduoduo.goods.entity.section.data.a) b.getSectionData(com.xunmeng.pinduoduo.goods.entity.section.data.a.class);
        if (aVar == null) {
            l.T(this.itemView, 8);
            return;
        }
        List<b> a2 = aVar.a();
        if (a2 != null && !a2.isEmpty()) {
            int u = l.u(a2);
            int c = q.c(this.f, i, 16454657);
            if (c >= 0 && c < u) {
                b bVar = (b) l.y(a2, c);
                if (bVar == null) {
                    l.T(this.itemView, 8);
                    return;
                }
                this.g = bVar;
                String str = bVar.f15836a;
                String str2 = bVar.b;
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    int i2 = 0;
                    l.T(this.itemView, 0);
                    boolean z = true;
                    if (c + 1 != u) {
                        z = false;
                    }
                    com.xunmeng.pinduoduo.goods.utils.b.r(this.e, str);
                    com.xunmeng.pinduoduo.goods.utils.b.r(this.d, str2);
                    if (bVar.c) {
                        ae.m(this.d, this.c, this, 10);
                    } else {
                        com.xunmeng.pinduoduo.goods.utils.b.j(this.c, 8);
                        com.xunmeng.pinduoduo.goods.utils.b.x(this.d, Integer.MAX_VALUE);
                    }
                    View view = this.itemView;
                    int paddingLeft = this.itemView.getPaddingLeft();
                    int paddingTop = this.itemView.getPaddingTop();
                    int paddingRight = this.itemView.getPaddingRight();
                    if (z) {
                        i2 = com.xunmeng.pinduoduo.goods.utils.a.k;
                    }
                    view.setPadding(paddingLeft, paddingTop, paddingRight, i2);
                    return;
                }
                l.T(this.itemView, 8);
                return;
            }
            l.T(this.itemView, 8);
            return;
        }
        l.T(this.itemView, 8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!aa.a() && this.g != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Bh", "0");
            if (this.g.c) {
                this.g.c = false;
                com.xunmeng.pinduoduo.goods.utils.b.j(this.c, 8);
                com.xunmeng.pinduoduo.goods.utils.b.x(this.d, Integer.MAX_VALUE);
                com.xunmeng.pinduoduo.goods.utils.track.b.b(this.b).b(7437653).h("title", this.g.f15836a).n().p();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void setItemFlex(ItemFlex itemFlex) {
        this.f = itemFlex;
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void onBind(m mVar, ProductDetailFragment productDetailFragment) {
        com.xunmeng.pinduoduo.goods.holder.d.b(this, mVar, productDetailFragment);
    }
}
