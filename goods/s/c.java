package com.xunmeng.pinduoduo.goods.s;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RotateDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import com.aimi.android.common.callback.ICommonCallBack;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.entity.BasePriceSection;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.entity.section.UnifyPriceResponse;
import com.xunmeng.pinduoduo.goods.model.m;
import com.xunmeng.pinduoduo.goods.util.ae;
import com.xunmeng.pinduoduo.goods.util.af;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.goods.util.n;
import com.xunmeng.pinduoduo.goods.util.q;
import com.xunmeng.pinduoduo.goods.widget.countdown.GoodsMilliCountDownSpike;
import com.xunmeng.pinduoduo.ui.widget.BorderTextView;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.ak;
import com.xunmeng.pinduoduo.util.r;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c extends com.xunmeng.pinduoduo.goods.widget.c implements View.OnClickListener {
    private TextView A;
    private TextView B;
    private Space C;
    private TextView D;
    private View E;
    private TextView F;
    private View G;
    private TextView H;
    private ImageView I;
    private View J;
    private View K;
    private View L;
    private IconSVGView M;
    private TextView N;
    private View O;
    private GoodsMilliCountDownSpike P;
    private BorderTextView Q;
    private View R;
    private UnifyPriceResponse S;
    private UnifyPriceResponse T;
    private int U;
    private GradientDrawable V;
    private String W;
    ICommonCallBack<Object> m = new ICommonCallBack(this) { // from class: com.xunmeng.pinduoduo.goods.s.d

        /* renamed from: a  reason: collision with root package name */
        private final c f16149a;

        @Override // com.aimi.android.common.callback.ICommonCallBack
        public void invoke(int i, Object obj) {
            this.f16149a.q(i, obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f16149a = this;
        }
    };
    private ImageView s;
    private View t;
    private TextView u;
    private TextView v;
    private TextView w;
    private TextView y;
    private View z;

    private static int ae(TextView textView) {
        if (textView == null || textView.getVisibility() == 8) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        return (int) ((layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin : 0) + ae.c(textView));
    }

    private static <T> T an(List<T> list, int i) {
        if (list != null && i >= 0 && i < l.u(list)) {
            return (T) l.y(list, i);
        }
        return null;
    }

    private static int aq(View view) {
        if (view == null) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
        }
        return 0;
    }

    private void X() {
        UnifyPriceResponse unifyPriceResponse = this.T;
        UnifyPriceResponse unifyPriceResponse2 = this.S;
        if (unifyPriceResponse != unifyPriceResponse2) {
            this.T = unifyPriceResponse2;
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.d).b(5406931).o().p();
        }
    }

    private void Y() {
        String str;
        if (this.S != null && this.d != null) {
            UnifyPriceResponse unifyPriceResponse = this.S;
            String color = unifyPriceResponse.getColor();
            ay.u(this.u, color, -1);
            ay.u(this.v, color, -1);
            ay.u(this.w, color, -1);
            ay.u(this.y, color, -1);
            List<BasePriceSection.AfterCouponTagRich> prefixRichList = unifyPriceResponse.getPrefixRichList();
            CollectionUtils.removeNull(prefixRichList);
            String str2 = null;
            if (!prefixRichList.isEmpty()) {
                this.u.setVisibility(0);
                this.v.setVisibility(8);
                l.O(this.u, BasePriceSection.AfterCouponTagRich.getTagContentRich(prefixRichList, 0));
            } else {
                if (!TextUtils.isEmpty(unifyPriceResponse.getPrice())) {
                    str = "¥";
                } else {
                    str = null;
                }
                this.v.setTextSize(1, 18.0f);
                this.u.setTextSize(1, 18.0f);
                ay.t(this.v, str);
                ay.t(this.u, unifyPriceResponse.getPrefix());
            }
            ay.j(this.z, unifyPriceResponse.getContentDescription());
            List<BasePriceSection.AfterCouponTagRich> priceRichList = unifyPriceResponse.getPriceRichList();
            CollectionUtils.removeNull(priceRichList);
            if (!priceRichList.isEmpty()) {
                this.w.setVisibility(0);
                l.O(this.w, BasePriceSection.AfterCouponTagRich.getTagContentRich(priceRichList, 0));
            } else {
                this.w.setTextSize(1, 30.0f);
                ay.t(this.w, unifyPriceResponse.getPrice());
            }
            ay.t(this.y, unifyPriceResponse.getSuffix());
            if (this.S.getBanner() == null) {
                ay.u(this.A, this.S.getDescColor(), -1);
                if (!this.S.getDescLabels().isEmpty()) {
                    str2 = (String) l.y(this.S.getDescLabels(), 0);
                }
                ay.t(this.A, str2);
            } else {
                com.xunmeng.pinduoduo.goods.utils.b.j(this.A, 8);
            }
            int Z = Z();
            int ac = ac();
            int aa = Z - (((aa() + ab()) + ad()) + p());
            if (aa < ac && aa > 0 && aa - ay.s(this.w) > 0) {
                if (this.w.getText() != null) {
                    TextView textView = this.w;
                    l.O(textView, textView.getText().toString());
                }
                ay.B(aa, this.w, 30, 18);
                return;
            }
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073EF", "0");
    }

    private int Z() {
        if (this.U == 0) {
            this.U = ScreenUtil.getDisplayWidth(this.d);
        }
        return this.U;
    }

    private int aa() {
        return ae(this.u);
    }

    private int ab() {
        return ay.d(this.v);
    }

    private int ac() {
        return ae(this.w);
    }

    private int ad() {
        return ay.d(this.y);
    }

    private int af() {
        TextView textView = this.A;
        if (textView != null && textView.getVisibility() != 8) {
            return ((int) ak.a(this.A)) + com.xunmeng.android_ui.a.a.o + com.xunmeng.android_ui.a.a.h;
        }
        return com.xunmeng.android_ui.a.a.i * 2;
    }

    private void ag(View view, int i) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = ScreenUtil.dip2px(i);
        view.setLayoutParams(layoutParams);
    }

    private void ah() {
        GradientDrawable gradientDrawable;
        if (this.S != null && this.d != null) {
            UnifyPriceResponse unifyPriceResponse = this.S;
            if (this.b == null) {
                return;
            }
            if (unifyPriceResponse.getIsNormal() == 0) {
                ag(this.b, 66);
                ag(this.t, 34);
                ViewGroup.LayoutParams layoutParams = this.C.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = com.xunmeng.android_ui.a.a.j;
                    this.C.setLayoutParams(layoutParams);
                }
            } else {
                ag(this.b, 68);
                ag(this.t, 39);
                ViewGroup.LayoutParams layoutParams2 = this.C.getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = com.xunmeng.android_ui.a.a.h + com.xunmeng.android_ui.a.a.b;
                    this.C.setLayoutParams(layoutParams2);
                }
            }
            if (!TextUtils.isEmpty(unifyPriceResponse.getPriceBgColor())) {
                gradientDrawable = ai(unifyPriceResponse.getPriceBgColor());
                this.s.setImageDrawable(gradientDrawable);
            } else {
                gradientDrawable = null;
            }
            String priceBgUrl = unifyPriceResponse.getPriceBgUrl();
            if (!TextUtils.isEmpty(priceBgUrl)) {
                GlideUtils.Builder diskCache = GlideUtils.with(this.d).imageCDNParams(GlideUtils.ImageCDNParams.FULL_SCREEN).load(priceBgUrl).diskCache(DiskCacheStrategy.RESULT);
                if (!TextUtils.isEmpty(unifyPriceResponse.getPriceBgColor()) && gradientDrawable != null) {
                    diskCache.placeholder(gradientDrawable);
                }
                diskCache.into(this.s);
            }
            if (TextUtils.isEmpty(unifyPriceResponse.getPriceBgColor()) && TextUtils.isEmpty(unifyPriceResponse.getPriceBgUrl())) {
                this.s.setImageDrawable(null);
                return;
            }
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073F5", "0");
    }

    private GradientDrawable ai(String str) {
        if (!TextUtils.equals(this.W, str)) {
            this.W = str;
            this.V = al(r.b(str, -1), 0);
        }
        return this.V;
    }

    private void aj() {
        boolean z;
        if (this.S != null && this.d != null) {
            if (!TextUtils.isEmpty(this.S.getLinePrice())) {
                ay.u(this.B, this.S.getDescColor(), -1);
                ay.t(this.B, this.S.getLinePrice());
                this.B.getPaint().setFlags(17);
                this.D.setVisibility(8);
            } else {
                ArrayList descLabels = this.S.getDescLabels();
                if (this.S.getIsNormal() == 1) {
                    descLabels = Collections.emptyList();
                }
                int b = r.b(ay.v(this.S.getDescColor()), -1);
                int b2 = r.b(ay.v(this.S.getLineColor()), -1);
                UnifyPriceResponse.PriceTag priceTag = this.S.getPriceTag();
                if (priceTag != null && !TextUtils.isEmpty(priceTag.getTxt())) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    X();
                    if (!TextUtils.isEmpty(priceTag.getClickUrl())) {
                        l.T(this.z, 0);
                        this.z.setOnClickListener(this);
                    } else {
                        l.T(this.z, 8);
                    }
                    ArrayList arrayList = new ArrayList(descLabels);
                    l.C(arrayList, 0, priceTag.getTxt());
                    descLabels = arrayList;
                }
                am(this.H, this.G, (String) an(descLabels, 2), am(this.F, this.E, (String) an(descLabels, 1), am(this.D, null, (String) an(descLabels, 0), ((ScreenUtil.getDisplayWidth(this.d) - ap()) - ao()) - ScreenUtil.dip2px(8.0f), b, b2), b, b2), b, b2);
            }
            if (this.D.getVisibility() == 8) {
                this.F.setVisibility(8);
                l.T(this.E, 8);
                this.H.setVisibility(8);
                l.T(this.G, 8);
                return;
            }
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073Fc", "0");
    }

    private void ak() {
        String str;
        int i;
        String str2;
        ColorStateList b;
        int i2;
        int dip2px;
        int i3;
        if (this.S != null && this.d != null) {
            UnifyPriceResponse.Banner banner = this.S.getBanner();
            if (banner == null) {
                l.U(this.I, 8);
                l.T(this.J, 8);
                l.T(this.K, 8);
                this.M.setVisibility(8);
                this.N.setVisibility(8);
                this.P.setVisibility(8);
                this.Q.setVisibility(8);
                return;
            }
            String v = ay.v(banner.getColor());
            if (!TextUtils.isEmpty(banner.getClickColor())) {
                str = ay.v(banner.getClickColor());
            } else {
                str = v;
            }
            int b2 = r.b(v, -1);
            int b3 = r.b(str, -1);
            if (TextUtils.isEmpty(banner.getAlertUrl())) {
                str2 = v;
                i = b2;
            } else {
                i = b3;
                str2 = str;
            }
            String str3 = null;
            try {
                String icon = banner.getIcon();
                if (!TextUtils.isEmpty(icon)) {
                    str3 = Integer.toHexString(Integer.parseInt(icon));
                }
            } catch (Exception e) {
                com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.OlderPriceInfoSection#processBannerUi", e);
            }
            if (!TextUtils.isEmpty(str3)) {
                this.M.setVisibility(0);
                this.M.setTextAndColor(str3, v, str2);
            } else {
                this.M.setVisibility(8);
            }
            if (!TextUtils.isEmpty(banner.getAlertUrl())) {
                b = com.xunmeng.pinduoduo.goods.util.e.a(b2, i);
            } else {
                b = com.xunmeng.pinduoduo.goods.util.e.b(b2);
            }
            if (!TextUtils.isEmpty(banner.getTitle())) {
                this.N.setVisibility(0);
                this.N.setTextColor(b);
                l.O(this.N, banner.getTitle());
            } else {
                this.N.setVisibility(8);
            }
            if (banner.getTimeTopMargin() > 0) {
                i2 = ScreenUtil.dip2px(banner.getTimeTopMargin());
            } else {
                i2 = com.xunmeng.android_ui.a.a.x + com.xunmeng.android_ui.a.a.f;
            }
            ay.r(this.P, i2);
            ay.r(this.Q, i2);
            int b4 = r.b(ay.v(banner.getTimeColor()), -1);
            int b5 = r.b(ay.v(banner.getTimeBgColor()), -1);
            this.Q.setTextSize(1, 13.0f);
            if (!TextUtils.isEmpty(banner.getTimeDesc())) {
                l.T(this.O, 0);
                this.P.setVisibility(8);
                this.Q.setVisibility(0);
                this.Q.setText(banner.getTimeDesc());
                this.Q.setTextColor(b4);
                this.Q.setTextSize(1, 16.0f);
                this.Q.setBackgroundColor(b5);
                dip2px = ScreenUtil.dip2px(9.0f);
                i3 = ScreenUtil.dip2px(13.5f);
            } else if (banner.getEndTime() > 0) {
                dip2px = ScreenUtil.dip2px(9.0f);
                int dip2px2 = ScreenUtil.dip2px(13.5f);
                l.T(this.O, 0);
                this.P.setVisibility(0);
                this.Q.setVisibility(8);
                this.P.setPreDotTextColor(b4);
                this.P.e(b4, al(b5, com.xunmeng.android_ui.a.a.d));
                if (com.xunmeng.pinduoduo.goods.util.j.aZ()) {
                    this.P.d(banner.getEndTime() * 1000, true, false, false);
                    this.P.setReachEndCallBack(this.m);
                } else {
                    this.P.d(banner.getEndTime() * 1000, true, false, true);
                }
                i3 = dip2px2;
            } else if (banner.getEndDate() > 0) {
                dip2px = ScreenUtil.dip2px(9.0f);
                int dip2px3 = ScreenUtil.dip2px(13.5f);
                l.T(this.O, 0);
                long endDate = banner.getEndDate() * 1000;
                long c = p.c(TimeStamp.getRealLocalTime());
                if (endDate - c > 86400000) {
                    this.P.setVisibility(8);
                    this.Q.setVisibility(0);
                    this.Q.setText(af.b(endDate, c));
                    this.Q.setTextColor(b4);
                    this.Q.setTextSize(1, 16.0f);
                    this.Q.setBackgroundColor(16777215);
                } else {
                    this.P.setVisibility(0);
                    this.Q.setVisibility(8);
                    this.P.setPreDotTextColor(b4);
                    this.P.e(b4, al(b5, com.xunmeng.android_ui.a.a.d));
                    if (com.xunmeng.pinduoduo.goods.util.j.aZ()) {
                        this.P.d(endDate, true, false, false);
                        this.P.setReachEndCallBack(this.m);
                    } else {
                        this.P.d(endDate, true, false, true);
                    }
                }
                i3 = dip2px3;
            } else if (!TextUtils.isEmpty(banner.getDesc())) {
                int dip2px4 = ScreenUtil.dip2px(11.0f);
                int dip2px5 = ScreenUtil.dip2px(13.0f);
                l.T(this.O, 0);
                this.P.setVisibility(8);
                this.Q.setVisibility(0);
                this.Q.setTextColor(b);
                this.Q.setText(banner.getDesc());
                this.Q.setTextSize(1, 16.0f);
                this.Q.setBackgroundColor(16777215);
                dip2px = dip2px4;
                i3 = dip2px5;
            } else {
                dip2px = ScreenUtil.dip2px(11.0f);
                int dip2px6 = ScreenUtil.dip2px(11.0f);
                l.T(this.O, 8);
                this.P.setVisibility(8);
                this.Q.setVisibility(8);
                i3 = dip2px6;
            }
            ViewGroup.LayoutParams layoutParams = this.R.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = dip2px;
                marginLayoutParams.bottomMargin = i3;
            }
            this.R.setLayoutParams(layoutParams);
            if (TextUtils.isEmpty(banner.getBgColor())) {
                l.T(this.J, 4);
                l.T(this.K, 4);
            } else {
                l.T(this.J, 0);
                l.T(this.K, 0);
                int b6 = r.b(ay.v(banner.getBgColor()), -1);
                this.K.setBackgroundColor(b6);
                ((GradientDrawable) ((RotateDrawable) ((LayerDrawable) this.J.getBackground()).getDrawable(0)).getDrawable()).setColor(b6);
            }
            String bgUrl = banner.getBgUrl();
            if (TextUtils.isEmpty(bgUrl)) {
                l.U(this.I, 4);
            } else {
                l.U(this.I, 0);
                GlideUtils.with(this.I.getContext()).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).load(bgUrl).diskCache(DiskCacheStrategy.RESULT).into(this.I);
            }
            ay.j(this.L, banner.getContentDescription());
            if (TextUtils.isEmpty(banner.getAlertUrl())) {
                return;
            }
            this.L.setOnClickListener(this);
            this.L.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.goods.s.e

                /* renamed from: a  reason: collision with root package name */
                private final c f16150a;

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    return this.f16150a.r(view, motionEvent);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16150a = this;
                }
            });
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073EF", "0");
    }

    private static GradientDrawable al(int i, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(i2);
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }

    private int am(TextView textView, View view, String str, int i, int i2, int i3) {
        if (textView == null) {
            return i;
        }
        int aq = (int) (aq(textView) + ak.b(textView, str) + aq(view));
        if (!TextUtils.isEmpty(str) && i > aq) {
            textView.setVisibility(0);
            if (view != null) {
                l.T(view, 0);
                view.setBackgroundColor(i3);
            }
            l.O(textView, str);
            textView.setTextColor(i2);
            return i - aq;
        }
        textView.setVisibility(8);
        if (view != null) {
            l.T(view, 8);
            return i;
        }
        return i;
    }

    private int ao() {
        return com.xunmeng.android_ui.a.a.i * 2;
    }

    private int ap() {
        return ScreenUtil.dip2px(96.0f);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073FE", "0");
        if (aa.a()) {
            return;
        }
        if (view == this.L) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073FF", "0");
            UnifyPriceResponse unifyPriceResponse = this.S;
            if (unifyPriceResponse == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073FG", "0");
                com.xunmeng.pinduoduo.goods.m.a.c.b(view.getContext(), 50000, "GoodsDetail.OlderPriceInfoSection#click", "mBannerClickAreaView, mUnifyPriceResponse is null");
                return;
            }
            UnifyPriceResponse.Banner banner = unifyPriceResponse.getBanner();
            if (banner != null && !TextUtils.isEmpty(banner.getAlertUrl())) {
                Logger.logI("GoodsDetail.OlderPriceInfoSection", "click, mBannerClickAreaView, banner.getAlertUrl() = " + banner.getAlertUrl(), "0");
                q.n(null, banner.getAlertUrl(), null, n.c(this.d), null, false);
                com.xunmeng.pinduoduo.goods.utils.track.b.b(this.d).b(3451881).n().p();
                return;
            }
            Logger.logE("GoodsDetail.OlderPriceInfoSection", "click, banner is null or banner.getAlertUrl() is null, banner = " + banner, "0");
            Context context = view.getContext();
            com.xunmeng.pinduoduo.goods.m.a.c.b(context, 50000, "GoodsDetail.OlderPriceInfoSection#click", "banner is null or banner.getAlertUrl() is null, banner = " + banner);
        } else if (view == this.z) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073FF", "0");
            UnifyPriceResponse unifyPriceResponse2 = this.S;
            if (unifyPriceResponse2 == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073G5", "0");
                com.xunmeng.pinduoduo.goods.m.a.c.b(view.getContext(), 50000, "GoodsDetail.OlderPriceInfoSection#click", "mPriceTagClickView mUnifyPriceResponse is null");
                return;
            }
            UnifyPriceResponse.PriceTag priceTag = unifyPriceResponse2.getPriceTag();
            if (priceTag != null && !TextUtils.isEmpty(priceTag.getClickUrl())) {
                Logger.logI("GoodsDetail.OlderPriceInfoSection", "click, mBannerClickAreaView, priceTag.getClickUrl() = " + priceTag.getClickUrl(), "0");
                q.n(null, priceTag.getClickUrl(), null, n.c(this.d), null, false);
                com.xunmeng.pinduoduo.goods.utils.track.b.b(this.d).b(5406931).n().p();
                return;
            }
            Logger.logE("GoodsDetail.OlderPriceInfoSection", "click, priceTag = " + priceTag, "0");
            Context context2 = view.getContext();
            com.xunmeng.pinduoduo.goods.m.a.c.b(context2, 50000, "GoodsDetail.OlderPriceInfoSection#click", "priceTag = " + priceTag);
        } else {
            Logger.logE("GoodsDetail.OlderPriceInfoSection", "click, v = " + view, "0");
            Context context3 = view.getContext();
            com.xunmeng.pinduoduo.goods.m.a.c.b(context3, 50000, "GoodsDetail.OlderPriceInfoSection#click", "v = " + view);
        }
    }

    public int p() {
        UnifyPriceResponse unifyPriceResponse = this.S;
        if (unifyPriceResponse == null) {
            return 0;
        }
        if (unifyPriceResponse.getBanner() != null) {
            return ap() + com.xunmeng.android_ui.a.a.b;
        }
        return af();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(int i, Object obj) {
        if (i == 0) {
            l.T(this.O, 8);
            this.P.setVisibility(8);
            ViewGroup.LayoutParams layoutParams = this.R.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = 0;
                marginLayoutParams.bottomMargin = 0;
            }
            this.R.setLayoutParams(layoutParams);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    public void k(View view) {
        this.s = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b6b);
        this.t = view.findViewById(R.id.pdd_res_0x7f0904ad);
        this.u = (TextView) view.findViewById(R.id.pdd_res_0x7f091a00);
        this.v = (TextView) view.findViewById(R.id.pdd_res_0x7f091a01);
        this.w = (TextView) view.findViewById(R.id.pdd_res_0x7f0919ff);
        this.y = (TextView) view.findViewById(R.id.pdd_res_0x7f091a02);
        this.z = view.findViewById(R.id.pdd_res_0x7f091d17);
        this.A = (TextView) view.findViewById(R.id.pdd_res_0x7f091a03);
        this.B = (TextView) view.findViewById(R.id.pdd_res_0x7f0919f7);
        this.C = (Space) view.findViewById(R.id.pdd_res_0x7f0914a1);
        this.D = (TextView) view.findViewById(R.id.pdd_res_0x7f0919f8);
        this.E = view.findViewById(R.id.pdd_res_0x7f091d14);
        this.F = (TextView) view.findViewById(R.id.pdd_res_0x7f0919f9);
        this.G = view.findViewById(R.id.pdd_res_0x7f091d15);
        this.H = (TextView) view.findViewById(R.id.pdd_res_0x7f0919fa);
        this.I = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b6a);
        this.J = view.findViewById(R.id.pdd_res_0x7f091d16);
        this.K = view.findViewById(R.id.pdd_res_0x7f091d13);
        this.L = view.findViewById(R.id.pdd_res_0x7f091d12);
        this.M = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f09096e);
        this.N = (TextView) view.findViewById(R.id.pdd_res_0x7f0919f6);
        this.O = view.findViewById(R.id.pdd_res_0x7f09149f);
        this.P = (GoodsMilliCountDownSpike) view.findViewById(R.id.pdd_res_0x7f0919f4);
        this.Q = (BorderTextView) view.findViewById(R.id.pdd_res_0x7f0919f5);
        this.R = view.findViewById(R.id.pdd_res_0x7f09149e);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: o */
    public void l(m mVar) {
        UnifyPriceResponse b = com.xunmeng.pinduoduo.goods.model.n.b(mVar);
        if (b == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073EA", "0");
            return;
        }
        this.S = b;
        ah();
        Y();
        aj();
        ak();
        ay.j(this.b, b.getContentDescription());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000b, code lost:
        if (r4 != 3) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ boolean r(android.view.View r3, android.view.MotionEvent r4) {
        /*
            r2 = this;
            int r4 = r4.getAction()
            r0 = 0
            r1 = 1
            if (r4 == 0) goto L21
            if (r4 == r1) goto Le
            r3 = 3
            if (r4 == r3) goto L11
            goto L30
        Le:
            r3.performClick()
        L11:
            android.widget.TextView r3 = r2.N
            r3.setPressed(r0)
            com.xunmeng.pinduoduo.widget.IconSVGView r3 = r2.M
            r3.setPressed(r0)
            com.xunmeng.pinduoduo.ui.widget.BorderTextView r3 = r2.Q
            r3.setPressed(r0)
            goto L30
        L21:
            android.widget.TextView r3 = r2.N
            r3.setPressed(r1)
            com.xunmeng.pinduoduo.widget.IconSVGView r3 = r2.M
            r3.setPressed(r1)
            com.xunmeng.pinduoduo.ui.widget.BorderTextView r3 = r2.Q
            r3.setPressed(r1)
        L30:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.goods.s.c.r(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: n */
    public m j(m mVar, GoodsDynamicSection goodsDynamicSection) {
        return mVar;
    }
}
