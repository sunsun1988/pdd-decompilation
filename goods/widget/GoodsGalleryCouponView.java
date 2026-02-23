package com.xunmeng.pinduoduo.goods.widget;

import android.content.Context;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.entity.BasePriceSection;
import com.xunmeng.pinduoduo.goods.entity.BrowsePriceResponse;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GoodsGalleryCouponView extends FrameLayout implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f16243a;
    private View d;
    private TextView e;
    private TextView f;
    private TextView g;
    private TextView h;
    private TextView i;
    private TextView j;
    private AdaptiveTagView k;
    private FrameLayout l;
    private View m;
    private TextView n;
    private TextView o;
    private boolean p;
    private BrowsePriceResponse q;
    private Context r;
    private int s;
    private a t;
    private boolean u;
    private com.xunmeng.pinduoduo.goods.v.d v;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        int H();

        void I();

        void J();
    }

    private boolean A(BrowsePriceResponse.PriceTag priceTag) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{priceTag}, this, f16243a, false, 8397);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return !TextUtils.isEmpty(priceTag.getBgColor()) || priceTag.isChatBubbleStyle();
    }

    private int B(BrowsePriceResponse.PriceTag priceTag, int i) {
        int g;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{priceTag, new Integer(i)}, this, f16243a, false, 8401);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        String prefixTxt = priceTag.getPrefixTxt();
        if (TextUtils.isEmpty(prefixTxt)) {
            return 0;
        }
        String txt = priceTag.getTxt();
        String color = priceTag.getColor();
        int b = com.xunmeng.pinduoduo.util.r.b(com.xunmeng.pinduoduo.goods.util.ay.v(color), -1);
        if (!TextUtils.isEmpty(priceTag.getClickUrl())) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.m, 0);
            this.m.setOnClickListener(this);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.m, 8);
        }
        if (priceTag.isHiddenArrow()) {
            com.xunmeng.pinduoduo.goods.util.ay.o(this.j, com.xunmeng.pinduoduo.goods.utils.a.i);
            com.xunmeng.pinduoduo.goods.utils.b.j(this.l, 8);
        } else {
            com.xunmeng.pinduoduo.goods.util.ay.o(this.j, com.xunmeng.pinduoduo.goods.utils.a.k);
            com.xunmeng.pinduoduo.goods.util.c.a.a(this.l, com.xunmeng.android_ui.a.a.j, "58903", color, color, false, "GoodsDetail.GoodsGalleryCouponView");
        }
        this.j.setTextColor(b);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int m = com.xunmeng.pinduoduo.aop_defensor.l.m(prefixTxt);
        spannableStringBuilder.append((CharSequence) prefixTxt).append((CharSequence) " ").setSpan(E(b), m, m + 1, 33);
        spannableStringBuilder.append((CharSequence) txt);
        int displayWidth = getDisplayWidth() - i;
        if (com.xunmeng.pinduoduo.goods.util.j.aW() && A(priceTag)) {
            AdaptiveTagView adaptiveTagView = this.k;
            if (adaptiveTagView != null) {
                adaptiveTagView.setText(spannableStringBuilder);
            }
            g = C(priceTag, i);
        } else {
            com.xunmeng.pinduoduo.goods.util.ay.t(this.j, spannableStringBuilder);
            int b2 = com.xunmeng.pinduoduo.goods.util.ay.b(this.l);
            int s = com.xunmeng.pinduoduo.goods.util.ay.s(this.j);
            int i2 = (com.xunmeng.pinduoduo.goods.utils.a.aG - com.xunmeng.pinduoduo.goods.utils.a.d) - b2;
            displayWidth = (displayWidth - b2) - s;
            int priceTextViewWidthWithMarginLeft = displayWidth - getPriceTextViewWidthWithMarginLeft();
            if (com.xunmeng.pinduoduo.goods.util.ay.d(this.j) > priceTextViewWidthWithMarginLeft && D()) {
                this.j.setVisibility(8);
                return com.xunmeng.pinduoduo.goods.utils.a.k;
            }
            com.xunmeng.pinduoduo.goods.utils.b.A(this.j, Math.max(i2, priceTextViewWidthWithMarginLeft));
            g = com.xunmeng.pinduoduo.goods.util.ay.g(this.j);
        }
        return displayWidth - g;
    }

    private int C(BrowsePriceResponse.PriceTag priceTag, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{priceTag, new Integer(i)}, this, f16243a, false, 8407);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        this.j.setVisibility(8);
        this.l.setVisibility(8);
        AdaptiveTagView adaptiveTagView = this.k;
        if (adaptiveTagView != null) {
            adaptiveTagView.setVisibility(0);
        }
        if (!TextUtils.isEmpty(priceTag.getClickUrl())) {
            this.k.setOnClickListener(this);
        }
        this.k.setTextColor(com.xunmeng.pinduoduo.util.r.b(com.xunmeng.pinduoduo.goods.util.ay.v(priceTag.getColor()), -1));
        int b = com.xunmeng.pinduoduo.util.r.b(com.xunmeng.pinduoduo.goods.util.ay.v(priceTag.getBgColor()), -65536);
        if (priceTag.isChatBubbleStyle()) {
            this.k.f(R.drawable.pdd_res_0x7f070541, R.drawable.pdd_res_0x7f070542);
            this.k.a(com.xunmeng.pinduoduo.goods.utils.a.e, com.xunmeng.pinduoduo.goods.utils.a.d);
        } else {
            this.k.d(b, com.xunmeng.pinduoduo.goods.utils.a.o);
        }
        if (!priceTag.isHiddenArrow()) {
            this.k.setArrowVisibility(0);
            if (priceTag.isChatBubbleStyle()) {
                this.k.b(0, com.xunmeng.pinduoduo.goods.utils.a.d);
            }
        }
        int displayWidth = (getDisplayWidth() - i) - com.xunmeng.pinduoduo.goods.util.ay.s(this.k);
        if (com.xunmeng.pinduoduo.goods.utils.a.I + com.xunmeng.pinduoduo.goods.util.ay.g(this.k) > displayWidth && priceTag.getFirstTxt() != null && priceTag.getPrefixTxt() == null) {
            this.k.setText(priceTag.getFirstTxt());
        }
        if (this.k.getDisplayWidth() > displayWidth && this.q != null && D()) {
            this.k.setVisibility(8);
            return com.xunmeng.pinduoduo.goods.utils.a.k;
        }
        this.k.setMaxWidth(Math.max(displayWidth, com.xunmeng.pinduoduo.goods.utils.a.aG));
        return com.xunmeng.pinduoduo.goods.utils.a.q + com.xunmeng.pinduoduo.goods.util.ay.g(this.k);
    }

    private boolean D() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16243a, false, 8410);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        BrowsePriceResponse browsePriceResponse = this.q;
        return browsePriceResponse != null && browsePriceResponse.getPriceTagHiddenEnable() == 1;
    }

    private com.xunmeng.pinduoduo.goods.v.d E(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f16243a, false, 8411);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.v.d) c.b;
        }
        com.xunmeng.pinduoduo.goods.v.d dVar = this.v;
        if (dVar == null) {
            int i2 = com.xunmeng.pinduoduo.goods.utils.a.c;
            int i3 = com.xunmeng.pinduoduo.goods.utils.a.g;
            dVar = new com.xunmeng.pinduoduo.goods.v.d(i3, i3, i2, com.xunmeng.pinduoduo.goods.utils.a.l, i, i);
            this.v = dVar;
        }
        dVar.a(i, i);
        return dVar;
    }

    private String F(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f16243a, false, 8413);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        char[] p = com.xunmeng.pinduoduo.aop_defensor.l.p(str);
        for (int i = 0; i < p.length; i++) {
            if (Character.isDigit(com.xunmeng.pinduoduo.aop_defensor.l.f(p, i))) {
                return com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, i + 1);
            }
        }
        return null;
    }

    private void G() {
        boolean z = false;
        if (!com.android.efix.d.c(new Object[0], this, f16243a, false, 8430).f1422a && this.q != null && com.xunmeng.pinduoduo.goods.util.j.S()) {
            boolean z2 = !TextUtils.isEmpty(this.q.getLinePrice());
            BrowsePriceResponse.PriceTag priceTag = this.q.getPriceTag();
            if (priceTag != null && !TextUtils.isEmpty(priceTag.getTxt())) {
                z = true;
            }
            boolean isValid = BrowsePriceResponse.AfterCoupon.isValid(this.q.getAfterCoupon());
            if (z2) {
                if (z || isValid) {
                    com.xunmeng.pinduoduo.goods.m.a.c.a(54300, "delete is invalid", "checkDeletePriceValid(), haveDeletePrice = true, priceTagValid = " + z + ", afterCouponIsValid = " + isValid + "tag = GoodsDetail.GoodsGalleryCouponView");
                    this.i.setVisibility(8);
                }
            }
        }
    }

    private int getDeleteLineTextViewWidthWidthMarginLeft() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16243a, false, 8422);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.goods.util.ay.d(this.i);
    }

    private int getDisplayWidth() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16243a, false, 8387);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.s == 0) {
            this.s = ScreenUtil.getDisplayWidth(this.r);
        }
        return this.s;
    }

    private int getGroupAndCouponWidth() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16243a, false, 8423);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int i = this.n.getVisibility() == 0 ? 0 + com.xunmeng.android_ui.a.a.n + this.n.getLayoutParams().width : 0;
        if (this.o.getVisibility() == 0) {
            i += com.xunmeng.android_ui.a.a.n + this.o.getLayoutParams().width;
        }
        if (this.n.getVisibility() == 0 || this.o.getVisibility() == 0) {
            return i + com.xunmeng.android_ui.a.a.n;
        }
        return i;
    }

    private int getPrefixPriceWidthWithMarginLeft() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16243a, false, 8416);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.goods.util.ay.e(this.e);
    }

    private int getPriceSuffixTextViewWidthWithMarginLeft() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16243a, false, 8420);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.goods.util.ay.d(this.h);
    }

    private int getPriceTextViewWidthWithMarginLeft() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16243a, false, 8418);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.goods.util.ay.e(this.g);
    }

    private int getRmbTextViewWidthWidthMarginLeft() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16243a, false, 8417);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.goods.util.ay.d(this.f);
    }

    private void w(Context context, AttributeSet attributeSet) {
        if (com.android.efix.d.c(new Object[]{context, attributeSet}, this, f16243a, false, 8378).f1422a) {
            return;
        }
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0764, this);
        this.r = context;
        this.d = inflate.findViewById(R.id.pdd_res_0x7f09046f);
        this.e = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091c27);
        this.f = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091c29);
        this.g = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091c26);
        this.i = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091c25);
        this.h = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091c2a);
        this.j = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091c28);
        this.l = (FrameLayout) inflate.findViewById(R.id.pdd_res_0x7f09078c);
        this.m = inflate.findViewById(R.id.pdd_res_0x7f091d11);
        this.n = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091b64);
        this.o = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091a07);
        this.k = (AdaptiveTagView) inflate.findViewById(R.id.pdd_res_0x7f090775);
        this.n.setOnClickListener(this);
        this.o.setOnClickListener(this);
    }

    private void x() {
        if (com.android.efix.d.c(new Object[0], this, f16243a, false, 8381).f1422a) {
            return;
        }
        int c = com.xunmeng.pinduoduo.goods.util.ay.c(this.e);
        int c2 = com.xunmeng.pinduoduo.goods.util.ay.c(this.f);
        int c3 = com.xunmeng.pinduoduo.goods.util.ay.c(this.g);
        int c4 = com.xunmeng.pinduoduo.goods.util.ay.c(this.h);
        int c5 = com.xunmeng.pinduoduo.goods.util.ay.c(this.i);
        AdaptiveTagView adaptiveTagView = this.k;
        int displayTotalWidth = adaptiveTagView != null ? adaptiveTagView.getDisplayTotalWidth() : 0;
        int i = c + c2 + c3 + c4 + c5 + displayTotalWidth;
        int c6 = com.xunmeng.pinduoduo.goods.util.ay.c(this.o);
        int c7 = com.xunmeng.pinduoduo.goods.util.ay.c(this.n);
        int i2 = c6 + c7 + com.xunmeng.pinduoduo.goods.utils.a.o;
        if (Build.VERSION.SDK_INT >= 17) {
            int fullScreenWidth = ScreenUtil.getFullScreenWidth(com.xunmeng.pinduoduo.goods.util.n.c(this.r));
            if (i + i2 > fullScreenWidth - com.xunmeng.pinduoduo.goods.utils.a.k) {
                com.xunmeng.pinduoduo.goods.utils.b.j(this.n, 8);
                i -= c7;
                com.xunmeng.pinduoduo.goods.util.ay.B((((fullScreenWidth - com.xunmeng.pinduoduo.goods.utils.a.k) - i) - i2) - c3, this.g, 28, 15);
            }
            if (i + i2 > fullScreenWidth - com.xunmeng.pinduoduo.goods.utils.a.k) {
                com.xunmeng.pinduoduo.goods.utils.b.j(this.k, 8);
                com.xunmeng.pinduoduo.goods.util.ay.B((((fullScreenWidth - com.xunmeng.pinduoduo.goods.utils.a.k) - (i - displayTotalWidth)) - i2) - c3, this.g, 28, 15);
            }
        }
        this.p = true;
    }

    private void y() {
        if (com.android.efix.d.c(new Object[0], this, f16243a, false, 8382).f1422a) {
            return;
        }
        BrowsePriceResponse browsePriceResponse = this.q;
        if (browsePriceResponse != null && this.r != null) {
            String color = browsePriceResponse.getColor();
            com.xunmeng.pinduoduo.goods.util.ay.u(this.e, color, -1);
            com.xunmeng.pinduoduo.goods.util.ay.u(this.f, color, -1);
            com.xunmeng.pinduoduo.goods.util.ay.u(this.g, color, -1);
            com.xunmeng.pinduoduo.goods.util.ay.u(this.h, color, -1);
            List<BasePriceSection.AfterCouponTagRich> prefixRichList = browsePriceResponse.getPrefixRichList();
            CollectionUtils.removeNull(prefixRichList);
            boolean z = true;
            if (!prefixRichList.isEmpty()) {
                this.e.setVisibility(0);
                this.f.setVisibility(8);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, BasePriceSection.AfterCouponTagRich.getTagContentRich(prefixRichList, 0));
            } else {
                String str = null;
                if (!TextUtils.isEmpty(browsePriceResponse.getPrice())) {
                    str = "¥";
                }
                this.f.setTextSize(1, 16.0f);
                this.e.setTextSize(1, 15.0f);
                com.xunmeng.pinduoduo.goods.util.ay.t(this.f, str);
                com.xunmeng.pinduoduo.goods.util.ay.t(this.e, browsePriceResponse.getPrefix());
            }
            List<BasePriceSection.AfterCouponTagRich> priceRichList = browsePriceResponse.getPriceRichList();
            CollectionUtils.removeNull(priceRichList);
            if (!priceRichList.isEmpty()) {
                this.g.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, BasePriceSection.AfterCouponTagRich.getTagContentRich(priceRichList, 0));
            } else {
                this.g.setTextSize(1, 28.0f);
                com.xunmeng.pinduoduo.goods.util.ay.t(this.g, browsePriceResponse.getPrice());
            }
            com.xunmeng.pinduoduo.goods.util.ay.t(this.h, browsePriceResponse.getSuffix());
            com.xunmeng.pinduoduo.goods.util.ay.u(this.i, browsePriceResponse.getDescColor(), -1);
            com.xunmeng.pinduoduo.goods.util.ay.t(this.i, browsePriceResponse.getLinePrice());
            this.i.getPaint().setFlags(17);
            if (!TextUtils.isEmpty(browsePriceResponse.getOpenGroupTxt())) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.o, browsePriceResponse.getOpenGroupTxt());
                this.o.setVisibility(0);
            } else {
                this.o.setVisibility(8);
            }
            if (!TextUtils.isEmpty(browsePriceResponse.getPromotionTxt())) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.n, browsePriceResponse.getPromotionTxt());
                this.n.setVisibility(0);
            } else {
                this.n.setVisibility(8);
            }
            BrowsePriceResponse.PriceTag priceTag = browsePriceResponse.getPriceTag();
            z = (priceTag == null || TextUtils.isEmpty(priceTag.getTxt())) ? false : false;
            int displayWidth = getDisplayWidth();
            int priceTextViewWidthWithMarginLeft = getPriceTextViewWidthWithMarginLeft();
            int prefixPriceWidthWithMarginLeft = getPrefixPriceWidthWithMarginLeft() + getRmbTextViewWidthWidthMarginLeft() + getPriceSuffixTextViewWidthWithMarginLeft();
            a aVar = this.t;
            int H = prefixPriceWidthWithMarginLeft + (aVar != null ? aVar.H() : 0) + getGroupAndCouponWidth();
            int i = displayWidth - H;
            if (i < getDeleteLineTextViewWidthWidthMarginLeft()) {
                this.i.setVisibility(8);
            }
            if (z) {
                i = z(H);
            }
            if (i < priceTextViewWidthWithMarginLeft && i > 0 && i - com.xunmeng.pinduoduo.goods.util.ay.s(this.g) > 0) {
                if (this.g.getText() != null) {
                    TextView textView = this.g;
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView, textView.getText().toString());
                }
                com.xunmeng.pinduoduo.goods.util.ay.B(i, this.g, 28, 15);
            }
            G();
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073FH", "0");
    }

    private int z(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f16243a, false, 8389);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        BrowsePriceResponse browsePriceResponse = this.q;
        if (browsePriceResponse == null) {
            return 0;
        }
        BrowsePriceResponse.PriceTag priceTag = browsePriceResponse.getPriceTag();
        if (priceTag != null && !TextUtils.isEmpty(priceTag.getTxt())) {
            int B = B(priceTag, i);
            if (B > 0) {
                return B;
            }
            if (A(priceTag)) {
                AdaptiveTagView adaptiveTagView = this.k;
                if (adaptiveTagView != null) {
                    adaptiveTagView.setText(priceTag.getTxt());
                }
                return (getDisplayWidth() - i) - C(priceTag, i);
            }
            if (!TextUtils.isEmpty(priceTag.getClickUrl())) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.m, 0);
                this.m.setOnClickListener(this);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.m, 8);
            }
            String color = priceTag.getColor();
            com.xunmeng.pinduoduo.goods.util.ay.u(this.j, color, -1);
            com.xunmeng.pinduoduo.goods.util.ay.t(this.j, priceTag.getTxt());
            if (priceTag.isHiddenArrow()) {
                com.xunmeng.pinduoduo.goods.util.ay.o(this.j, com.xunmeng.pinduoduo.goods.utils.a.i);
                com.xunmeng.pinduoduo.goods.utils.b.j(this.l, 8);
            } else {
                com.xunmeng.pinduoduo.goods.util.ay.o(this.j, com.xunmeng.pinduoduo.goods.utils.a.k);
                com.xunmeng.pinduoduo.goods.util.c.a.a(this.l, com.xunmeng.android_ui.a.a.j, "58903", color, color, false, "GoodsDetail.GoodsGalleryCouponView");
            }
            int displayWidth = getDisplayWidth() - i;
            int priceTextViewWidthWithMarginLeft = ((displayWidth - getPriceTextViewWidthWithMarginLeft()) - com.xunmeng.pinduoduo.goods.util.ay.b(this.l)) - com.xunmeng.pinduoduo.goods.util.ay.s(this.j);
            int y = com.xunmeng.pinduoduo.goods.util.ay.y(this.j, true);
            if (y > priceTextViewWidthWithMarginLeft && D()) {
                this.j.setVisibility(8);
                return displayWidth + com.xunmeng.pinduoduo.goods.utils.a.k;
            }
            if (priceTextViewWidthWithMarginLeft < y) {
                String charSequence = TextUtils.ellipsize(priceTag.getTxt(), this.j.getPaint(), priceTextViewWidthWithMarginLeft, TextUtils.TruncateAt.END).toString();
                if (TextUtils.isEmpty(F(charSequence))) {
                    String F = F(priceTag.getTxt());
                    if (!TextUtils.isEmpty(F)) {
                        charSequence = F + ImString.getString((int) R.string.goods_detail_text_view_ellipsize_end);
                    } else {
                        Logger.logE("GoodsDetail.GoodsGalleryCouponView", "processPreAfterCoupon, data not has num, processString = " + charSequence, "0");
                    }
                }
                if (com.xunmeng.pinduoduo.aop_defensor.l.m(charSequence) > 0) {
                    com.xunmeng.pinduoduo.goods.util.ay.t(this.j, charSequence);
                }
                y = com.xunmeng.pinduoduo.goods.util.ay.y(this.j, true);
            }
            ViewGroup.LayoutParams layoutParams = this.j.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = y;
                this.j.setLayoutParams(layoutParams);
            }
            return (((displayWidth - com.xunmeng.pinduoduo.goods.util.ay.b(this.l)) - com.xunmeng.pinduoduo.goods.util.ay.s(this.j)) - y) - com.xunmeng.pinduoduo.goods.utils.a.k;
        }
        this.j.setVisibility(8);
        this.l.setVisibility(8);
        AdaptiveTagView adaptiveTagView2 = this.k;
        if (adaptiveTagView2 != null) {
            adaptiveTagView2.setVisibility(8);
        }
        return (getDisplayWidth() - i) - com.xunmeng.pinduoduo.goods.utils.a.k;
    }

    public void b(BrowsePriceResponse browsePriceResponse) {
        if (com.android.efix.d.c(new Object[]{browsePriceResponse}, this, f16243a, false, 8379).f1422a) {
            return;
        }
        this.q = browsePriceResponse;
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.d, 0);
        y();
        if (com.xunmeng.pinduoduo.goods.util.j.bV() && !this.p) {
            x();
        }
    }

    public void c(Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{map}, this, f16243a, false, 8432).f1422a || this.u || getVisibility() == 8) {
            return;
        }
        this.u = true;
        if (this.o.getVisibility() == 0) {
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.r).b(40521).g(map).o().p();
        }
        if (this.n.getVisibility() == 0) {
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.r).b(249650).g(map).o().p();
        }
        if (this.m.getVisibility() == 0) {
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.r).b(5456910).g(map).o().p();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f16243a, false, 8425).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073G4", "0");
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        if (view != this.m && view != this.k) {
            if (view == this.o) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073GD", "0");
                a aVar = this.t;
                if (aVar != null) {
                    aVar.J();
                }
            } else if (view == this.n) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073GQ", "0");
                a aVar2 = this.t;
                if (aVar2 != null) {
                    aVar2.I();
                }
            }
        } else if (this.q == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Gf", "0");
            com.xunmeng.pinduoduo.goods.m.a.c.b(view.getContext(), 50000, "GoodsDetail.GoodsGalleryCouponView#click", "mPriceTagClickView, mUnifyPriceResponse is null");
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Gg", "0");
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.r).b(5456910).n().p();
            BrowsePriceResponse.PriceTag priceTag = this.q.getPriceTag();
            if (priceTag != null && !TextUtils.isEmpty(priceTag.getClickUrl())) {
                com.xunmeng.pinduoduo.goods.util.q.n(null, priceTag.getClickUrl(), null, com.xunmeng.pinduoduo.goods.util.n.c(this.r), null, false);
                return;
            }
            Logger.logE("GoodsDetail.GoodsGalleryCouponView", "click, priceTag = " + priceTag, "0");
            Context context = view.getContext();
            com.xunmeng.pinduoduo.goods.m.a.c.b(context, 50000, "GoodsDetail.GoodsGalleryCouponView#click", "priceTag = " + priceTag);
        }
    }

    public GoodsGalleryCouponView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.p = false;
        w(context, attributeSet);
    }

    public GoodsGalleryCouponView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.p = false;
        w(context, attributeSet);
    }

    public void setCallback(a aVar) {
        this.t = aVar;
    }
}
