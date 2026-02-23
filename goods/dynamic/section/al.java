package com.xunmeng.pinduoduo.goods.dynamic.section;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.constraint.ConstraintLayout;
import android.support.v7.widget.RecyclerView;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.target.EmptyTarget;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.WineDescSection;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ItemFlex;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class al extends RecyclerView.ViewHolder implements View.OnClickListener, com.xunmeng.pinduoduo.goods.holder.c {
    private String A;
    private View B;
    private View C;
    private View D;
    private View E;
    private WineDescSection F;
    private float G;

    /* renamed from: a  reason: collision with root package name */
    public TextView f15739a;
    public TextView b;
    public int c;
    public int d;
    private final LayoutInflater i;
    private LinearLayout j;
    private LinearLayout k;
    private LinearLayout l;
    private View m;
    private TextView n;
    private TextView o;
    private RoundedImageView p;
    private RoundedImageView q;
    private RoundedImageView r;
    private RoundedImageView s;
    private RoundedImageView t;
    private int u;
    private int v;
    private int w;
    private int x;
    private int y;
    private int z;

    public static boolean g(com.xunmeng.pinduoduo.goods.model.m mVar) {
        WineDescSection t;
        return (mVar == null || (t = com.xunmeng.pinduoduo.goods.util.ab.t(mVar)) == null || t.getBrandDesc() == null) ? false : true;
    }

    public void f(TextView textView, TextView textView2, int i, String str, boolean z) {
        textView.setVisibility(0);
        this.A = com.pushsdk.a.d;
        int i2 = 0;
        while (i2 < com.xunmeng.pinduoduo.aop_defensor.l.m(str)) {
            int i3 = i2 + 1;
            if (com.xunmeng.pinduoduo.util.ak.b(textView, com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, i3)) >= i) {
                break;
            }
            i2 = i3;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, i2));
        if (i2 == com.xunmeng.pinduoduo.aop_defensor.l.m(str)) {
            textView2.setVisibility(8);
            return;
        }
        this.A = com.xunmeng.pinduoduo.aop_defensor.i.a(str, i2);
        textView2.setVisibility(0);
        if (z) {
            textView2.setSingleLine(false);
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, this.A);
            return;
        }
        textView2.setSingleLine(true);
        textView2.setVisibility(0);
        if (com.xunmeng.pinduoduo.util.ak.b(textView2, this.A) <= this.d) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, this.A);
            return;
        }
        String str2 = ImString.get(R.string.goods_detail_wine_fold);
        String str3 = com.pushsdk.a.d;
        int i4 = 0;
        while (i4 < com.xunmeng.pinduoduo.aop_defensor.l.m(this.A)) {
            int i5 = i4 + 1;
            str3 = com.xunmeng.pinduoduo.aop_defensor.i.b(this.A, 0, i5);
            if (com.xunmeng.pinduoduo.util.ak.b(textView2, str3 + str2) >= this.d) {
                break;
            }
            i4 = i5;
        }
        if (i4 == com.xunmeng.pinduoduo.aop_defensor.l.m(this.A)) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, str3);
            return;
        }
        String b = com.xunmeng.pinduoduo.aop_defensor.i.b(this.A, 0, i4);
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, b + str2);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Bm\u0005\u0007%s", "0", this.A);
    }

    private void H(List<WineDescSection.AddDesc> list, String str) {
        View inflate;
        if (list != null && !list.isEmpty()) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.B, 0);
            this.s.setVisibility(0);
            this.l.setVisibility(0);
            int childCount = this.l.getChildCount();
            int i = 0;
            while (i < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                if (i < childCount) {
                    inflate = this.l.getChildAt(i);
                } else {
                    inflate = this.i.inflate(R.layout.pdd_res_0x7f0c079e, (ViewGroup) this.l, false);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    if (i != 0) {
                        layoutParams.topMargin = this.v;
                    } else {
                        layoutParams.topMargin = 0;
                    }
                    this.l.addView(inflate, layoutParams);
                }
                TextView textView = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091811);
                TextView textView2 = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091818);
                WineDescSection.AddDesc addDesc = (WineDescSection.AddDesc) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
                if (addDesc != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(inflate, 0);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView, addDesc.getKey());
                    textView.setBackgroundColor(com.xunmeng.pinduoduo.util.r.b(addDesc.getBackgroundColor(), 703774009));
                    textView.setTextColor(com.xunmeng.pinduoduo.util.r.b(addDesc.getFontColor(), 703774009));
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, addDesc.getValue());
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(inflate, 8);
                }
                i++;
            }
            while (i < this.l.getChildCount()) {
                this.l.removeViewAt(i);
                i++;
            }
            GlideUtils.with(this.itemView.getContext()).load(str).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).override(this.d, this.w).centerCrop().into(this.s);
            return;
        }
        this.s.setVisibility(8);
        this.l.setVisibility(8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.B, 8);
    }

    private void I(List<WineDescSection.PropDesc> list, String str) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) >= 3) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.D, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.E, 0);
            this.q.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.C, 0);
            this.j.setVisibility(0);
            J(this.j, 0, list);
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) < 6) {
                if (this.D.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
                    ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.D.getLayoutParams();
                    layoutParams.bottomToBottom = R.id.pdd_res_0x7f090fbc;
                    layoutParams.height = this.y;
                }
                this.k.setVisibility(8);
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.m, 8);
            } else {
                if (this.D.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
                    ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.D.getLayoutParams();
                    layoutParams2.bottomToBottom = R.id.pdd_res_0x7f090fbd;
                    layoutParams2.height = this.z;
                }
                this.k.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.m, 0);
                J(this.k, 3, list);
            }
            GlideUtils.with(this.itemView.getContext()).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).load(str).override(this.d, this.w).centerCrop().into(this.q);
            return;
        }
        this.q.setVisibility(8);
        this.j.setVisibility(8);
        this.k.setVisibility(8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.m, 8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.C, 8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.D, 8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.E, 8);
    }

    private void J(LinearLayout linearLayout, int i, List<WineDescSection.PropDesc> list) {
        int i2 = this.d / 3;
        for (int i3 = 0; i3 <= 2; i3++) {
            View childAt = linearLayout.getChildAt(i3);
            if (childAt == null) {
                childAt = this.i.inflate(R.layout.pdd_res_0x7f0c079f, (ViewGroup) linearLayout, false);
                linearLayout.addView(childAt, i3, new ViewGroup.LayoutParams(i2, this.u));
            }
            TextView textView = (TextView) childAt.findViewById(R.id.pdd_res_0x7f091c4e);
            TextView textView2 = (TextView) childAt.findViewById(R.id.pdd_res_0x7f091929);
            WineDescSection.PropDesc propDesc = (WineDescSection.PropDesc) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i3 + i);
            if (propDesc != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, propDesc.getValue());
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, propDesc.getKey());
            } else {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073Bk", "0");
            }
        }
    }

    private void K(final String str, WineDescSection.Icon icon, Context context, final boolean z) {
        final int dip2px;
        final int dip2px2;
        String url;
        this.f15739a.setVisibility(8);
        this.b.setVisibility(8);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (icon == null) {
            dip2px = 0;
        } else {
            dip2px = ScreenUtil.dip2px(icon.getWidth());
        }
        if (icon == null) {
            dip2px2 = 0;
        } else {
            dip2px2 = ScreenUtil.dip2px(icon.getHeight());
        }
        f(this.f15739a, this.b, (this.d - dip2px) - this.c, str, z);
        SpannableString spannableString = new SpannableString(" " + ((Object) this.f15739a.getText()));
        spannableString.setSpan(new com.xunmeng.pinduoduo.widget.o(dip2px), 0, 1, 33);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.f15739a, spannableString);
        if (icon == null) {
            url = com.pushsdk.a.d;
        } else {
            url = icon.getUrl();
        }
        String str2 = url;
        if (dip2px > 0 && dip2px2 > 0 && !TextUtils.isEmpty(str2)) {
            GlideUtils.with(context).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).override(dip2px, dip2px2).load(str2).into(new EmptyTarget<Drawable>(dip2px, dip2px2, str2) { // from class: com.xunmeng.pinduoduo.goods.dynamic.section.al.1
                @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget
                /* renamed from: f */
                public void onResourceReady(Drawable drawable) {
                    if (!com.xunmeng.pinduoduo.util.x.a(al.this.f15739a.getContext())) {
                        return;
                    }
                    drawable.setBounds(0, 0, dip2px, dip2px2);
                    ImageSpan imageSpan = new ImageSpan(drawable);
                    al alVar = al.this;
                    alVar.f(alVar.f15739a, al.this.b, (al.this.d - dip2px) - al.this.c, str, z);
                    SpannableString spannableString2 = new SpannableString("  " + ((Object) al.this.f15739a.getText()));
                    spannableString2.setSpan(imageSpan, 0, 1, 33);
                    spannableString2.setSpan(new com.xunmeng.pinduoduo.widget.o(al.this.c), 1, 2, 33);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(al.this.f15739a, spannableString2);
                }
            });
        }
        this.f15739a.setOnClickListener(this);
        this.b.setOnClickListener(this);
    }

    private al(View view, LayoutInflater layoutInflater) {
        super(view);
        this.c = ScreenUtil.dip2px(5.0f);
        this.u = ScreenUtil.dip2px(65.0f);
        this.v = ScreenUtil.dip2px(4.0f);
        this.w = ScreenUtil.dip2px(29.0f);
        this.x = ScreenUtil.dip2px(200.0f);
        this.y = ScreenUtil.dip2px(50.0f);
        this.z = ScreenUtil.dip2px(100.0f);
        this.G = 2.2f;
        this.r = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f0909ee);
        this.p = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090b1f);
        this.o = (TextView) view.findViewById(R.id.pdd_res_0x7f091c73);
        this.n = (TextView) view.findViewById(R.id.pdd_res_0x7f091c74);
        this.f15739a = (TextView) view.findViewById(R.id.pdd_res_0x7f091c71);
        this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f091c72);
        this.q = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f091e31);
        this.m = view.findViewById(R.id.pdd_res_0x7f0905ce);
        this.j = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090fbc);
        this.k = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090fbd);
        this.s = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f091dd7);
        this.l = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090fbb);
        this.B = view.findViewById(R.id.pdd_res_0x7f091dd6);
        this.C = view.findViewById(R.id.pdd_res_0x7f091e30);
        this.D = view.findViewById(R.id.pdd_res_0x7f0905de);
        this.E = view.findViewById(R.id.pdd_res_0x7f0905df);
        this.t = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f0909ef);
        this.d = ScreenUtil.getDisplayWidth(view.getContext()) - ScreenUtil.dip2px(48.0f);
        if (this.D.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
            ((ConstraintLayout.LayoutParams) this.D.getLayoutParams()).leftMargin = this.d / 3;
        }
        if (this.E.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
            ((ConstraintLayout.LayoutParams) this.E.getLayoutParams()).leftMargin = (this.d / 3) * 2;
        }
        this.r.getLayoutParams().height = (int) (this.d / this.G);
        this.i = layoutInflater;
    }

    public static RecyclerView.ViewHolder e(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new al(layoutInflater.inflate(R.layout.pdd_res_0x7f0c079d, viewGroup, false), layoutInflater);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void onBind(final com.xunmeng.pinduoduo.goods.model.m mVar, ProductDetailFragment productDetailFragment) {
        WineDescSection wineDescSection = (WineDescSection) com.xunmeng.pinduoduo.arch.foundation.b.f.c(mVar).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(mVar) { // from class: com.xunmeng.pinduoduo.goods.dynamic.section.am

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.goods.model.m f15741a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                WineDescSection t;
                com.xunmeng.pinduoduo.goods.model.m mVar2 = (com.xunmeng.pinduoduo.goods.model.m) obj;
                t = com.xunmeng.pinduoduo.goods.util.ab.t(this.f15741a);
                return t;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15741a = mVar;
            }
        }).j(null);
        this.F = wineDescSection;
        if (wineDescSection == null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
            return;
        }
        WineDescSection.BrandDesc brandDesc = wineDescSection.getBrandDesc();
        if (brandDesc == null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
            return;
        }
        String pic = brandDesc.getPic();
        GlideUtils.Builder imageCDNParams = GlideUtils.with(this.itemView.getContext()).imageCDNParams(GlideUtils.ImageCDNParams.FULL_SCREEN);
        int i = this.d;
        GlideUtils.Builder override = imageCDNParams.override(i, (int) (i / this.G));
        boolean isEmpty = TextUtils.isEmpty(pic);
        String str = com.pushsdk.a.d;
        if (isEmpty) {
            pic = com.pushsdk.a.d;
        }
        override.load(pic).into(this.r);
        String bottomPic = brandDesc.getBottomPic();
        GlideUtils.Builder imageCDNParams2 = GlideUtils.with(this.itemView.getContext()).imageCDNParams(GlideUtils.ImageCDNParams.FULL_SCREEN);
        if (TextUtils.isEmpty(bottomPic)) {
            bottomPic = com.pushsdk.a.d;
        }
        imageCDNParams2.load(bottomPic).into(this.t);
        String icon = brandDesc.getIcon();
        GlideUtils.Builder centerCrop = GlideUtils.with(this.itemView.getContext()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).centerCrop();
        if (!TextUtils.isEmpty(icon)) {
            str = icon;
        }
        centerCrop.load(str).into(this.p);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.o, brandDesc.getName());
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.n, brandDesc.getSetupDate());
        K(brandDesc.getIntro(), brandDesc.getIconEntity(), this.itemView.getContext(), wineDescSection.isFold());
        I(wineDescSection.getPropDesc(), brandDesc.getPropPic());
        H(wineDescSection.getAddDesc(), brandDesc.getAddPic());
        ay.j(this.itemView, wineDescSection.getContentDescription());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        if (this.F == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073BO", "0");
            com.xunmeng.pinduoduo.goods.m.a.c.b(view.getContext(), 50000, "GoodsDetail.ProductDetailWineHolder#click", "wineDescSection is null");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073BR", "0");
        com.xunmeng.pinduoduo.goods.utils.track.b.b(this.itemView.getContext()).b(3885934).n().p();
        if (!TextUtils.isEmpty(this.A) && !this.F.isFold()) {
            this.F.setFold(true);
            this.b.setSingleLine(false);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, this.A);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void setItemFlex(ItemFlex itemFlex) {
        com.xunmeng.pinduoduo.goods.holder.d.c(this, itemFlex);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void onBind(com.xunmeng.pinduoduo.goods.model.m mVar, ProductDetailFragment productDetailFragment, int i) {
        com.xunmeng.pinduoduo.goods.holder.d.a(this, mVar, productDetailFragment, i);
    }
}
