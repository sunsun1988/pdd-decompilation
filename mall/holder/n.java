package com.xunmeng.pinduoduo.mall.holder;

import android.content.Context;
import android.support.v7.widget.AppCompatTextView;
import android.support.v7.widget.RecyclerView;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;
import com.xunmeng.android_ui.DoubleColumnCommonProductViewHolder;
import com.xunmeng.android_ui.RecRatioImageView;
import com.xunmeng.android_ui.util.DoubleHolderDefaultHelper;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.entity.NearbyGroup;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.mall.combiner_order.CombinedOrderModel;
import com.xunmeng.pinduoduo.mall.entity.MallGoods;
import com.xunmeng.pinduoduo.mall.view.MallGoodFavView;
import com.xunmeng.pinduoduo.ui.widget.RatioImageView;
import com.xunmeng.pinduoduo.util.ImString;
import java.lang.ref.WeakReference;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class n extends RecyclerView.ViewHolder {
    private static final int A = ScreenUtil.dip2px(0.5f);
    private static final int B = ScreenUtil.dip2px(4.0f);
    private static final int C = ScreenUtil.dip2px(20.0f);
    private static final int D = ScreenUtil.dip2px(25.0f);
    private static final int E = (ScreenUtil.getDisplayWidth() / 2) - ScreenUtil.dip2px(14.0f);
    private String F;
    private com.xunmeng.pinduoduo.mall.entity.p G;
    private Context H;

    /* renamed from: a  reason: collision with root package name */
    public DoubleColumnCommonProductViewHolder f17740a;
    public final View b;
    public final TextView c;
    private ImageView t;
    private TextView u;
    private MallGoodFavView v;
    private LinearLayout w;
    private LinearLayout x;
    private TextView y;
    private View z;

    private static float M(String str, float f, TextView textView) {
        textView.setTextSize(1, f);
        int indexOf = str.indexOf(".");
        if (indexOf > 0) {
            textView.setTextSize(1, f - 3.0f);
            return ((int) com.xunmeng.pinduoduo.util.ak.b(textView, com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, indexOf))) + ((int) com.xunmeng.pinduoduo.util.ak.b(textView, com.xunmeng.pinduoduo.aop_defensor.i.a(str, indexOf)));
        }
        return com.xunmeng.pinduoduo.util.ak.b(textView, str);
    }

    public static boolean q(Goods goods, String str, String str2, float f, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        float f2;
        if (goods == null) {
            return true;
        }
        if (goods.getPriceType() == 2 && !TextUtils.isEmpty(goods.getPriceInfo())) {
            textView.setTextSize(1, 13.0f);
            f2 = com.xunmeng.pinduoduo.util.ak.a(textView) + ScreenUtil.dip2px(5.0f);
        } else {
            f2 = 0.0f;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = r(goods);
        }
        if (TextUtils.isEmpty(str)) {
            str = com.xunmeng.android_ui.util.d.b(goods);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView3, str2);
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, N(str, (int) 17.0f));
        textView4.setTextSize(1, 12.0f);
        textView3.setTextSize(1, 13.0f);
        textView2.setTextSize(1, 17.0f);
        float a2 = com.xunmeng.pinduoduo.util.ak.a(textView4);
        float a3 = com.xunmeng.pinduoduo.util.ak.a(textView3);
        float M = M(str, 17.0f, textView2);
        textView4.setVisibility(0);
        float f3 = M + a2;
        if (f3 + a3 + f2 > f) {
            if (f3 + 0.0f + f2 > f) {
                textView3.setEllipsize(null);
                float f4 = 17.0f;
                while (M + a2 + 0.0f + f2 > f && 17.0f - f4 < 4.0f) {
                    f4 -= 1.0f;
                    textView2.setTextSize(1, f4);
                    M = com.xunmeng.pinduoduo.util.ak.a(textView2);
                }
            }
            a3 = 0.0f;
        }
        textView3.setTextSize(1, 13.0f);
        return a3 > 0.0f;
    }

    private boolean I(Goods.HdUrlInfo hdUrlInfo) {
        if (hdUrlInfo != null && hdUrlInfo.getWidth() > 0 && hdUrlInfo.getHeight() > 0 && hdUrlInfo.getWidth() < hdUrlInfo.getHeight()) {
            return true;
        }
        return false;
    }

    private String J(String str, String str2, GlideUtils.Listener listener, BitmapTransformation bitmapTransformation) {
        return this.f17740a.bindImage(str, str2, listener, bitmapTransformation);
    }

    private void K(Goods goods, String str, String str2, float f, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        String str3;
        String str4;
        boolean z;
        float f2;
        TextView textView5;
        float f3;
        if (goods != null) {
            if (TextUtils.isEmpty(str2)) {
                str3 = r(goods);
            } else {
                str3 = str2;
            }
            if (TextUtils.isEmpty(str)) {
                str4 = com.xunmeng.android_ui.util.d.b(goods);
            } else {
                str4 = str;
            }
            textView4.setTextSize(1, 12.0f);
            textView3.setTextSize(1, 13.0f);
            textView2.setTextSize(1, 17.0f);
            textView.setTextSize(1, 13.0f);
            int i = R.string.app_base_rmb;
            float b = com.xunmeng.pinduoduo.util.ak.b(textView4, ImString.get(R.string.app_base_rmb));
            float b2 = com.xunmeng.pinduoduo.util.ak.b(textView3, str3);
            float M = M(str4, 17.0f, textView2);
            if (goods.getPriceType() == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                f2 = com.xunmeng.pinduoduo.util.ak.a(textView);
            } else {
                f2 = 0.0f;
            }
            textView4.setVisibility(0);
            TextView textView6 = null;
            float f4 = 13.0f;
            float f5 = 12.0f;
            float f6 = 13.0f;
            float f7 = 17.0f;
            while (M + b + b2 + f2 + ScreenUtil.dip2px(5.0f) > f) {
                if (textView6 == null) {
                    textView5 = new TextView(textView2.getContext());
                } else {
                    textView5 = textView6;
                }
                f5 -= 1.0f;
                textView5.setTextSize(1, f5);
                b = com.xunmeng.pinduoduo.util.ak.b(textView5, ImString.get(i));
                if (f7 > 14.0f) {
                    f7 -= 1.0f;
                }
                if (z && f4 > 10.0f) {
                    f4 -= 1.0f;
                    textView5.setTextSize(1, f4);
                    f2 = com.xunmeng.pinduoduo.util.ak.b(textView5, ImString.get(R.string.app_mall_after_coupon));
                }
                if (f6 > 10.0f) {
                    f6 -= 1.0f;
                    textView3.setEllipsize(null);
                    textView5.setTextSize(1, f6);
                    f3 = com.xunmeng.pinduoduo.util.ak.b(textView5, str3);
                } else {
                    f4 = 13.0f;
                    f5 = 12.0f;
                    f6 = -1.0f;
                    f3 = 0.0f;
                    f7 = 17.0f;
                }
                M = M(str4, f7, textView5);
                textView6 = textView5;
                b2 = f3;
                i = R.string.app_base_rmb;
            }
            textView4.setTextSize(1, f5);
            if (f6 != -1.0f) {
                textView3.setTextSize(1, f6);
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView3, str3);
                textView3.setVisibility(0);
            } else {
                textView3.setVisibility(8);
            }
            if (z) {
                textView.setTextSize(f4);
            }
            textView2.setTextSize(1, f7);
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, N(str4, (int) f7));
        }
    }

    private void L(Goods goods, String str, float f, TextView textView, TextView textView2, TextView textView3) {
        String str2;
        boolean z;
        float f2;
        float f3;
        if (goods != null) {
            if (TextUtils.isEmpty(str)) {
                str2 = com.xunmeng.android_ui.util.d.b(goods);
            } else {
                str2 = str;
            }
            textView3.setTextSize(1, 12.0f);
            textView2.setTextSize(1, 17.0f);
            textView.setTextSize(1, 13.0f);
            int i = R.string.app_base_rmb;
            float b = com.xunmeng.pinduoduo.util.ak.b(textView3, ImString.get(R.string.app_base_rmb));
            float M = M(str2, 17.0f, textView2);
            if (goods.getPriceType() == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                f2 = com.xunmeng.pinduoduo.util.ak.a(textView);
            } else {
                f2 = 0.0f;
            }
            textView3.setVisibility(0);
            TextView textView4 = null;
            float f4 = 17.0f;
            float f5 = 12.0f;
            float f6 = 13.0f;
            while (true) {
                if (M + b + f2 + ScreenUtil.dip2px(5.0f) > f) {
                    if (textView4 == null) {
                        textView4 = new TextView(textView2.getContext());
                    }
                    f3 = f5 - 1.0f;
                    textView4.setTextSize(1, f3);
                    float b2 = com.xunmeng.pinduoduo.util.ak.b(textView4, ImString.get(i));
                    if (f4 <= 11) {
                        break;
                    }
                    f4 -= 1.0f;
                    if (f6 > 7) {
                        float f7 = f6 - 1.0f;
                        textView4.setTextSize(1, f7);
                        f6 = f7;
                        f5 = f3;
                    } else {
                        f4 = 17.0f;
                        f5 = 12.0f;
                        f6 = -1.0f;
                    }
                    M = M(str2, f4, textView4);
                    b = b2;
                    i = R.string.app_base_rmb;
                } else {
                    f3 = f5;
                    break;
                }
            }
            textView3.setTextSize(1, f3);
            if (z) {
                textView.setTextSize(13.0f);
            }
            textView2.setTextSize(1, f4);
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, N(str2, (int) f4));
        }
    }

    private static SpannableString N(String str, int i) {
        SpannableString spannableString = new SpannableString(str);
        if (str.contains(".")) {
            int indexOf = str.indexOf(".");
            spannableString.setSpan(new AbsoluteSizeSpan(i, true), 0, indexOf, 33);
            spannableString.setSpan(new AbsoluteSizeSpan(i - 3, true), indexOf, com.xunmeng.pinduoduo.aop_defensor.l.m(str), 33);
        }
        return spannableString;
    }

    private long O(Goods goods) {
        CombinedOrderModel i = CombinedOrderModel.i(this.H, this.F);
        if (i == null) {
            return 0L;
        }
        return i.e.e(this.G, goods.goods_id, 0L);
    }

    private void P(MallGoods mallGoods) {
        MallGoods.d dVar = mallGoods.skuOverlayVo;
        if (dVar == null) {
            com.xunmeng.pinduoduo.mall.c.o.a(this.z, 8);
            return;
        }
        com.xunmeng.pinduoduo.mall.c.o.h(this.y, dVar.f17555a);
        List<String> list = dVar.b;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            this.w.removeAllViews();
            this.x.removeAllViews();
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
            int R = R(com.xunmeng.pinduoduo.mall.c.o.k(this.y, dVar.f17555a));
            for (int i = 0; i < u && i < R; i++) {
                String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
                if (!TextUtils.isEmpty(str)) {
                    ImageView imageView = new ImageView(this.H);
                    View view = new View(this.H);
                    view.setBackgroundColor(134217728);
                    imageView.setBackgroundResource(R.drawable.pdd_res_0x7f0702cd);
                    int i2 = A;
                    imageView.setPadding(i2, i2, i2, i2);
                    GlideUtils.with(this.H).load(str).transform(new com.xunmeng.pinduoduo.glide.d(this.H, ScreenUtil.dip2px(2.0f))).into(imageView);
                    this.w.addView(imageView);
                    this.x.addView(view);
                    Q(imageView);
                    Q(view);
                }
            }
            com.xunmeng.pinduoduo.mall.c.o.a(this.z, 0);
            return;
        }
        com.xunmeng.pinduoduo.mall.c.o.a(this.z, 8);
    }

    private int R(float f) {
        return ((int) (E - f)) / ScreenUtil.dip2px(29.0f);
    }

    public static String i(Goods goods) {
        if (goods.sales_tip == null) {
            long j = 0;
            if (goods.cnt > 0) {
                j = goods.cnt;
            } else if (goods.sales > 0) {
                j = goods.sales;
            }
            return SourceReFormat.formatGroupSales(j);
        }
        return goods.sales_tip;
    }

    public static String r(Goods goods) {
        if (goods.sales_tip == null) {
            long j = 0;
            if (goods.cnt > 0) {
                j = goods.cnt;
            } else if (goods.sales > 0) {
                j = goods.sales;
            }
            return SourceReFormat.formatGroupSales(j);
        }
        return goods.sales_tip;
    }

    public void e(Goods goods, GlideUtils.Listener listener, BitmapTransformation bitmapTransformation, boolean z, boolean z2) {
        ImageView imageView;
        String str;
        if (z) {
            ImageView imageView2 = this.t;
            if (imageView2 instanceof RecRatioImageView) {
                ((RecRatioImageView) imageView2).setRatio(1.5f);
                ((RecRatioImageView) this.t).setRecRatio(1.0f);
            } else if (imageView2 instanceof RatioImageView) {
                ((RatioImageView) imageView2).setRatio(1.5f);
            }
        } else {
            Goods.HdUrlInfo hdUrlInfo = goods.getHdUrlInfo();
            ImageView imageView3 = this.t;
            if (imageView3 instanceof RecRatioImageView) {
                ((RecRatioImageView) imageView3).setRatio(1.0f);
                if (I(hdUrlInfo)) {
                    ((View) this.t.getParent()).setBackgroundColor(-197380);
                    double width = hdUrlInfo.getWidth();
                    Double.isNaN(width);
                    double height = hdUrlInfo.getHeight();
                    Double.isNaN(height);
                    ((RecRatioImageView) this.t).setRecRatio((float) ((width * 1.0d) / height));
                } else {
                    ((View) this.t.getParent()).setBackgroundColor(0);
                    ((RecRatioImageView) this.t).setRecRatio(1.0f);
                }
            } else if (imageView3 instanceof RatioImageView) {
                ((RatioImageView) imageView3).setRatio(1.0f);
            }
        }
        this.t.setBottom((int) (imageView.getWidth() * (z ? 1.5f : 1.0f)));
        String str2 = goods.hd_thumb_url;
        String str3 = goods.hd_thumb_wm;
        if (z && !TextUtils.isEmpty(goods.long_thumb_url)) {
            str = goods.long_thumb_url;
        } else {
            if (TextUtils.isEmpty(str2)) {
                str2 = goods.thumb_url;
                str3 = goods.thumb_wm;
            }
            if (!TextUtils.isEmpty(goods.hd_url)) {
                str = goods.hd_url;
            } else {
                str = str2;
            }
        }
        goods.setDisplayedImageUrl(str);
        J(str, str3, listener, bitmapTransformation);
        if (z2 && (goods instanceof com.xunmeng.pinduoduo.mall.i.c)) {
            this.v.l((com.xunmeng.pinduoduo.mall.i.c) goods, this.G);
        }
        if (goods instanceof MallGoods) {
            P((MallGoods) goods);
        }
    }

    public void f(Goods goods) {
        this.f17740a.bindTitle(goods);
    }

    public void g(Goods goods, boolean z) {
        this.f17740a.bindTagWithStyle(goods, z);
    }

    public void h(NearbyGroup nearbyGroup) {
        this.f17740a.bindNearby(nearbyGroup);
    }

    public void k(com.xunmeng.pinduoduo.mall.i.a aVar, String str, String str2) {
        if (this.v.i != 2 && this.v.i != 3) {
            if (this.v.i == 1) {
                if (com.xunmeng.pinduoduo.mall.c.s.aU()) {
                    p(aVar, str, str2, 0.0f, DoubleHolderDefaultHelper.b - ScreenUtil.dip2px(33.0f), this.f17740a.getPriceInfoView(), this.f17740a.C, this.f17740a.D, this.f17740a.B, 17.0f, 12.0f, 13.0f);
                } else {
                    K(aVar, str, str2, DoubleHolderDefaultHelper.b - D, this.f17740a.getPriceInfoView(), this.f17740a.C, this.f17740a.D, this.f17740a.B);
                }
            }
        } else if (aVar.isFav() && this.v.i == 2) {
            L(aVar, str, DoubleHolderDefaultHelper.b - ScreenUtil.dip2px(101.0f), this.f17740a.getPriceInfoView(), this.f17740a.C, this.f17740a.B);
        } else {
            if (this.v.i == 3) {
                View findViewById = this.itemView.findViewById(R.id.pdd_res_0x7f0913ca);
                View findViewById2 = this.itemView.findViewById(R.id.pdd_res_0x7f090f19);
                if (findViewById != null && findViewById2 != null) {
                    findViewById.setPadding(findViewById.getPaddingLeft(), findViewById.getPaddingTop(), 0, 0);
                    findViewById2.setPadding(0, 0, 0, ScreenUtil.dip2px(6.0f));
                }
            }
            int dip2px = DoubleHolderDefaultHelper.b - ScreenUtil.dip2px(44.0f);
            if (this.f17740a.getPriceInfoView() != null) {
                if (!q(aVar, str, str2, dip2px, this.f17740a.getPriceInfoView(), this.f17740a.C, this.f17740a.D, this.f17740a.B)) {
                    com.xunmeng.pinduoduo.mall.c.o.a(this.f17740a.D, 8);
                } else {
                    com.xunmeng.pinduoduo.mall.c.o.a(this.f17740a.D, 0);
                }
            }
        }
    }

    public void l(Goods goods, String str, String str2) {
        this.f17740a.bindPriceAndScalesWithoutNearbyGroup(goods, str, str2);
    }

    public void m(Goods goods, String str, String str2) {
        this.f17740a.bindPriceAndScalesAndNearbyGroupPricePrefix(goods, str, str2);
    }

    public void n(Goods goods) {
        this.f17740a.bindPriceAndScalesWithoutNearbyGroup(goods);
    }

    public void o(MallGoods mallGoods) {
        this.u.setVisibility(8);
        if (!TextUtils.isEmpty(mallGoods.getPriceDiscount())) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.u, mallGoods.getPriceDiscount());
            this.u.setVisibility(0);
        }
    }

    public void s(com.xunmeng.pinduoduo.mall.i.a aVar, boolean z) {
        if (z) {
            this.v.setVisibility(0);
            long O = O(aVar);
            if (this.v.i != 2 && this.v.i != 3) {
                this.f17740a.D.setVisibility(0);
                return;
            } else if (O > 0) {
                this.f17740a.D.setVisibility(8);
                return;
            } else if (O == 0 && aVar.isFav()) {
                this.f17740a.D.setVisibility(8);
                return;
            } else {
                this.f17740a.D.setVisibility(0);
                return;
            }
        }
        this.v.setVisibility(8);
    }

    public n(View view, int i, String str, com.xunmeng.pinduoduo.mall.entity.p pVar, WeakReference<BaseFragment> weakReference) {
        super(view);
        this.H = view.getContext();
        this.f17740a = new DoubleColumnCommonProductViewHolder(view, i);
        this.t = (ImageView) view.findViewById(R.id.pdd_res_0x7f090034);
        this.u = (TextView) view.findViewById(R.id.pdd_res_0x7f091821);
        this.v = (MallGoodFavView) view.findViewById(R.id.pdd_res_0x7f091d9f);
        this.z = view.findViewById(R.id.pdd_res_0x7f091263);
        this.w = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f091557);
        this.x = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f091558);
        this.y = (TextView) view.findViewById(R.id.pdd_res_0x7f091554);
        this.b = view.findViewById(R.id.pdd_res_0x7f090f7f);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091a6f);
        this.c = textView;
        if (com.xunmeng.pinduoduo.mall.c.s.aL()) {
            com.xunmeng.pinduoduo.mall.c.p.a(textView);
            com.xunmeng.pinduoduo.mall.c.p.a((TextView) view.findViewById(R.id.pdd_res_0x7f091b03));
        }
        this.F = str;
        this.G = pVar;
        if (weakReference != null && (weakReference.get() instanceof PDDFragment)) {
            this.v.k((PDDFragment) weakReference.get(), str, "TYPE_PRODUCT_NORMAL");
        }
    }

    private void Q(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = B;
            int i = D;
            marginLayoutParams.height = i;
            marginLayoutParams.width = i;
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static n d(LayoutInflater layoutInflater, ViewGroup viewGroup, int i, String str, com.xunmeng.pinduoduo.mall.entity.p pVar, WeakReference<BaseFragment> weakReference) {
        return new n(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0319, viewGroup, false), i, str, pVar, weakReference);
    }

    public void j(Goods goods, boolean z) {
        boolean z2 = true;
        if (!com.xunmeng.pinduoduo.mall.c.s.aM()) {
            DoubleColumnCommonProductViewHolder doubleColumnCommonProductViewHolder = this.f17740a;
            if (goods.getPriceType() != 2) {
                z2 = false;
            }
            doubleColumnCommonProductViewHolder.bindPriceInfo(z2);
            return;
        }
        if (goods.getPriceType() != 2) {
            z2 = false;
        }
        AppCompatTextView priceInfoView = this.f17740a.getPriceInfoView();
        if (priceInfoView != null) {
            if (z2) {
                priceInfoView.setVisibility(0);
                String pricePrefix = goods.getPricePrefix();
                if (pricePrefix != null && !TextUtils.isEmpty(pricePrefix)) {
                    if (z && com.xunmeng.pinduoduo.aop_defensor.l.m(pricePrefix) > 2) {
                        com.xunmeng.pinduoduo.aop_defensor.l.O(priceInfoView, ImString.getString((int) R.string.android_ui_after_coupon_price_info));
                        return;
                    } else {
                        com.xunmeng.pinduoduo.aop_defensor.l.O(priceInfoView, goods.getPricePrefix());
                        return;
                    }
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(priceInfoView, ImString.getString((int) R.string.android_ui_after_coupon_price_info));
                return;
            }
            priceInfoView.setVisibility(8);
            com.xunmeng.pinduoduo.aop_defensor.l.O(priceInfoView, com.pushsdk.a.d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00b5 -> B:32:0x0095). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean p(com.xunmeng.pinduoduo.entity.Goods r15, java.lang.String r16, java.lang.String r17, float r18, float r19, android.widget.TextView r20, android.widget.TextView r21, android.widget.TextView r22, android.widget.TextView r23, float r24, float r25, float r26) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.mall.holder.n.p(com.xunmeng.pinduoduo.entity.Goods, java.lang.String, java.lang.String, float, float, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, float, float, float):boolean");
    }
}
