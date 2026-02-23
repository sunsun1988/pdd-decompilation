package com.xunmeng.pinduoduo.goods.s;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.support.constraint.ConstraintLayout;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.aimi.android.common.callback.ICommonCallBack;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleConstraintLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleImageView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.entity.section.UnifyPriceResponse;
import com.xunmeng.pinduoduo.goods.j.a.y;
import com.xunmeng.pinduoduo.goods.model.m;
import com.xunmeng.pinduoduo.goods.s.f;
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
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h extends com.xunmeng.pinduoduo.goods.widget.c implements View.OnClickListener, f.a {
    public static com.android.efix.a m;
    private TextView A;
    private View B;
    private TextView C;
    private View D;
    private TextView E;
    private BorderTextView F;
    private FlexibleImageView G;
    private View H;
    private FlexibleView I;
    private View J;
    private IconSVGView K;
    private TextView L;
    private View M;
    private ConstraintLayout N;
    private GoodsMilliCountDownSpike O;
    private BorderTextView P;
    private FrameLayout Q;
    private FrameLayout R;
    private View S;
    private UnifyPriceResponse T;
    private f U;
    private GradientDrawable V;
    private String W;
    int n = com.xunmeng.pinduoduo.goods.utils.a.j;
    int o = com.xunmeng.pinduoduo.goods.utils.a.i;
    int p = (com.xunmeng.pinduoduo.goods.utils.a.j * 2) + ScreenUtil.dip2px(0.5f);
    int q = (com.xunmeng.pinduoduo.goods.utils.a.i * 2) + ScreenUtil.dip2px(0.5f);
    public int r = ScreenUtil.dip2px(91.0f);
    ICommonCallBack<Object> s = new ICommonCallBack(this) { // from class: com.xunmeng.pinduoduo.goods.s.i

        /* renamed from: a  reason: collision with root package name */
        private final h f16153a;

        @Override // com.aimi.android.common.callback.ICommonCallBack
        public void invoke(int i, Object obj) {
            this.f16153a.v(i, obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f16153a = this;
        }
    };
    private FlexibleConstraintLayout y;
    private FlexibleImageView z;

    private void X() {
        GradientDrawable gradientDrawable;
        FlexibleImageView flexibleImageView;
        if (com.android.efix.d.c(new Object[0], this, m, false, 7981).f1422a) {
            return;
        }
        if (this.T != null && this.d != null) {
            if (!TextUtils.isEmpty(this.T.getPriceBgColor())) {
                gradientDrawable = Y(this.T.getPriceBgColor());
                FlexibleImageView flexibleImageView2 = this.z;
                if (flexibleImageView2 != null) {
                    flexibleImageView2.setImageDrawable(gradientDrawable);
                }
            } else {
                gradientDrawable = null;
            }
            UnifyPriceResponse unifyPriceResponse = this.T;
            if (unifyPriceResponse == null) {
                return;
            }
            String priceBgUrl = unifyPriceResponse.getPriceBgUrl();
            if (!TextUtils.isEmpty(priceBgUrl)) {
                GlideUtils.Builder diskCache = GlideUtils.with(this.d).imageCDNParams(GlideUtils.ImageCDNParams.FULL_SCREEN).load(priceBgUrl).diskCache(DiskCacheStrategy.RESULT);
                if (!TextUtils.isEmpty(this.T.getPriceBgColor()) && gradientDrawable != null) {
                    diskCache.placeholder(gradientDrawable);
                }
                diskCache.into(this.z);
            }
            if (TextUtils.isEmpty(this.T.getPriceBgColor()) && TextUtils.isEmpty(this.T.getPriceBgUrl()) && (flexibleImageView = this.z) != null) {
                flexibleImageView.setImageDrawable(null);
            }
            if (com.xunmeng.pinduoduo.goods.util.j.cq()) {
                Logger.logI("GoodsDetail.UnifyPriceInfoSection", "mUnifyPriceResponse.getActivityGroupModuleCardStyle() = " + this.T.getActivityGroupModuleCardStyle(), "0");
                if (aj()) {
                    FlexibleConstraintLayout flexibleConstraintLayout = this.y;
                    if (flexibleConstraintLayout != null) {
                        flexibleConstraintLayout.setPadding(0, com.xunmeng.pinduoduo.goods.utils.a.g, 0, 0);
                    }
                    FlexibleImageView flexibleImageView3 = this.z;
                    if (flexibleImageView3 != null) {
                        flexibleImageView3.h(com.xunmeng.pinduoduo.goods.utils.a.i, com.xunmeng.pinduoduo.goods.utils.a.i, 0.0f, 0.0f);
                    }
                    ay.o(this.z, com.xunmeng.pinduoduo.goods.utils.a.g);
                    ay.p(this.z, com.xunmeng.pinduoduo.goods.utils.a.g);
                    return;
                }
                FlexibleConstraintLayout flexibleConstraintLayout2 = this.y;
                if (flexibleConstraintLayout2 != null) {
                    flexibleConstraintLayout2.setPadding(0, 0, 0, 0);
                }
                FlexibleImageView flexibleImageView4 = this.z;
                if (flexibleImageView4 != null) {
                    flexibleImageView4.h(0.0f, 0.0f, 0.0f, 0.0f);
                }
                ay.o(this.z, 0);
                ay.p(this.z, 0);
                return;
            }
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073EL", "0");
    }

    private GradientDrawable Y(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, m, false, 7988);
        if (c.f1422a) {
            return (GradientDrawable) c.b;
        }
        if (!TextUtils.equals(this.W, str)) {
            this.W = str;
            this.V = af(r.b(str, -1), 0);
        }
        return this.V;
    }

    private void Z() {
        BorderTextView borderTextView;
        int i = 0;
        if (com.android.efix.d.c(new Object[0], this, m, false, 7991).f1422a) {
            return;
        }
        if (this.T != null && this.d != null) {
            UnifyPriceResponse unifyPriceResponse = this.T;
            boolean isValid = UnifyPriceResponse.PriceTag.isValid(unifyPriceResponse.getPriceTag());
            String tagDesc = unifyPriceResponse.getTagDesc();
            if (TextUtils.isEmpty(tagDesc)) {
                isValid = false;
            }
            int displayWidth = ((ScreenUtil.getDisplayWidth(this.d) - this.r) - ag()) - ScreenUtil.dip2px(8.0f);
            if (this.T != null && (borderTextView = this.F) != null) {
                borderTextView.setMaxWidth(displayWidth);
                ad(false);
                if (isValid && !TextUtils.isEmpty(tagDesc)) {
                    this.F.setVisibility(0);
                    this.F.setText(tagDesc);
                    ay.u(this.F, this.T.getTagColor(), -1);
                    ay.w(this.F, this.T.getTagBgColor(), -1);
                    i = ah();
                } else {
                    this.F.setVisibility(8);
                }
                UnifyPriceResponse unifyPriceResponse2 = this.T;
                if (unifyPriceResponse2 != null && this.F != null) {
                    CollectionUtils.removeNull(unifyPriceResponse2.getDescLabels());
                    if (com.xunmeng.pinduoduo.goods.util.j.cq()) {
                        if (aj()) {
                            this.n = com.xunmeng.pinduoduo.goods.utils.a.g;
                            this.o = com.xunmeng.pinduoduo.goods.utils.a.f;
                            this.p = (com.xunmeng.pinduoduo.goods.utils.a.g * 2) + ScreenUtil.dip2px(0.5f);
                            this.q = (com.xunmeng.pinduoduo.goods.utils.a.f * 2) + ScreenUtil.dip2px(0.5f);
                        } else {
                            this.n = com.xunmeng.pinduoduo.goods.utils.a.j;
                            this.o = com.xunmeng.pinduoduo.goods.utils.a.i;
                            this.p = (this.n * 2) + ScreenUtil.dip2px(0.5f);
                            this.q = (this.o * 2) + ScreenUtil.dip2px(0.5f);
                        }
                    }
                    aa(unifyPriceResponse, displayWidth, i);
                    return;
                }
                return;
            }
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073F2", "0");
    }

    private void aa(UnifyPriceResponse unifyPriceResponse, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (com.android.efix.d.c(new Object[]{unifyPriceResponse, new Integer(i), new Integer(i2)}, this, m, false, 7998).f1422a) {
            return;
        }
        ac();
        List<String> descLabels = unifyPriceResponse.getDescLabels();
        int b = r.b(ay.v(unifyPriceResponse.getDescColor()), -1);
        int b2 = r.b(ay.v(unifyPriceResponse.getLineColor()), -1);
        if (l.u(descLabels) > 0 && !TextUtils.isEmpty((CharSequence) l.y(descLabels, 0))) {
            com.xunmeng.pinduoduo.goods.utils.b.j(this.E, 0);
            com.xunmeng.pinduoduo.goods.utils.b.r(this.E, (CharSequence) l.y(descLabels, 0));
            com.xunmeng.pinduoduo.goods.utils.b.u(this.E, b);
            i4 = ay.c(this.E);
            i3 = i2 + i4;
        } else {
            com.xunmeng.pinduoduo.goods.utils.b.j(this.E, 8);
            i3 = i2;
            i4 = 0;
        }
        String firstDescLabel = unifyPriceResponse.getFirstDescLabel();
        if (l.u(descLabels) <= 1 && !TextUtils.isEmpty(firstDescLabel)) {
            com.xunmeng.pinduoduo.goods.utils.b.j(this.E, 0);
            com.xunmeng.pinduoduo.goods.utils.b.r(this.E, firstDescLabel);
            i5 = ay.c(this.E);
            i3 = (i3 - i4) + i5;
        } else {
            i5 = 0;
        }
        if (l.u(descLabels) > 1 && !TextUtils.isEmpty((CharSequence) l.y(descLabels, 1))) {
            com.xunmeng.pinduoduo.goods.utils.b.j(this.D, 0);
            com.xunmeng.pinduoduo.goods.utils.b.p(this.D, b2);
            com.xunmeng.pinduoduo.goods.utils.b.j(this.C, 0);
            com.xunmeng.pinduoduo.goods.utils.b.r(this.C, (CharSequence) l.y(descLabels, 1));
            com.xunmeng.pinduoduo.goods.utils.b.u(this.C, b);
            int c = ay.c(this.C);
            int i9 = i3 + this.p + c;
            i7 = c;
            i6 = i9;
        } else {
            com.xunmeng.pinduoduo.goods.utils.b.j(this.D, 8);
            com.xunmeng.pinduoduo.goods.utils.b.j(this.C, 8);
            i6 = i3;
            i7 = 0;
        }
        if (l.u(descLabels) > 2 && !TextUtils.isEmpty((CharSequence) l.y(descLabels, 2))) {
            com.xunmeng.pinduoduo.goods.utils.b.j(this.B, 0);
            com.xunmeng.pinduoduo.goods.utils.b.p(this.B, b2);
            com.xunmeng.pinduoduo.goods.utils.b.j(this.A, 0);
            com.xunmeng.pinduoduo.goods.utils.b.r(this.A, (CharSequence) l.y(descLabels, 2));
            com.xunmeng.pinduoduo.goods.utils.b.u(this.A, b);
            int c2 = ay.c(this.A);
            i6 += this.p + c2;
            i8 = c2;
        } else {
            com.xunmeng.pinduoduo.goods.utils.b.j(this.B, 8);
            com.xunmeng.pinduoduo.goods.utils.b.j(this.A, 8);
            i8 = 0;
        }
        ab(i6, i, i6, i2, i5, i8, i7, i4);
    }

    private void ac() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 8013).f1422a) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.E);
        arrayList.add(this.C);
        arrayList.add(this.A);
        for (int i = 0; i < l.v(arrayList); i++) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) ((TextView) l.z(arrayList, i)).getLayoutParams();
            layoutParams.setMargins(0, 0, 0, 0);
            ((TextView) l.z(arrayList, i)).setLayoutParams(layoutParams);
        }
        ViewGroup.LayoutParams layoutParams2 = null;
        BorderTextView borderTextView = this.F;
        if (borderTextView != null) {
            layoutParams2 = borderTextView.getLayoutParams();
        }
        if (layoutParams2 instanceof ConstraintLayout.LayoutParams) {
            ((ConstraintLayout.LayoutParams) layoutParams2).goneLeftMargin = 0;
            this.F.setLayoutParams(layoutParams2);
        }
        ad(false);
    }

    private void ad(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, m, false, 8017).f1422a) {
            return;
        }
        if (z) {
            com.xunmeng.pinduoduo.goods.utils.b.v(this.A, 12);
            com.xunmeng.pinduoduo.goods.utils.b.v(this.C, 12);
            com.xunmeng.pinduoduo.goods.utils.b.v(this.E, 12);
            com.xunmeng.pinduoduo.goods.utils.b.v(this.F, 12);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.B.getLayoutParams();
            int i = this.o;
            layoutParams.setMargins(i, 0, i, 0);
            this.B.setLayoutParams(layoutParams);
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.D.getLayoutParams();
            int i2 = this.o;
            layoutParams2.setMargins(i2, 0, i2, 0);
            this.D.setLayoutParams(layoutParams2);
            BorderTextView borderTextView = this.F;
            if (borderTextView != null) {
                ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) borderTextView.getLayoutParams();
                int i3 = this.o;
                layoutParams3.setMargins(i3, 0, i3, 0);
                this.F.setLayoutParams(layoutParams3);
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.goods.utils.b.v(this.A, 13);
        com.xunmeng.pinduoduo.goods.utils.b.v(this.C, 13);
        com.xunmeng.pinduoduo.goods.utils.b.v(this.E, 13);
        com.xunmeng.pinduoduo.goods.utils.b.v(this.F, 13);
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) this.B.getLayoutParams();
        int i4 = this.n;
        layoutParams4.setMargins(i4, 0, i4, 0);
        this.B.setLayoutParams(layoutParams4);
        ConstraintLayout.LayoutParams layoutParams5 = (ConstraintLayout.LayoutParams) this.D.getLayoutParams();
        int i5 = this.n;
        layoutParams5.setMargins(i5, 0, i5, 0);
        this.D.setLayoutParams(layoutParams5);
        BorderTextView borderTextView2 = this.F;
        if (borderTextView2 != null) {
            ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) borderTextView2.getLayoutParams();
            layoutParams6.setMargins(com.xunmeng.pinduoduo.goods.utils.a.k, 0, com.xunmeng.pinduoduo.goods.utils.a.k, 0);
            this.F.setLayoutParams(layoutParams6);
        }
    }

    private static GradientDrawable af(int i, int i2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, null, m, true, 8030);
        if (c.f1422a) {
            return (GradientDrawable) c.b;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(i2);
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }

    private int ah() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, m, false, 8031);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        BorderTextView borderTextView = this.F;
        if (borderTextView == null) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = borderTextView.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return (int) (((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + this.F.getPaddingLeft() + this.F.getPaddingRight() + ak.a(this.F));
        }
        return 0;
    }

    private int ai() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, m, false, 8032);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (com.xunmeng.pinduoduo.goods.utils.b.l(this.F)) {
            return ay.c(this.F) + this.F.getPaddingLeft() + this.F.getPaddingRight();
        }
        return 0;
    }

    private boolean aj() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, m, false, 8035);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        UnifyPriceResponse unifyPriceResponse = this.T;
        return unifyPriceResponse != null && unifyPriceResponse.getActivityGroupModuleCardStyle() == 2;
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    public void k(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, m, false, 7973).f1422a) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = ScreenUtil.dip2px(66.0f);
        view.setLayoutParams(layoutParams);
        if (view instanceof FlexibleConstraintLayout) {
            this.y = (FlexibleConstraintLayout) view;
        }
        this.z = (FlexibleImageView) view.findViewById(R.id.pdd_res_0x7f090c5e);
        this.U = new f(view, this, com.xunmeng.android_ui.a.a.x);
        this.A = (TextView) view.findViewById(R.id.pdd_res_0x7f09192b);
        this.B = view.findViewById(R.id.pdd_res_0x7f091cf1);
        this.C = (TextView) view.findViewById(R.id.pdd_res_0x7f09192c);
        this.D = view.findViewById(R.id.pdd_res_0x7f091cf2);
        this.E = (TextView) view.findViewById(R.id.pdd_res_0x7f09192d);
        BorderTextView borderTextView = (BorderTextView) view.findViewById(R.id.pdd_res_0x7f09194e);
        this.F = borderTextView;
        if (borderTextView != null) {
            borderTextView.getPaint().setFakeBoldText(true);
        }
        this.G = (FlexibleImageView) view.findViewById(R.id.pdd_res_0x7f091cc2);
        this.H = view.findViewById(R.id.pdd_res_0x7f09052c);
        this.I = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f091cc3);
        this.J = view.findViewById(R.id.pdd_res_0x7f091ca6);
        this.K = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090966);
        this.L = (TextView) view.findViewById(R.id.pdd_res_0x7f091745);
        this.Q = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f09078d);
        this.M = view.findViewById(R.id.pdd_res_0x7f091494);
        this.N = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f09047a);
        this.O = (GoodsMilliCountDownSpike) view.findViewById(R.id.pdd_res_0x7f091741);
        this.P = (BorderTextView) view.findViewById(R.id.pdd_res_0x7f091742);
        this.R = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f09078b);
        this.S = view.findViewById(R.id.pdd_res_0x7f091493);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, m, false, 8033).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073FL", "0");
        if (aa.a()) {
            return;
        }
        if (view == this.J) {
            UnifyPriceResponse unifyPriceResponse = this.T;
            if (unifyPriceResponse == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073FM", "0");
                com.xunmeng.pinduoduo.goods.m.a.c.b(view.getContext(), 50000, "GoodsDetail.UnifyPriceInfoSection#click", "mBannerClickAreaView, mUnifyPriceResponse is null");
                return;
            }
            UnifyPriceResponse.Banner banner = unifyPriceResponse.getBanner();
            if (banner != null && banner.getAction() != null) {
                UnifyPriceResponse.a action = banner.getAction();
                JSONObject jsonElementToJSONObject = JSONFormatUtils.jsonElementToJSONObject(action.c());
                com.xunmeng.pinduoduo.m.a aVar = new com.xunmeng.pinduoduo.m.a();
                aVar.a(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION, action.b());
                aVar.e(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, jsonElementToJSONObject);
                y yVar = new y(null, null);
                ArrayList arrayList = new ArrayList();
                arrayList.add(aVar.f());
                try {
                    yVar.a(arrayList, this.d);
                } catch (Exception e) {
                    Logger.logE("GoodsDetail.UnifyPriceInfoSection", "click DynamicAction.execute exception. " + e, "0");
                }
                com.xunmeng.pinduoduo.goods.dynamic.b.b.f(this.d, action.a());
                return;
            } else if (banner != null && !TextUtils.isEmpty(banner.getAlertUrl())) {
                q.n(null, banner.getAlertUrl(), null, n.c(this.d), null, false);
                com.xunmeng.pinduoduo.goods.utils.track.b.b(this.d).b(3451881).n().p();
                return;
            } else {
                Logger.logE("GoodsDetail.UnifyPriceInfoSection", "click, banner is null or banner.getAlertUrl() is null, banner = " + banner, "0");
                Context context = view.getContext();
                com.xunmeng.pinduoduo.goods.m.a.c.b(context, 50000, "GoodsDetail.UnifyPriceInfoSection#click", "banner is null or banner.getAlertUrl() is null, banner = " + banner);
                return;
            }
        }
        Logger.logE("GoodsDetail.UnifyPriceInfoSection", "click v = " + view, "0");
        Context context2 = view.getContext();
        com.xunmeng.pinduoduo.goods.m.a.c.b(context2, 50000, "GoodsDetail.UnifyPriceInfoSection#click", "v = " + view);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: u */
    public void l(m mVar) {
        if (com.android.efix.d.c(new Object[]{mVar}, this, m, false, 7978).f1422a) {
            return;
        }
        UnifyPriceResponse b = com.xunmeng.pinduoduo.goods.model.n.b(mVar);
        if (b == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Ew", "0");
            return;
        }
        this.T = b;
        X();
        ae();
        f fVar = this.U;
        if (fVar != null) {
            fVar.b = this.x;
            this.U.c(b);
        }
        Z();
        ay.j(this.b, b.getContentDescription());
    }

    private void ab(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19 = i;
        int i20 = i5;
        if (com.android.efix.d.c(new Object[]{new Integer(i19), new Integer(i2), new Integer(i3), new Integer(i4), new Integer(i20), new Integer(i6), new Integer(i7), new Integer(i8)}, this, m, false, 8004).f1422a) {
            return;
        }
        if (i19 > i2) {
            ad(true);
            if (com.xunmeng.pinduoduo.goods.utils.b.l(this.F)) {
                i18 = ai();
            } else {
                i18 = 0;
            }
            int c = ay.c(this.E);
            int c2 = ay.c(this.C);
            i12 = ay.c(this.A);
            i13 = i18 + c + c2 + i12 + 0;
            if (com.xunmeng.pinduoduo.goods.utils.b.l(this.D)) {
                i13 += this.q;
            }
            if (com.xunmeng.pinduoduo.goods.utils.b.l(this.B)) {
                i13 += this.q;
            }
            i11 = c2;
            i10 = c;
            i9 = i18;
            i19 = i13;
        } else {
            i9 = 0;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            i13 = 0;
        }
        if (i19 > i2) {
            ad(false);
            if (!com.xunmeng.pinduoduo.goods.utils.b.l(this.A)) {
                i15 = i3;
            } else {
                com.xunmeng.pinduoduo.goods.utils.b.j(this.A, 8);
                i15 = i3 - i6;
            }
            if (com.xunmeng.pinduoduo.goods.utils.b.l(this.B)) {
                com.xunmeng.pinduoduo.goods.utils.b.j(this.B, 8);
                i15 -= this.p;
            }
            i14 = i15;
        } else {
            i14 = i19;
            i15 = i3;
        }
        if (i14 > i2) {
            ad(true);
            i13 -= i12;
            if (i12 != 0) {
                i13 -= this.q;
            }
            i14 = i13;
        }
        if (i14 > i2) {
            ad(false);
            if (com.xunmeng.pinduoduo.goods.utils.b.l(this.C)) {
                com.xunmeng.pinduoduo.goods.utils.b.j(this.C, 8);
                i15 -= i7;
            }
            if (com.xunmeng.pinduoduo.goods.utils.b.l(this.D)) {
                com.xunmeng.pinduoduo.goods.utils.b.j(this.D, 8);
                i15 -= this.p;
            }
            UnifyPriceResponse unifyPriceResponse = this.T;
            if (unifyPriceResponse != null && !TextUtils.isEmpty(unifyPriceResponse.getFirstDescLabel())) {
                com.xunmeng.pinduoduo.goods.utils.b.r(this.E, this.T.getFirstDescLabel());
                int c3 = ay.c(this.E);
                i15 = (i15 - i8) + c3;
                i20 = c3;
            }
            i14 = i15;
        }
        if (i14 > i2) {
            ad(true);
            int i21 = i13 - i11;
            if (i11 != 0) {
                i21 -= this.q;
            }
            int c4 = ay.c(this.E);
            i16 = (i21 - i10) + c4;
            i17 = c4;
            i14 = i16;
        } else {
            i16 = i13;
            i17 = 0;
        }
        if (i14 > i2) {
            ad(false);
            if (com.xunmeng.pinduoduo.goods.utils.b.l(this.E)) {
                com.xunmeng.pinduoduo.goods.utils.b.j(this.E, 8);
            }
            i15 = com.xunmeng.pinduoduo.goods.utils.b.l(this.F) ? ai() : 0;
            i14 = i15;
        }
        if (i14 > i2) {
            ad(true);
            i16 = com.xunmeng.pinduoduo.goods.utils.b.l(this.F) ? ai() : 0;
            i14 = i16;
        }
        if (i14 > i2) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Fg", "0");
        }
        Logger.logI("GoodsDetail.UnifyPriceInfoSection", "labelAndTagRemainSpace %s finalMinLabelWidth %s resultLength %s firstMinWidth %s secondMinWidth %s thirdMinWidth %s totalMinWidth %s tagMinWidth %s firstNormalLength %s secondNormalLength %s  thirdNormalLength %s finalNormalLabelWidth %s tagNormalLength %s totalNormalLength %s", "0", Integer.valueOf(i2), Integer.valueOf(i17), Integer.valueOf(i14), Integer.valueOf(i12), Integer.valueOf(i11), Integer.valueOf(i10), Integer.valueOf(i16), Integer.valueOf(i9), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i20), Integer.valueOf(i4), Integer.valueOf(i15));
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0392  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ae() {
        /*
            Method dump skipped, instructions count: 1450
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.goods.s.h.ae():void");
    }

    private int ag() {
        return com.xunmeng.android_ui.a.a.i * 2;
    }

    @Override // com.xunmeng.pinduoduo.goods.s.f.a
    public int a() {
        return this.r + com.xunmeng.android_ui.a.a.b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void v(int i, Object obj) {
        if (i == 0) {
            l.T(this.M, 8);
            this.O.setVisibility(8);
            com.xunmeng.pinduoduo.goods.utils.b.j(this.N, 8);
            com.xunmeng.pinduoduo.goods.utils.b.j(this.R, 8);
            ViewGroup.LayoutParams layoutParams = this.S.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = 0;
                marginLayoutParams.bottomMargin = 0;
            }
            this.S.setLayoutParams(layoutParams);
            UnifyPriceResponse.Banner banner = this.T.getBanner();
            if (banner != null && banner.getDescRearIcon() != null) {
                String color = banner.getColor();
                String clickColor = banner.getClickColor();
                this.Q.setVisibility(0);
                ay.o(this.Q, com.xunmeng.pinduoduo.goods.utils.a.f);
                com.xunmeng.pinduoduo.goods.util.c.a.a(this.Q, com.xunmeng.android_ui.a.a.j, banner.getDescRearIcon(), color, clickColor, true, "GoodsDetail.UnifyPriceInfoSection");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000b, code lost:
        if (r4 != 3) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ boolean w(android.view.View r3, android.view.MotionEvent r4) {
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
            android.widget.TextView r3 = r2.L
            r3.setPressed(r0)
            com.xunmeng.pinduoduo.widget.IconSVGView r3 = r2.K
            r3.setPressed(r0)
            com.xunmeng.pinduoduo.ui.widget.BorderTextView r3 = r2.P
            r3.setPressed(r0)
            goto L30
        L21:
            android.widget.TextView r3 = r2.L
            r3.setPressed(r1)
            com.xunmeng.pinduoduo.widget.IconSVGView r3 = r2.K
            r3.setPressed(r1)
            com.xunmeng.pinduoduo.ui.widget.BorderTextView r3 = r2.P
            r3.setPressed(r1)
        L30:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.goods.s.h.w(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: t */
    public m j(m mVar, GoodsDynamicSection goodsDynamicSection) {
        return mVar;
    }
}
