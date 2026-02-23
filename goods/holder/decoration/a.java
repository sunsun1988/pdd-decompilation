package com.xunmeng.pinduoduo.goods.holder.decoration;

import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.GoodsControl;
import com.xunmeng.pinduoduo.goods.entity.GoodsDecoration;
import com.xunmeng.pinduoduo.goods.util.ab;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.x;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class a extends RecyclerView.ViewHolder implements View.OnClickListener, PDDRecyclerView.IRecycleHolder, com.xunmeng.pinduoduo.goods.holder.c, e, com.xunmeng.pinduoduo.goods.o.b<Boolean> {

    /* renamed from: a  reason: collision with root package name */
    protected int f15946a;
    protected int b;
    protected ProductDetailFragment c;
    protected com.xunmeng.pinduoduo.goods.model.m d;
    protected View e;
    protected GoodsDecoration f;
    protected int g;
    protected boolean h;
    protected final int i;
    private ItemFlex v;

    private void x(GoodsViewModel goodsViewModel, int i, GoodsDecoration goodsDecoration) {
        this.b = 0;
        int displayWidth = ScreenUtil.getDisplayWidth();
        List<Integer> imageFoldHeightList = goodsViewModel.getImageFoldHeightList();
        if (i <= com.xunmeng.pinduoduo.aop_defensor.l.u(imageFoldHeightList) && i >= 0) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                i2 += p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(imageFoldHeightList, i3));
            }
            int u = u(goodsDecoration);
            if (i2 >= displayWidth) {
                this.h = false;
                o(false);
            } else {
                this.h = true;
                o(true);
                int i4 = i2 + u;
                if (i4 >= displayWidth) {
                    this.b = u - (i4 - displayWidth);
                }
            }
            if (i < com.xunmeng.pinduoduo.aop_defensor.l.u(imageFoldHeightList)) {
                imageFoldHeightList.set(i, Integer.valueOf(u));
                return;
            } else {
                imageFoldHeightList.add(Integer.valueOf(u));
                return;
            }
        }
        m(false);
    }

    private void w(GoodsDecoration goodsDecoration) {
        int u;
        if (this.b > 0 && goodsDecoration != null) {
            boolean n = n();
            ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
            if (n) {
                u = this.b;
            } else {
                u = u(goodsDecoration);
            }
            layoutParams.height = u;
        }
    }

    private int y(int i) {
        ItemFlex itemFlex = this.v;
        if (itemFlex != null) {
            return i - itemFlex.getPositionStart(16455424);
        }
        return -1;
    }

    public void j() {
        GoodsViewModel ac;
        int i;
        ProductDetailFragment productDetailFragment = this.c;
        if (productDetailFragment == null) {
            ac = null;
        } else {
            ac = productDetailFragment.ac();
        }
        if (ac == null) {
            return;
        }
        boolean z = false;
        if (n() && this.h) {
            int i2 = this.i;
            int i3 = -1;
            int i4 = this.b;
            int i5 = 16777215;
            if (i4 > 0) {
                if (i4 < i2 && (i = this.g) > 0) {
                    float f = 1.0f - ((i4 * 1.0f) / i2);
                    i5 = 16777215 + (((int) (255.0f * f)) << 24);
                    ac.abovePartMaskPos = i - 1;
                    ac.ratio = f;
                    m(true);
                    i2 = i4;
                }
            } else {
                if (this.g == ac.abovePartMaskPos && ac.ratio > 0.0f) {
                    i2 = (int) (this.i * ac.ratio);
                    i3 = (((int) (ac.ratio * 255.0f)) << 24) + 16777215;
                }
                k(z, i2, i3, i5);
                return;
            }
            z = true;
            k(z, i2, i3, i5);
            return;
        }
        k(false, 0, 0, 0);
    }

    public void k(boolean z, int i, int i2, int i3) {
        if (!z) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.e, 8);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.e, 0);
        ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
        layoutParams.height = i;
        this.e.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{i2, i3});
        if (Build.VERSION.SDK_INT >= 16) {
            this.e.setBackground(gradientDrawable);
        } else {
            this.e.setBackgroundDrawable(gradientDrawable);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.o.b
    /* renamed from: l */
    public void update(Boolean bool) {
        boolean z = true;
        if (this instanceof g) {
            o((bool == null || !p.g(bool)) ? false : false);
        } else if (bool != null && p.g(bool)) {
            if (!this.h) {
                o(false);
            }
            GoodsViewModel goodsViewModel = null;
            if (x.c(this.c)) {
                goodsViewModel = this.c.ac();
            }
            if (goodsViewModel != null && this.h && this.g == goodsViewModel.abovePartMaskPos && goodsViewModel.ratio > 0.0f) {
                k(true, (int) (this.i * goodsViewModel.ratio), (((int) (goodsViewModel.ratio * 255.0f)) << 24) + 16777215, 16777215);
            }
        } else {
            o(true);
            k(false, 0, 0, 0);
            w(this.f);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void m(boolean z) {
        GoodsViewModel goodsViewModel;
        ProductDetailFragment productDetailFragment = this.c;
        if (productDetailFragment != null) {
            goodsViewModel = productDetailFragment.ac();
        } else {
            goodsViewModel = null;
        }
        if (goodsViewModel != null) {
            goodsViewModel.getImageFoldObservable().c(Boolean.valueOf(z));
        }
    }

    protected boolean n() {
        GoodsViewModel goodsViewModel;
        ProductDetailFragment productDetailFragment = this.c;
        if (productDetailFragment != null) {
            goodsViewModel = productDetailFragment.ac();
        } else {
            goodsViewModel = null;
        }
        GoodsControl v = ab.v(this.d);
        if (goodsViewModel == null || v == null || !goodsViewModel.getImageFoldValue() || v.getGraphicDetailFolding() != 1) {
            return false;
        }
        return true;
    }

    public void o(boolean z) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.itemView.getLayoutParams();
        if (marginLayoutParams == null) {
            return;
        }
        if (z) {
            marginLayoutParams.height = -2;
            marginLayoutParams.width = -1;
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
        } else {
            marginLayoutParams.topMargin = ScreenUtil.dip2px(0.0f);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 4);
            marginLayoutParams.width = 0;
            marginLayoutParams.height = 0;
        }
        this.itemView.setLayoutParams(marginLayoutParams);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void onBind(com.xunmeng.pinduoduo.goods.model.m mVar, ProductDetailFragment productDetailFragment, int i) {
        if (mVar != null && productDetailFragment != null) {
            this.c = productDetailFragment;
            this.d = mVar;
            List<GoodsDecoration> s = ab.s(mVar);
            if (s != null && !s.isEmpty()) {
                int y = y(i);
                this.g = y;
                GoodsDecoration goodsDecoration = (GoodsDecoration) com.xunmeng.pinduoduo.goods.util.d.b(s, y);
                if (goodsDecoration == null) {
                    return;
                }
                this.f = goodsDecoration;
                Logger.logD("DecorationTemplateGoods", "[bind]:" + getClass().getSimpleName() + "[hashCode]:" + com.xunmeng.pinduoduo.aop_defensor.l.q(this), "0");
                GoodsViewModel ac = productDetailFragment.ac();
                boolean n = n();
                if (ac != null && n) {
                    x(ac, y, goodsDecoration);
                }
                w(goodsDecoration);
                j();
                r(goodsDecoration, (GoodsDecoration) com.xunmeng.pinduoduo.goods.util.d.b(s, y - 1));
                ay.j(this.itemView, (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(mVar).h(c.f15948a).h(d.f15949a).j(com.pushsdk.a.d));
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073BZ", "0");
        if (aa.a()) {
            return;
        }
        t(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(Integer num) {
        int i;
        if (num != null) {
            i = p.b(num);
        } else {
            i = 0;
        }
        this.f15946a = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public a(View view) {
        super(view);
        this.h = false;
        this.i = com.xunmeng.pinduoduo.goods.utils.a.ak;
        GoodsViewModel fromContext = GoodsViewModel.fromContext(view.getContext());
        if (fromContext != null) {
            this.f15946a = p.b(fromContext.getDisplayWidthData().e());
            fromContext.getDisplayWidthData().a(new com.xunmeng.pinduoduo.goods.o.b(this) { // from class: com.xunmeng.pinduoduo.goods.holder.decoration.b

                /* renamed from: a  reason: collision with root package name */
                private final a f15947a;

                @Override // com.xunmeng.pinduoduo.goods.o.b
                public void update(Object obj) {
                    this.f15947a.p((Integer) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15947a = this;
                }
            });
            fromContext.getImageFoldObservable().a(this);
        } else {
            this.f15946a = ScreenUtil.getDisplayWidth(view.getContext());
        }
        view.setOnClickListener(this);
        q(view);
        this.e = view.findViewById(R.id.pdd_res_0x7f0914ee);
        Logger.logD("DecorationTemplateGoods", "[create]:" + getClass().getSimpleName() + "[hashCode]:" + com.xunmeng.pinduoduo.aop_defensor.l.q(this), "0");
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void setItemFlex(ItemFlex itemFlex) {
        this.v = itemFlex;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView.IRecycleHolder
    public void onRecycle() {
        s();
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void onBind(com.xunmeng.pinduoduo.goods.model.m mVar, ProductDetailFragment productDetailFragment) {
        com.xunmeng.pinduoduo.goods.holder.d.b(this, mVar, productDetailFragment);
    }
}
