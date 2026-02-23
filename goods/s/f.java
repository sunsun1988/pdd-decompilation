package com.xunmeng.pinduoduo.goods.s;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.entity.BasePriceSection;
import com.xunmeng.pinduoduo.goods.entity.q;
import com.xunmeng.pinduoduo.goods.entity.section.UnifyPriceResponse;
import com.xunmeng.pinduoduo.goods.util.ae;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.goods.util.n;
import com.xunmeng.pinduoduo.goods.utils.track.b;
import com.xunmeng.pinduoduo.goods.widget.AdaptiveTagView;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.r;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f implements View.OnClickListener, View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f16151a;
    private final View d;
    private final ImageView e;
    private final TextView f;
    private final TextView g;
    private final TextView h;
    private final TextView i;
    private final TextView j;
    private final TextView k;
    private final FrameLayout l;
    private final View m;
    private final AdaptiveTagView n;
    private com.xunmeng.pinduoduo.goods.v.d o;
    private UnifyPriceResponse q;
    private final Context r;
    private final a s;
    private UnifyPriceResponse t;
    private int u;
    public boolean b = false;
    private String p = com.pushsdk.a.d;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        int a();
    }

    private boolean B() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16151a, false, 7975);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        UnifyPriceResponse unifyPriceResponse = this.q;
        return unifyPriceResponse != null && unifyPriceResponse.getPriceTagHiddenEnable() == 1;
    }

    private com.xunmeng.pinduoduo.goods.v.d C(boolean z, int i, int i2) {
        int i3;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Integer(i), new Integer(i2)}, this, f16151a, false, 7977);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.v.d) c.b;
        }
        com.xunmeng.pinduoduo.goods.v.d dVar = this.o;
        if (dVar == null) {
            if (z) {
                i3 = ScreenUtil.dip2px(0.8f);
            } else {
                i3 = com.xunmeng.pinduoduo.goods.utils.a.c;
            }
            int i4 = com.xunmeng.pinduoduo.goods.utils.a.g;
            dVar = new com.xunmeng.pinduoduo.goods.v.d(i4, i4, i3, com.xunmeng.pinduoduo.goods.utils.a.l, i, i2);
            this.o = dVar;
        }
        dVar.b(this.n);
        dVar.a(i, i2);
        return dVar;
    }

    private int D(int i) {
        int i2 = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f16151a, false, 7982);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.q == null) {
            return 0;
        }
        this.k.setVisibility(8);
        this.l.setVisibility(8);
        l.T(this.m, 8);
        this.n.setArrowVisibility(8);
        UnifyPriceResponse unifyPriceResponse = this.q;
        List<com.xunmeng.pinduoduo.goods.entity.l> tagDescRich = unifyPriceResponse.getTagDescRich();
        if (com.xunmeng.pinduoduo.goods.util.j.bt() && tagDescRich != null) {
            this.n.setVisibility(0);
            int b = r.b(ay.v(unifyPriceResponse.getTagBgColor()), -1);
            int b2 = r.b(ay.v(unifyPriceResponse.getTagColor()), -1);
            for (int i3 = 0; i3 < l.u(tagDescRich) - 1; i3++) {
                ((com.xunmeng.pinduoduo.goods.entity.l) l.y(tagDescRich, i3)).r = true;
            }
            this.n.setText(ae.e(tagDescRich));
            this.n.setTextColor(b2);
            this.n.d(b, com.xunmeng.pinduoduo.goods.utils.a.o);
            this.n.setContentTextGravity(17);
            this.n.setTagDescRichHeight(ScreenUtil.dip2px(unifyPriceResponse.getTagDescHeight()));
            int J = J() - i;
            if (com.xunmeng.pinduoduo.goods.utils.b.l(this.n)) {
                this.n.setMaxWidth(Math.max(J, com.xunmeng.pinduoduo.goods.utils.a.aG));
                i2 = this.n.getDisplayTotalWidth();
            }
            return J - i2;
        }
        if (!TextUtils.isEmpty(unifyPriceResponse.getTagDesc())) {
            this.n.setVisibility(0);
            String tagDesc = unifyPriceResponse.getTagDesc();
            int b3 = r.b(ay.v(unifyPriceResponse.getTagBgColor()), -1);
            this.n.setTextColor(r.b(ay.v(unifyPriceResponse.getTagColor()), -1));
            this.n.setText(tagDesc);
            this.n.setFakeBoldText(true);
            this.n.setAdaptiveTagHeight(com.xunmeng.pinduoduo.goods.utils.a.t);
            this.n.d(b3, com.xunmeng.pinduoduo.goods.utils.a.o);
        } else {
            this.n.setVisibility(8);
        }
        int J2 = J() - i;
        if (this.n.getVisibility() == 0) {
            this.n.setMaxWidth(Math.max(J2, com.xunmeng.pinduoduo.goods.utils.a.aG));
            i2 = com.xunmeng.pinduoduo.goods.utils.a.i + ay.g(this.n);
        }
        return J2 - i2;
    }

    private int E() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16151a, false, 7993);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return ay.e(this.f);
    }

    private int F() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16151a, false, 7995);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return ay.d(this.g);
    }

    private int G() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16151a, false, 7999);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return ay.e(this.h);
    }

    private int H() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16151a, false, 8003);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return ay.d(this.i);
    }

    private int I() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16151a, false, 8007);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return ay.d(this.j);
    }

    private int J() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16151a, false, 8008);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.u == 0) {
            this.u = ScreenUtil.getDisplayWidth(this.r);
        }
        return this.u;
    }

    private void v() {
        int D;
        int s;
        boolean z = false;
        if (com.android.efix.d.c(new Object[0], this, f16151a, false, 7943).f1422a) {
            return;
        }
        UnifyPriceResponse unifyPriceResponse = this.q;
        if (unifyPriceResponse != null && this.r != null) {
            String color = unifyPriceResponse.getColor();
            ay.u(this.f, color, -1);
            ay.u(this.g, color, -1);
            ay.u(this.h, color, -1);
            ay.u(this.i, color, -1);
            int w = w(unifyPriceResponse);
            List<BasePriceSection.AfterCouponTagRich> prefixRichList = unifyPriceResponse.getPrefixRichList();
            CollectionUtils.removeNull(prefixRichList);
            if (!prefixRichList.isEmpty()) {
                this.f.setVisibility(0);
                this.g.setVisibility(8);
                l.O(this.f, BasePriceSection.AfterCouponTagRich.getTagContentRich(prefixRichList, 0));
            } else {
                String str = null;
                if (!TextUtils.isEmpty(unifyPriceResponse.getPrice())) {
                    str = "¥";
                }
                this.g.setTextSize(1, 16.0f);
                this.f.setTextSize(1, 15.0f);
                ay.t(this.g, str);
                ay.t(this.f, unifyPriceResponse.getPrefix());
                if (com.xunmeng.pinduoduo.goods.utils.b.l(this.e) && !com.xunmeng.pinduoduo.goods.utils.b.l(this.f)) {
                    ay.n(this.g, com.xunmeng.pinduoduo.goods.utils.a.g);
                }
            }
            List<BasePriceSection.AfterCouponTagRich> priceRichList = unifyPriceResponse.getPriceRichList();
            CollectionUtils.removeNull(priceRichList);
            if (!priceRichList.isEmpty()) {
                this.h.setVisibility(0);
                if (com.xunmeng.pinduoduo.goods.a.b.i()) {
                    l.O(this.h, BasePriceSection.AfterCouponTagRich.getTagContentRichAlignBottom(priceRichList, 0, 13));
                } else {
                    l.O(this.h, BasePriceSection.AfterCouponTagRich.getTagContentRich(priceRichList, 0));
                }
            } else {
                this.h.setTextSize(1, 28.0f);
                ay.t(this.h, unifyPriceResponse.getPrice());
            }
            ay.t(this.i, unifyPriceResponse.getSuffix());
            ay.u(this.j, unifyPriceResponse.getDescColor(), -1);
            ay.t(this.j, unifyPriceResponse.getLinePrice());
            this.j.getPaint().setFlags(17);
            int J = J();
            if (com.xunmeng.pinduoduo.goods.util.j.cq() && this.q.getActivityGroupModuleCardStyle() == 2) {
                J -= com.xunmeng.pinduoduo.goods.utils.a.k;
            }
            int G = G();
            Logger.logI("GoodsDetail.PriceFirstLineViewHelper", "getDiffRightSpace" + this.s.a(), "0");
            int E = w + E() + F() + H() + com.xunmeng.pinduoduo.goods.utils.a.k + this.s.a();
            int I = I();
            y();
            if (J - E < I) {
                this.j.setVisibility(8);
            } else {
                E += I;
            }
            UnifyPriceResponse.PriceTag priceTag = unifyPriceResponse.getPriceTag();
            if (priceTag != null && !TextUtils.isEmpty(priceTag.getTxt())) {
                z = true;
            }
            if (z) {
                D = z(E);
            } else {
                D = D(E);
            }
            if (D < G && D > 0 && (s = D - ay.s(this.h)) > 0) {
                if (com.xunmeng.pinduoduo.goods.a.b.i() && (this.h.getText() instanceof Spanned) && l.u(priceRichList) != 0) {
                    ay.C(s, priceRichList, this.h, 28, 13);
                    if (ay.c(this.h) > D) {
                        this.n.setMaxWidth(Math.max((J - E) - ay.c(this.h), com.xunmeng.pinduoduo.goods.utils.a.aG));
                        return;
                    }
                    return;
                }
                if (this.h.getText() != null) {
                    TextView textView = this.h;
                    l.O(textView, textView.getText().toString());
                }
                ay.B(D, this.h, 28, 15);
                return;
            }
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073Ex", "0");
    }

    private int w(UnifyPriceResponse unifyPriceResponse) {
        int i = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{unifyPriceResponse}, this, f16151a, false, 7951);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        q prefixIcon = unifyPriceResponse.getPrefixIcon();
        if (com.xunmeng.pinduoduo.goods.util.j.bk() && prefixIcon != null && !TextUtils.isEmpty(prefixIcon.f15826a)) {
            ay.k(this.e, ScreenUtil.dip2px(prefixIcon.d), ScreenUtil.dip2px(prefixIcon.e));
            com.xunmeng.pinduoduo.goods.utils.b.j(this.e, 0);
            if (com.xunmeng.pinduoduo.goods.util.j.cw() && this.b && !TextUtils.isEmpty(prefixIcon.b)) {
                if (!TextUtils.equals(this.p, prefixIcon.b)) {
                    GlideUtils.with(this.r).load(prefixIcon.b).into(this.e);
                    this.p = prefixIcon.b;
                }
            } else {
                GlideUtils.with(this.r).load(prefixIcon.f15826a).into(this.e);
            }
            ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                i = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            }
            return ScreenUtil.dip2px(prefixIcon.d) + i;
        }
        com.xunmeng.pinduoduo.goods.utils.b.j(this.e, 8);
        return com.xunmeng.pinduoduo.goods.utils.a.k;
    }

    private void x(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f16151a, false, 7956).f1422a) {
            return;
        }
        UnifyPriceResponse unifyPriceResponse = this.t;
        UnifyPriceResponse unifyPriceResponse2 = this.q;
        if (unifyPriceResponse != unifyPriceResponse2) {
            this.t = unifyPriceResponse2;
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.r).b(i).o().p();
        }
    }

    private void y() {
        boolean z = false;
        if (!com.android.efix.d.c(new Object[0], this, f16151a, false, 7959).f1422a && this.q != null && com.xunmeng.pinduoduo.goods.util.j.S()) {
            boolean z2 = !TextUtils.isEmpty(this.q.getLinePrice());
            UnifyPriceResponse.PriceTag priceTag = this.q.getPriceTag();
            if (priceTag != null && !TextUtils.isEmpty(priceTag.getTxt())) {
                z = true;
            }
            boolean isEmpty = true ^ TextUtils.isEmpty(this.q.getTagDesc());
            if (z2) {
                if (z || isEmpty) {
                    com.xunmeng.pinduoduo.goods.m.a.c.a(54300, "delete is invalid", "checkDeletePriceValid(), haveDeletePrice = true, priceTagValid = " + z + ", haveDescTag = " + isEmpty);
                    this.j.setVisibility(8);
                }
            }
        }
    }

    private int z(int i) {
        int A;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f16151a, false, 7963);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        UnifyPriceResponse unifyPriceResponse = this.q;
        if (unifyPriceResponse == null) {
            return 0;
        }
        UnifyPriceResponse.PriceTag priceTag = unifyPriceResponse.getPriceTag();
        if (priceTag != null && !TextUtils.isEmpty(priceTag.getTxt())) {
            x(5406931);
            int J = J() - i;
            if (com.xunmeng.pinduoduo.goods.util.j.J() && (A = A(priceTag, J)) > 0) {
                return A;
            }
            if (!TextUtils.isEmpty(priceTag.getClickUrl())) {
                l.T(this.m, 0);
                this.m.setOnClickListener(this);
            } else {
                l.T(this.m, 8);
            }
            String color = priceTag.getColor();
            ay.u(this.k, color, -1);
            ay.t(this.k, priceTag.getTxt());
            if (priceTag.isHiddenArrow()) {
                ay.o(this.k, com.xunmeng.pinduoduo.goods.utils.a.i);
                com.xunmeng.pinduoduo.goods.utils.b.j(this.l, 8);
            } else {
                ay.o(this.k, com.xunmeng.pinduoduo.goods.utils.a.k);
                com.xunmeng.pinduoduo.goods.util.c.a.a(this.l, com.xunmeng.android_ui.a.a.j, "58903", color, color, false, "GoodsDetail.PriceFirstLineViewHelper");
            }
            int G = ((J - G()) - ay.b(this.l)) - ay.s(this.k);
            int y = ay.y(this.k, true);
            if (y > G && B()) {
                this.k.setVisibility(8);
                return J;
            }
            if (G < y) {
                String charSequence = TextUtils.ellipsize(priceTag.getTxt(), this.k.getPaint(), G, TextUtils.TruncateAt.END).toString();
                if (TextUtils.isEmpty(ae.b(charSequence))) {
                    String b = ae.b(priceTag.getTxt());
                    if (!TextUtils.isEmpty(b)) {
                        charSequence = b + ImString.getString((int) R.string.goods_detail_text_view_ellipsize_end);
                    } else {
                        Logger.logE("GoodsDetail.PriceFirstLineViewHelper", "processPreAfterCoupon, data not has num, processString = " + charSequence, "0");
                    }
                }
                ay.t(this.k, charSequence);
                y = ay.y(this.k, true);
            }
            ViewGroup.LayoutParams layoutParams = this.k.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = y;
                this.k.setLayoutParams(layoutParams);
            }
            return ((J - ay.b(this.l)) - ay.s(this.k)) - y;
        }
        this.k.setVisibility(8);
        this.l.setVisibility(8);
        this.n.setVisibility(8);
        return J() - i;
    }

    public void c(UnifyPriceResponse unifyPriceResponse) {
        if (com.android.efix.d.c(new Object[]{unifyPriceResponse}, this, f16151a, false, 7942).f1422a) {
            return;
        }
        this.q = unifyPriceResponse;
        l.T(this.d, 0);
        v();
        ay.j(this.m, unifyPriceResponse.getContentDescription());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        UnifyPriceResponse.PriceTag priceTag;
        if (com.android.efix.d.c(new Object[]{view}, this, f16151a, false, 8018).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073EJ", "0");
        if (aa.a()) {
            return;
        }
        if (view == this.m) {
            UnifyPriceResponse unifyPriceResponse = this.q;
            if (unifyPriceResponse == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073EK", "0");
                com.xunmeng.pinduoduo.goods.m.a.c.b(view.getContext(), 50000, "GoodsDetail.PriceFirstLineViewHelper#click", "click mPriceTagClickView, mUnifyPriceResponse is null");
                return;
            }
            UnifyPriceResponse.PriceTag priceTag2 = unifyPriceResponse.getPriceTag();
            if (priceTag2 != null && !TextUtils.isEmpty(priceTag2.getClickUrl())) {
                com.xunmeng.pinduoduo.goods.util.q.n(null, priceTag2.getClickUrl(), null, n.c(this.r), null, false);
                com.xunmeng.pinduoduo.goods.utils.track.b.b(this.r).b(5406931).n().p();
                return;
            }
            Logger.logE("GoodsDetail.PriceFirstLineViewHelper", "click, priceTag = " + priceTag2, "0");
            Context context = view.getContext();
            com.xunmeng.pinduoduo.goods.m.a.c.b(context, 50000, "GoodsDetail.PriceFirstLineViewHelper#click", "priceTag = " + priceTag2);
        } else if (view == this.n && this.q != null && com.xunmeng.pinduoduo.goods.util.j.J() && (priceTag = this.q.getPriceTag()) != null) {
            String clickUrl = priceTag.getClickUrl();
            if (!TextUtils.isEmpty(clickUrl)) {
                HashMap<String, Object> a2 = com.xunmeng.pinduoduo.goods.util.h.a(priceTag.getClickTrack());
                b.a b = com.xunmeng.pinduoduo.goods.utils.track.b.b(this.r);
                for (Map.Entry<String, Object> entry : a2.entrySet()) {
                    if (entry != null) {
                        b.i(entry.getKey(), entry.getValue());
                    }
                }
                b.n().p();
                com.xunmeng.pinduoduo.goods.util.q.n(null, clickUrl, null, n.c(this.r), null, false);
            }
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{view, motionEvent}, this, f16151a, false, 8012);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (motionEvent.getAction() == 1) {
            view.performClick();
        }
        return false;
    }

    private int A(UnifyPriceResponse.PriceTag priceTag, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{priceTag, new Integer(i)}, this, f16151a, false, 7967);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        String bgColor = priceTag.getBgColor();
        if (TextUtils.isEmpty(bgColor) && !priceTag.isChatBubbleStyle()) {
            this.n.setVisibility(8);
            return 0;
        }
        boolean isFakeBold = priceTag.isFakeBold();
        String prefixTxt = priceTag.getPrefixTxt();
        String txt = priceTag.getTxt();
        String firstTxt = priceTag.getFirstTxt();
        String color = priceTag.getColor();
        String clickColor = priceTag.getClickColor();
        String clickBgColor = priceTag.getClickBgColor();
        this.k.setVisibility(8);
        this.l.setVisibility(8);
        int b = r.b(ay.v(color), -1);
        int b2 = r.b(ay.v(clickColor), -1);
        int b3 = r.b(ay.v(bgColor), -1);
        int b4 = r.b(ay.v(clickBgColor), -1);
        if (!TextUtils.isEmpty(prefixTxt)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int m = l.m(prefixTxt);
            spannableStringBuilder.append((CharSequence) prefixTxt).append((CharSequence) " ").setSpan(C(isFakeBold, b, b2), m, m + 1, 33);
            spannableStringBuilder.append((CharSequence) txt);
            this.n.setText(spannableStringBuilder);
        } else {
            this.n.setText(txt);
        }
        this.n.setVisibility(0);
        this.n.setFakeBoldText(isFakeBold);
        this.n.c(b, b2);
        if (priceTag.isChatBubbleStyle()) {
            this.n.f(R.drawable.pdd_res_0x7f070541, R.drawable.pdd_res_0x7f070542);
            this.n.a(0, com.xunmeng.pinduoduo.goods.utils.a.d);
        } else {
            this.n.setAdaptiveTagHeight(com.xunmeng.pinduoduo.goods.utils.a.t);
            this.n.e(b3, b4, com.xunmeng.pinduoduo.goods.utils.a.o);
        }
        if (!TextUtils.isEmpty(priceTag.getClickUrl()) && !priceTag.isChatBubbleStyle()) {
            l.T(this.m, 0);
            this.m.setOnClickListener(this);
            this.n.setArrowVisibility(0);
            this.n.setOnClickListener(this);
        } else {
            l.T(this.m, 8);
            this.n.setArrowVisibility(8);
            this.n.setClickable(false);
            if (!TextUtils.isEmpty(priceTag.getClickUrl())) {
                this.n.setOnClickListener(this);
            }
        }
        if (priceTag.isHiddenArrow()) {
            this.n.setArrowVisibility(8);
        } else {
            this.n.setArrowVisibility(0);
            this.n.setOnClickListener(this);
            this.n.setClickable(true);
        }
        int G = i - G();
        int displayWidth = this.n.getDisplayWidth() + com.xunmeng.pinduoduo.goods.utils.a.i;
        if (displayWidth > G && firstTxt != null) {
            this.n.setText(firstTxt);
            displayWidth = this.n.getDisplayWidth() + com.xunmeng.pinduoduo.goods.utils.a.i;
        }
        if (displayWidth > G && B()) {
            this.n.setVisibility(8);
            return i;
        }
        this.n.setMaxWidth(Math.max(G, com.xunmeng.pinduoduo.goods.utils.a.aG));
        return i - (this.n.getDisplayWidth() + com.xunmeng.pinduoduo.goods.utils.a.i);
    }

    public f(View view, a aVar, int i) {
        this.r = view.getContext();
        this.s = aVar;
        View findViewById = view.findViewById(R.id.pdd_res_0x7f09046f);
        this.d = findViewById;
        ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
        layoutParams.height = i;
        findViewById.setLayoutParams(layoutParams);
        this.e = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909e8);
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f091c27);
        this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f091c29);
        this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f091c26);
        this.j = (TextView) view.findViewById(R.id.pdd_res_0x7f091c25);
        this.i = (TextView) view.findViewById(R.id.pdd_res_0x7f091c2a);
        this.k = (TextView) view.findViewById(R.id.pdd_res_0x7f091c28);
        this.l = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f09078c);
        this.m = view.findViewById(R.id.pdd_res_0x7f091d11);
        this.n = (AdaptiveTagView) view.findViewById(R.id.pdd_res_0x7f0902c9);
    }
}
