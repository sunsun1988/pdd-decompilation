package com.xunmeng.pinduoduo.goods.s;

import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.entity.l;
import com.xunmeng.pinduoduo.goods.entity.q;
import com.xunmeng.pinduoduo.goods.entity.section.UnifyPriceResponse;
import com.xunmeng.pinduoduo.goods.model.m;
import com.xunmeng.pinduoduo.goods.model.n;
import com.xunmeng.pinduoduo.goods.s.b;
import com.xunmeng.pinduoduo.goods.util.ae;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.util.ab;
import com.xunmeng.pinduoduo.util.r;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends com.xunmeng.pinduoduo.goods.widget.c implements b.a {
    public static com.android.efix.a m;
    private int A = 0;
    private int B = 0;
    private String C = com.pushsdk.a.d;
    private GradientDrawable D;
    private String E;
    private ImageView r;
    private b s;
    private TextView t;
    private View u;
    private TextView v;
    private ImageView w;
    private TextView y;
    private UnifyPriceResponse z;

    private void F() {
        String str;
        l lVar;
        int i;
        int i2;
        if (com.android.efix.d.c(new Object[0], this, m, false, 7933).f1422a) {
            return;
        }
        if (this.z != null && this.d != null) {
            String descColor = this.z.getDescColor();
            l lVar2 = null;
            if (!this.z.getDescLabels().isEmpty()) {
                str = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(this.z.getDescLabels(), 0);
            } else {
                str = null;
            }
            q descLabelsIcon = this.z.getDescLabelsIcon();
            if (this.w != null && com.xunmeng.pinduoduo.goods.util.j.aY()) {
                if (descLabelsIcon != null && !TextUtils.isEmpty(descLabelsIcon.f15826a)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.U(this.w, 0);
                    ViewGroup.LayoutParams layoutParams = this.w.getLayoutParams();
                    if (descLabelsIcon.e > 0) {
                        i = ScreenUtil.dip2px(descLabelsIcon.e);
                    } else {
                        i = com.xunmeng.pinduoduo.goods.utils.a.p;
                    }
                    layoutParams.height = i;
                    if (descLabelsIcon.d > 0) {
                        i2 = ScreenUtil.dip2px(descLabelsIcon.d);
                    } else {
                        i2 = com.xunmeng.pinduoduo.goods.utils.a.l;
                    }
                    layoutParams.width = i2;
                    if (com.xunmeng.pinduoduo.goods.util.j.cw() && this.x && !TextUtils.isEmpty(descLabelsIcon.b)) {
                        if (!TextUtils.equals(this.C, descLabelsIcon.b)) {
                            GlideUtils.with(this.d).load(descLabelsIcon.b).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).into(this.w);
                            this.C = descLabelsIcon.b;
                        }
                    } else {
                        GlideUtils.with(this.d).load(descLabelsIcon.f15826a).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).into(this.w);
                    }
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.U(this.w, 8);
                }
            }
            if (com.xunmeng.pinduoduo.goods.utils.b.l(this.t)) {
                com.xunmeng.pinduoduo.goods.utils.b.v(this.t, 13);
            }
            if (com.xunmeng.pinduoduo.goods.utils.b.l(this.v)) {
                com.xunmeng.pinduoduo.goods.utils.b.v(this.v, 13);
            }
            List<l> newDescLabels = this.z.getNewDescLabels();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (com.xunmeng.pinduoduo.goods.util.j.bf() && newDescLabels != null) {
                if (!newDescLabels.isEmpty()) {
                    lVar = (l) com.xunmeng.pinduoduo.aop_defensor.l.y(newDescLabels, 0);
                } else {
                    lVar = null;
                }
                if (lVar != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(lVar);
                    spannableStringBuilder.append(ae.e(arrayList));
                    ay.t(this.t, spannableStringBuilder);
                }
            } else {
                ay.t(this.t, str);
                ay.u(this.t, descColor, -1);
                lVar = null;
            }
            List<String> descLabels = this.z.getDescLabels();
            if (com.xunmeng.pinduoduo.goods.util.j.bf() && this.u != null && this.v != null && newDescLabels != null) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(newDescLabels) > 1) {
                    lVar2 = (l) com.xunmeng.pinduoduo.aop_defensor.l.y(newDescLabels, 1);
                }
                if (lVar2 != null && !TextUtils.isEmpty(lVar2.f15812a)) {
                    if (lVar != null && !TextUtils.isEmpty(lVar.f15812a)) {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(this.u, 0);
                    } else {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(this.u, 8);
                    }
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(lVar2);
                    spannableStringBuilder2.append(ae.e(arrayList2));
                    ay.t(this.t, spannableStringBuilder2);
                    ay.t(this.v, spannableStringBuilder);
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.u, 8);
                    this.v.setVisibility(8);
                }
            } else if (this.u != null && this.v != null) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(descLabels) <= 1 || TextUtils.isEmpty((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(descLabels, 1))) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.u, 8);
                    this.v.setVisibility(8);
                } else {
                    String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(this.z.getDescLabels(), 1);
                    if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(this.u, 0);
                    } else {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(this.u, 8);
                    }
                    ay.u(this.v, descColor, -1);
                    ay.t(this.t, str2);
                    ay.t(this.v, str);
                }
            }
            if (com.xunmeng.pinduoduo.goods.util.j.bw() && this.z.getSubDescRichLabel() != null) {
                com.xunmeng.pinduoduo.goods.utils.b.j(this.y, 0);
                com.xunmeng.pinduoduo.goods.utils.b.r(this.y, ae.h(this.y, this.z.getSubDescRichLabel(), 12, false, com.xunmeng.pinduoduo.goods.utils.a.d));
                return;
            }
            com.xunmeng.pinduoduo.goods.utils.b.j(this.y, 8);
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073E7", "0");
    }

    private void G() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 7934).f1422a) {
            return;
        }
        if (this.z != null && this.d != null) {
            GradientDrawable gradientDrawable = null;
            if (!TextUtils.isEmpty(this.z.getPriceBgColor())) {
                gradientDrawable = H(this.z.getPriceBgColor());
                this.r.setImageDrawable(gradientDrawable);
            }
            UnifyPriceResponse unifyPriceResponse = this.z;
            if (unifyPriceResponse == null) {
                return;
            }
            String priceBgUrl = unifyPriceResponse.getPriceBgUrl();
            if (!TextUtils.isEmpty(priceBgUrl)) {
                GlideUtils.Builder diskCacheStrategy = GlideUtils.with(this.d).imageCDNParams(GlideUtils.ImageCDNParams.FULL_SCREEN).load(priceBgUrl).diskCacheStrategy(DiskCacheStrategy.RESULT);
                if (!TextUtils.isEmpty(this.z.getPriceBgColor()) && gradientDrawable != null) {
                    diskCacheStrategy.placeholder(gradientDrawable);
                }
                diskCacheStrategy.into(this.r);
            }
            if (TextUtils.isEmpty(this.z.getPriceBgColor()) && TextUtils.isEmpty(this.z.getPriceBgUrl())) {
                this.r.setImageDrawable(H("#FFFFFF"));
                return;
            }
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073E7", "0");
    }

    private GradientDrawable H(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, m, false, 7935);
        if (c.f1422a) {
            return (GradientDrawable) c.b;
        }
        if (!TextUtils.equals(this.E, str)) {
            this.E = str;
            this.D = ab.d(r.b(str, -1), 0.0f);
        }
        return this.D;
    }

    private l I(l lVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{lVar}, this, m, false, 7938);
        if (c.f1422a) {
            return (l) c.b;
        }
        l lVar2 = new l();
        lVar2.d = 12;
        lVar2.f = lVar.f;
        lVar2.b = lVar.b;
        lVar2.f15812a = lVar.f15812a;
        lVar2.g = lVar.g;
        lVar2.h = lVar.h;
        lVar2.c = lVar.c;
        lVar2.e = lVar.e;
        return lVar2;
    }

    private static int J(TextView textView) {
        int i = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{textView}, null, m, true, 7939);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (textView == null || textView.getVisibility() == 8) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            i = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
        }
        return (int) (i + ae.c(textView));
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    public void k(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, m, false, 7931).f1422a) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int dip2px = ScreenUtil.dip2px(38.0f);
        layoutParams.height = dip2px;
        view.setLayoutParams(layoutParams);
        this.r = (ImageView) view.findViewById(R.id.pdd_res_0x7f090c5f);
        this.s = new b(view, this, dip2px);
        this.t = (TextView) view.findViewById(R.id.pdd_res_0x7f091c2b);
        this.u = view.findViewById(R.id.pdd_res_0x7f091c23);
        this.v = (TextView) view.findViewById(R.id.pdd_res_0x7f091c24);
        this.w = (ImageView) view.findViewById(R.id.pdd_res_0x7f0914ae);
        this.y = (TextView) view.findViewById(R.id.pdd_res_0x7f0915c5);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: o */
    public void l(m mVar) {
        if (com.android.efix.d.c(new Object[]{mVar}, this, m, false, 7932).f1422a) {
            return;
        }
        UnifyPriceResponse b = n.b(mVar);
        if (b == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073E6", "0");
            return;
        }
        this.z = b;
        G();
        F();
        b bVar = this.s;
        if (bVar != null) {
            bVar.b = this.x;
            this.s.c(b);
        }
        ay.j(this.b, b.getContentDescription());
    }

    @Override // com.xunmeng.pinduoduo.goods.s.b.a
    public int p() {
        q descLabelsIcon;
        int i;
        int i2 = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, m, false, 7936);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        UnifyPriceResponse unifyPriceResponse = this.z;
        if (unifyPriceResponse == null) {
            descLabelsIcon = null;
        } else {
            descLabelsIcon = unifyPriceResponse.getDescLabelsIcon();
        }
        if (com.xunmeng.pinduoduo.goods.util.j.aY() && descLabelsIcon != null && !TextUtils.isEmpty(descLabelsIcon.f15826a)) {
            i = descLabelsIcon.d + 2;
        } else {
            i = 0;
        }
        ImageView imageView = this.w;
        if (imageView != null && imageView.getVisibility() == 8) {
            i = 0;
        }
        int J = J(this.t);
        int J2 = J(this.v);
        int i3 = com.xunmeng.pinduoduo.goods.utils.a.o;
        if (J > 0 && J2 > 0) {
            i2 = com.xunmeng.android_ui.a.a.j + com.xunmeng.android_ui.a.a.b;
        }
        int i4 = J + i2 + J2 + i3;
        float f = i;
        this.A = ScreenUtil.dip2px(f) + i4;
        this.B = J(this.y) + com.xunmeng.pinduoduo.goods.utils.a.p + i3;
        if (com.xunmeng.pinduoduo.goods.util.j.bw() && com.xunmeng.pinduoduo.goods.utils.b.l(this.y)) {
            return Math.max(this.A, this.B);
        }
        return i4 + ScreenUtil.dip2px(f);
    }

    @Override // com.xunmeng.pinduoduo.goods.s.b.a
    public void q(int i) {
        ImageView imageView;
        TextView textView;
        int i2 = 0;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, m, false, 7937).f1422a) {
            return;
        }
        q qVar = null;
        l lVar = null;
        l lVar2 = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    if (com.xunmeng.pinduoduo.goods.util.j.bw() && com.xunmeng.pinduoduo.goods.utils.b.l(this.y) && this.A < this.B) {
                        com.xunmeng.pinduoduo.goods.utils.b.j(this.y, 8);
                        this.B = 0;
                    }
                    TextView textView2 = this.v;
                    if (textView2 != null && textView2.getVisibility() == 0) {
                        this.v.setVisibility(8);
                    }
                    View view = this.u;
                    if (view != null && view.getVisibility() == 0) {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(this.u, 8);
                    }
                    UnifyPriceResponse unifyPriceResponse = this.z;
                    if (unifyPriceResponse != null) {
                        lVar = unifyPriceResponse.getNewFirstDescLabel();
                    }
                    if (com.xunmeng.pinduoduo.goods.util.j.bf() && lVar != null) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(lVar);
                        spannableStringBuilder.append(ae.e(arrayList));
                        ay.t(this.t, spannableStringBuilder);
                        return;
                    }
                    String firstDescLabel = this.z.getFirstDescLabel();
                    if (!TextUtils.isEmpty(firstDescLabel) && (textView = this.t) != null) {
                        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, firstDescLabel);
                        return;
                    }
                    return;
                }
                return;
            }
            ImageView imageView2 = this.w;
            if (imageView2 != null && imageView2.getVisibility() == 0) {
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.w, 8);
            }
            UnifyPriceResponse unifyPriceResponse2 = this.z;
            if (unifyPriceResponse2 != null && unifyPriceResponse2.getNewDescLabels() != null && com.xunmeng.pinduoduo.aop_defensor.l.u(this.z.getNewDescLabels()) >= 2) {
                List<l> newDescLabels = this.z.getNewDescLabels();
                if (com.xunmeng.pinduoduo.goods.utils.b.l(this.t)) {
                    if (this.t.getText() instanceof Spanned) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(I((l) com.xunmeng.pinduoduo.aop_defensor.l.y(newDescLabels, 1)));
                        spannableStringBuilder2.append(ae.e(arrayList2));
                        ay.t(this.t, spannableStringBuilder2);
                    } else {
                        com.xunmeng.pinduoduo.goods.utils.b.v(this.t, 12);
                    }
                }
                if (com.xunmeng.pinduoduo.goods.utils.b.l(this.v) && com.xunmeng.pinduoduo.aop_defensor.l.u(newDescLabels) > 0) {
                    if (this.v.getText() instanceof Spanned) {
                        if (!newDescLabels.isEmpty()) {
                            lVar2 = I((l) com.xunmeng.pinduoduo.aop_defensor.l.y(newDescLabels, 0));
                        }
                        if (lVar2 != null) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(lVar2);
                            spannableStringBuilder3.append(ae.e(arrayList3));
                            ay.t(this.v, spannableStringBuilder3);
                            return;
                        }
                        return;
                    }
                    com.xunmeng.pinduoduo.goods.utils.b.v(this.v, 12);
                    return;
                }
                return;
            }
            return;
        }
        if (com.xunmeng.pinduoduo.goods.util.j.bw() && com.xunmeng.pinduoduo.goods.utils.b.l(this.y) && this.A < this.B) {
            com.xunmeng.pinduoduo.goods.utils.b.j(this.y, 8);
            this.B = 0;
        }
        UnifyPriceResponse unifyPriceResponse3 = this.z;
        if (unifyPriceResponse3 != null) {
            qVar = unifyPriceResponse3.getDescLabelsIcon();
        }
        if (com.xunmeng.pinduoduo.goods.util.j.aY() && qVar != null && !TextUtils.isEmpty(qVar.f15826a)) {
            i2 = qVar.d + 2;
        }
        if (i2 > 0 && (imageView = this.w) != null && imageView.getVisibility() == 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.w, 8);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: n */
    public m j(m mVar, GoodsDynamicSection goodsDynamicSection) {
        return mVar;
    }
}
