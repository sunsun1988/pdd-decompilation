package com.xunmeng.pinduoduo.app_default_home.dualcolumn.body;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bumptech.glide.request.target.Target;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.ImageViewBottomCover;
import com.xunmeng.android_ui.TagsViewHolder;
import com.xunmeng.android_ui.component.ShadowRoundRectLayout;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_default_home.HomeBodyViewModel;
import com.xunmeng.pinduoduo.app_default_home.entity.CouponInfo;
import com.xunmeng.pinduoduo.app_default_home.entity.HomeGoods;
import com.xunmeng.pinduoduo.app_default_home.util.o;
import com.xunmeng.pinduoduo.app_default_home.widget.CouponInfoTagView;
import com.xunmeng.pinduoduo.app_default_home.widget.DoubleRankingListEntranceView;
import com.xunmeng.pinduoduo.app_default_home.widget.RankImageBannerView;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.entity.GoodsSpecialText;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.ui.widget.RatioRoundedImageView;
import java.util.HashMap;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c extends com.xunmeng.android_ui.j implements com.xunmeng.pinduoduo.app_default_home.holder.b {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f7138a;
    private static Boolean ae;
    private int Q;
    private DoubleRankingListEntranceView R;
    private View S;
    private boolean T;
    private int U;
    private String V;
    private PDDFragment W;
    private boolean X;
    private boolean Y;
    private TagsViewHolder Z;
    private e aa;
    private FrameLayout ab;
    private ViewGroup ac;
    private int ad;
    private CouponInfoTagView af;
    private boolean ag;
    private RankImageBannerView ah;

    private void ai(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f7138a, false, 3566).f1422a) {
            return;
        }
        if (this.itemView instanceof ShadowRoundRectLayout) {
            ((ShadowRoundRectLayout) this.itemView).setShadowBlur(ScreenUtil.dip2px(3.5f));
        }
        if (this.E != null) {
            this.E.f(20, 2);
        }
        if (z) {
            if (this.C != null) {
                this.C.setTypeface(null, 1);
            }
        } else {
            o.a(this.C);
        }
        o.a(this.B);
    }

    private void aj(Goods.HdUrlInfo hdUrlInfo, boolean z) {
        float f;
        int i = 2;
        if (com.android.efix.d.c(new Object[]{hdUrlInfo, new Byte(z ? (byte) 1 : (byte) 0)}, this, f7138a, false, 3568).f1422a) {
            return;
        }
        if (z) {
            f = 1.5f;
        } else if (hdUrlInfoOk(hdUrlInfo) && hdUrlInfo != null) {
            double height = hdUrlInfo.getHeight();
            double width = hdUrlInfo.getWidth();
            Double.isNaN(height);
            Double.isNaN(width);
            f = (float) (height / width);
        } else {
            f = 1.0f;
        }
        if (f == 1.0f) {
            i = 1;
        } else if (f == 1.5f) {
            i = 3;
        }
        this.Q = i;
        if (com.xunmeng.pinduoduo.app_default_home.util.c.j()) {
            this.F.setScaleType(ImageView.ScaleType.FIT_XY);
            this.F.setBackgroundDrawable(null);
            if (this.F instanceof RatioRoundedImageView) {
                ((RatioRoundedImageView) this.F).setRatio(f);
                ((RoundedImageView) this.F).setCornerRadius(l, l, 0.0f, 0.0f);
            }
        } else if (hdUrlInfoOk(hdUrlInfo)) {
            this.F.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.F.setBackgroundColor(83886080);
            if (this.F instanceof RoundedImageView) {
                ((RoundedImageView) this.F).setCornerRadius(0.0f, 0.0f, 0.0f, 0.0f);
            }
        } else {
            this.F.setScaleType(ImageView.ScaleType.FIT_XY);
            this.F.setBackgroundDrawable(null);
            if (this.F instanceof RoundedImageView) {
                ((RoundedImageView) this.F).setCornerRadius(l, l, 0.0f, 0.0f);
            }
        }
    }

    private void ak(Map<String, String> map) {
        if (!com.android.efix.d.c(new Object[]{map}, this, f7138a, false, 20509).f1422a && a.g() && this.X) {
            String str = null;
            e eVar = this.aa;
            if (eVar != null) {
                str = eVar.g();
            } else {
                TagsViewHolder tagsViewHolder = this.Z;
                if (tagsViewHolder != null) {
                    str = tagsViewHolder.getTagTrackInfo();
                }
            }
            if (!TextUtils.isEmpty(str)) {
                l.I(map, "tag_track_info", str);
            }
        }
    }

    private void al(boolean z) {
        CouponInfoTagView couponInfoTagView;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f7138a, false, 3588).f1422a || (couponInfoTagView = this.af) == null) {
            return;
        }
        am(couponInfoTagView);
        if (z) {
            this.af.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 16));
            this.af.findViewById(R.id.pdd_res_0x7f090569).setBackgroundColor(0);
            FrameLayout frameLayout = this.ab;
            if (frameLayout != null) {
                frameLayout.addView(this.af);
            }
        } else {
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -2);
            layoutParams.bottomToBottom = R.id.pdd_res_0x7f090f7f;
            this.af.setLayoutParams(layoutParams);
            this.af.findViewById(R.id.pdd_res_0x7f090569).setBackgroundColor(-1);
            View findViewById = this.itemView.findViewById(R.id.pdd_res_0x7f090e28);
            if (findViewById instanceof ConstraintLayout) {
                ((ConstraintLayout) findViewById).addView(this.af);
            }
        }
        this.Y = z;
    }

    private static void am(View view) {
        if (!com.android.efix.d.c(new Object[]{view}, null, f7138a, true, 3589).f1422a && view != null) {
            View view2 = (View) view.getParent();
            if (view2 instanceof ViewGroup) {
                ((ViewGroup) view2).removeView(view);
            }
        }
    }

    private void an() {
        ViewStub viewStub;
        if (com.android.efix.d.c(new Object[0], this, f7138a, false, 3593).f1422a) {
            return;
        }
        if (this.ac == null && (viewStub = (ViewStub) this.itemView.findViewById(R.id.pdd_res_0x7f090f81)) != null) {
            if (a.h()) {
                viewStub.setLayoutResource(R.layout.pdd_res_0x7f0c01cb);
            }
            this.ac = (ViewGroup) viewStub.inflate();
        }
        if (this.ab == null) {
            this.ab = (FrameLayout) this.itemView.findViewById(R.id.pdd_res_0x7f090896);
        }
        if (a.h()) {
            if (this.aa == null) {
                this.aa = new e(this.ac, this.ad);
            }
        } else if (this.Z == null) {
            this.Z = new TagsViewHolder(this.ac, this.x);
        }
    }

    private void ao(boolean z) {
        float f;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f7138a, false, 3594).f1422a) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) this.itemView.findViewById(R.id.pdd_res_0x7f090f19);
        float f2 = 4.0f;
        if (viewGroup != null) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) viewGroup.getLayoutParams();
            if (z) {
                f = 4.0f;
            } else {
                f = 28.0f;
            }
            layoutParams.topMargin = ScreenUtil.dip2px(f);
        }
        View view = this.S;
        float f3 = 6.0f;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (!z) {
                f2 = 6.0f;
            }
            layoutParams2.height = ScreenUtil.dip2px(f2);
        }
        if (this.E != null) {
            ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) this.E.getLayoutParams();
            if (!z) {
                f3 = 30.0f;
            }
            layoutParams3.topMargin = ScreenUtil.dip2px(f3);
        }
    }

    private boolean ap(Goods goods) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{goods}, this, f7138a, false, 20520);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (goods.getGoodsSpecialText() == null || TextUtils.isEmpty(goods.getGoodsSpecialText().getContentText())) ? false : true;
    }

    public void J(boolean z, GoodsSpecialText goodsSpecialText) {
        boolean z2 = true;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), goodsSpecialText}, this, f7138a, false, 3577).f1422a && (this.G instanceof ImageViewBottomCover)) {
            ImageViewBottomCover imageViewBottomCover = (ImageViewBottomCover) this.G;
            if (!z && goodsSpecialText == null) {
                z2 = false;
            }
            if (z2) {
                imageViewBottomCover.setVisibility(0);
                imageViewBottomCover.a(0.0f, z, goodsSpecialText);
                return;
            }
            imageViewBottomCover.setVisibility(8);
        }
    }

    public void K() {
        if (com.android.efix.d.c(new Object[0], this, f7138a, false, 3581).f1422a) {
            return;
        }
        if (ae == null) {
            ae = Boolean.valueOf(com.xunmeng.pinduoduo.e.i.a("exp_home_sales_color_6770", false));
        }
        if (p.g(ae) && this.D != null) {
            this.D.setTextColor(-10987173);
        }
    }

    public void L(CouponInfo couponInfo, boolean z) {
        PDDFragment pDDFragment;
        if (com.android.efix.d.c(new Object[]{couponInfo, new Byte(z ? (byte) 1 : (byte) 0)}, this, f7138a, false, 3584).f1422a) {
            return;
        }
        if (couponInfo != null && com.xunmeng.pinduoduo.app_default_home.util.b.m()) {
            if (this.af == null) {
                Context context = this.itemView.getContext();
                if (com.xunmeng.pinduoduo.app_default_home.util.b.p()) {
                    pDDFragment = this.W;
                } else {
                    pDDFragment = null;
                }
                this.af = new CouponInfoTagView(context, pDDFragment);
                ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -2);
                layoutParams.bottomToBottom = R.id.pdd_res_0x7f090f7f;
                this.af.setLayoutParams(layoutParams);
                View findViewById = this.itemView.findViewById(R.id.pdd_res_0x7f090e28);
                if (findViewById instanceof ConstraintLayout) {
                    ((ConstraintLayout) findViewById).addView(this.af);
                }
            }
            if (a.g() && this.Y != z) {
                al(z);
            }
            if (a.g() && this.ac != null) {
                if (z) {
                    this.af.o(couponInfo, this.x, this.ac, this.ab, this);
                    return;
                } else {
                    this.af.o(couponInfo, this.x, null, null, null);
                    return;
                }
            }
            this.af.p(couponInfo, this.x);
            return;
        }
        CouponInfoTagView couponInfoTagView = this.af;
        if (couponInfoTagView != null) {
            couponInfoTagView.setVisibility(8);
        }
    }

    public void M(boolean z) {
        float f;
        float f2;
        float f3;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f7138a, false, 3587).f1422a && this.ag != z) {
            this.ag = z;
            ViewGroup viewGroup = (ViewGroup) this.itemView.findViewById(R.id.pdd_res_0x7f090f19);
            if (viewGroup != null) {
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) viewGroup.getLayoutParams();
                if (z) {
                    f3 = 24.0f;
                } else {
                    f3 = 28.0f;
                }
                layoutParams.topMargin = ScreenUtil.dip2px(f3);
            }
            View view = this.S;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if (z) {
                    f2 = 2.0f;
                } else {
                    f2 = 6.0f;
                }
                layoutParams2.height = ScreenUtil.dip2px(f2);
            }
            if (this.E != null) {
                ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) this.E.getLayoutParams();
                if (z) {
                    f = 26.0f;
                } else {
                    f = 30.0f;
                }
                layoutParams3.topMargin = ScreenUtil.dip2px(f);
            }
        }
    }

    public void N(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f7138a, false, 3591).f1422a) {
            return;
        }
        if (this.X != z) {
            this.X = z;
            if (z) {
                an();
                if (this.ab != null) {
                    if (this.G.getVisibility() == 0) {
                        this.ab.setVisibility(8);
                    } else {
                        this.ab.setVisibility(0);
                    }
                }
                ViewGroup viewGroup = this.ac;
                if (viewGroup != null && viewGroup.getVisibility() == 8) {
                    this.ac.setVisibility(0);
                }
            } else {
                FrameLayout frameLayout = this.ab;
                if (frameLayout != null) {
                    frameLayout.setVisibility(8);
                }
            }
            ao(z);
        }
        if (this.ab != null && a.h()) {
            this.ab.setBackgroundColor(0);
        }
    }

    public void O(HomeGoods homeGoods) {
        int i = 0;
        if (com.android.efix.d.c(new Object[]{homeGoods}, this, f7138a, false, 3597).f1422a) {
            return;
        }
        if (!ap(homeGoods)) {
            e eVar = this.aa;
            if (eVar != null) {
                eVar.f(homeGoods, true);
            } else {
                TagsViewHolder tagsViewHolder = this.Z;
                if (tagsViewHolder != null) {
                    tagsViewHolder.bindTagWithStyle(homeGoods, true);
                }
            }
            FrameLayout frameLayout = this.ab;
            if (frameLayout != null) {
                if (l.u(homeGoods.getTagList()) <= 0) {
                    i = 8;
                }
                frameLayout.setVisibility(i);
            }
        } else {
            FrameLayout frameLayout2 = this.ab;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        View findViewById = this.itemView.findViewById(R.id.pdd_res_0x7f090f7f);
        if (findViewById != null) {
            l.T(findViewById, 8);
        }
    }

    public void P(HomeGoods homeGoods, int i) {
        if (com.android.efix.d.c(new Object[]{homeGoods, new Integer(i)}, this, f7138a, false, 3602).f1422a) {
            return;
        }
        Goods.ImageBanner imageBanner = homeGoods.getImageBanner();
        if (imageBanner != null && imageBanner.getType() == 3) {
            if (this.ah == null) {
                this.ah = new RankImageBannerView(this.itemView.getContext());
                ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -2);
                layoutParams.bottomToBottom = R.id.pdd_res_0x7f090034;
                this.ah.setLayoutParams(layoutParams);
                ((ConstraintLayout) this.itemView).addView(this.ah);
            }
            this.ah.o(homeGoods, i);
            this.ah.setVisibility(0);
            return;
        }
        RankImageBannerView rankImageBannerView = this.ah;
        if (rankImageBannerView != null) {
            rankImageBannerView.setVisibility(8);
        }
    }

    public void d(HomeGoods homeGoods) {
        if (com.android.efix.d.c(new Object[]{homeGoods}, this, f7138a, false, 3548).f1422a) {
            return;
        }
        homeGoods.setCellType(2);
        if (homeGoods.hasRankingList()) {
            this.R.setVisibility(0);
            this.R.n(homeGoods, this.U);
        } else {
            this.R.setVisibility(8);
        }
        if (this.R.getVisibility() == 0) {
            l.T(this.S, 8);
        } else {
            l.T(this.S, 0);
        }
    }

    public boolean e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7138a, false, 3552);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.R.getVisibility() == 0;
    }

    public String f(String str, String str2, final HomeBodyViewModel homeBodyViewModel, final com.xunmeng.pinduoduo.app_default_home.h hVar, boolean z, Goods.HdUrlInfo hdUrlInfo, boolean z2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2, homeBodyViewModel, hVar, new Byte(z ? (byte) 1 : (byte) 0), hdUrlInfo, new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f7138a, false, 3554);
        if (c.f1422a) {
            return (String) c.b;
        }
        PLog.logD("DoubleColumnGoodsViewHolder", "bindImage() , imageUrl = " + str, "0");
        GlideUtils.Builder build = GlideUtils.with(this.F.getContext()).load(str).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).placeHolder(w).error(w).ignoreComponentPackage().build();
        aj(hdUrlInfo, z2);
        if (!homeBodyViewModel.b() && !z) {
            build = build.loadMonitorListener(new GlideUtils.b() { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.c.1
                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.b
                public void d(com.xunmeng.pinduoduo.glide.monitor.c cVar, Object obj, Object obj2, Target target, boolean z3, boolean z4) {
                    homeBodyViewModel.a(hVar, true, cVar);
                }

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.b
                public void e(com.xunmeng.pinduoduo.glide.monitor.c cVar, Exception exc, Object obj, Target target, boolean z3) {
                    homeBodyViewModel.a(hVar, false, cVar);
                }
            });
        }
        if (!TextUtils.isEmpty(str2)) {
            build = build.wmSize(400).watermark(str2);
        }
        if (!homeBodyViewModel.b()) {
            build = build.imageBusinessType("home_launch_render_goods");
        }
        return build.into(this.F);
    }

    @Override // com.xunmeng.android_ui.j, com.xunmeng.android_ui.b.e
    public Map<String, String> getGoodsViewTrackInfo() {
        RankImageBannerView rankImageBannerView;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7138a, false, 3578);
        if (c.f1422a) {
            return (Map) c.b;
        }
        Map<String, String> goodsViewTrackInfo = super.getGoodsViewTrackInfo();
        if (goodsViewTrackInfo == null) {
            goodsViewTrackInfo = new HashMap<>(1);
        }
        l.I(goodsViewTrackInfo, "pic_show_type", String.valueOf(this.Q));
        if (!TextUtils.isEmpty(this.V)) {
            l.I(goodsViewTrackInfo, "feeds_id", this.V);
        }
        ak(goodsViewTrackInfo);
        if (com.xunmeng.pinduoduo.app_default_home.util.b.q() && (rankImageBannerView = this.ah) != null && rankImageBannerView.getVisibility() == 0) {
            this.ah.p(goodsViewTrackInfo);
        }
        CouponInfoTagView couponInfoTagView = this.af;
        if (couponInfoTagView != null && couponInfoTagView.getVisibility() == 0) {
            this.af.q(goodsViewTrackInfo);
        }
        return goodsViewTrackInfo;
    }

    @Override // com.xunmeng.android_ui.j, com.xunmeng.android_ui.m.b
    public int getNearDyGroupWidth(int i) {
        if (i >= 2) {
            return s;
        }
        return com.xunmeng.pinduoduo.app_default_home.util.d.b;
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.holder.b
    public void setGrayMode(boolean z) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f7138a, false, 3574).f1422a && this.T != z) {
            this.T = z;
            com.xunmeng.pinduoduo.home.base.util.f.d(this.itemView, z);
        }
    }

    public String g(String str, String str2, final HomeBodyViewModel homeBodyViewModel, final com.xunmeng.pinduoduo.app_default_home.h hVar, boolean z, Goods.HdUrlInfo hdUrlInfo, boolean z2, long j) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2, homeBodyViewModel, hVar, new Byte(z ? (byte) 1 : (byte) 0), hdUrlInfo, new Byte(z2 ? (byte) 1 : (byte) 0), new Long(j)}, this, f7138a, false, 3559);
        if (c.f1422a) {
            return (String) c.b;
        }
        PLog.logD("DoubleColumnGoodsViewHolder", "bindImage() , imageUrl = " + str, "0");
        GlideUtils.Builder build = GlideUtils.with(this.F.getContext()).load(str).imageCDNParams((int) j, GlideUtils.ImageCDNParams.HALF_SCREEN.getWidth()).placeHolder(w).error(w).ignoreComponentPackage().build();
        aj(hdUrlInfo, z2);
        if (!homeBodyViewModel.b() && !z) {
            build = build.loadMonitorListener(new GlideUtils.b() { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.c.2
                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.b
                public void d(com.xunmeng.pinduoduo.glide.monitor.c cVar, Object obj, Object obj2, Target target, boolean z3, boolean z4) {
                    homeBodyViewModel.a(hVar, true, cVar);
                }

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.b
                public void e(com.xunmeng.pinduoduo.glide.monitor.c cVar, Exception exc, Object obj, Target target, boolean z3) {
                    homeBodyViewModel.a(hVar, false, cVar);
                }
            });
        }
        if (!TextUtils.isEmpty(str2)) {
            build = build.wmSize(400).watermark(str2);
        }
        if (!homeBodyViewModel.b()) {
            build = build.imageBusinessType("home_launch_render_goods");
        }
        return build.into(this.F);
    }

    public c(View view, int i, int i2, boolean z, PDDFragment pDDFragment) {
        super(view, i);
        this.Q = 1;
        this.X = false;
        this.Y = false;
        this.Z = null;
        this.aa = null;
        this.ab = null;
        this.ac = null;
        this.af = null;
        this.ag = false;
        this.ah = null;
        this.W = pDDFragment;
        this.ad = i2;
        this.R = (DoubleRankingListEntranceView) view.findViewById(R.id.pdd_res_0x7f09021f);
        this.S = view.findViewById(R.id.pdd_res_0x7f090366);
        ai(z);
    }

    public void b(int i) {
        this.U = i;
    }

    public void c(String str) {
        this.V = str;
    }

    @Override // com.xunmeng.android_ui.j, com.xunmeng.android_ui.m.b
    public boolean disableShowPricePrefix() {
        return true;
    }
}
