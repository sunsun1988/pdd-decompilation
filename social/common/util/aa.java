package com.xunmeng.pinduoduo.social.common.util;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.social.common.entity.Moment;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class aa {
    private static final boolean n = ci.aV();
    private static final boolean o = y.C();

    public static CharSequence c(String str, int i) {
        return d(str, true, i);
    }

    public static CharSequence e(Moment.Goods goods) {
        return f(goods, true);
    }

    public static CharSequence g(Moment.Goods goods, int i, int i2, int i3) {
        return i(goods, true, i, i2, i3, -1);
    }

    public static CharSequence h(Moment.Goods goods, boolean z, int i, int i2, int i3) {
        return i(goods, z, i, i2, i3, -1);
    }

    public static CharSequence i(Moment.Goods goods, boolean z, int i, int i2, int i3, int i4) {
        return j(goods, z, true, i, i2, i3, i4);
    }

    public static CharSequence k(Moment.Goods goods) {
        return l(goods, true);
    }

    public static boolean a() {
        if (n && o) {
            return true;
        }
        return false;
    }

    public static CharSequence b(String str) {
        return c(str, 12);
    }

    public static CharSequence d(String str, boolean z, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "¥");
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(i, true), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("¥"), spannableStringBuilder.length(), 33);
        if (z) {
            spannableStringBuilder.append((CharSequence) "#");
            spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(2.0f)), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }

    public static CharSequence f(Moment.Goods goods, boolean z) {
        return h(goods, z, 12, 13, 13);
    }

    public static CharSequence j(Moment.Goods goods, boolean z, boolean z2, int i, int i2, int i3, int i4) {
        boolean z3;
        String str;
        if (goods == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Long couponPromoPrice = goods.getCouponPromoPrice();
        if (couponPromoPrice != null && com.xunmeng.pinduoduo.aop_defensor.p.c(couponPromoPrice) > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        String priceTip = goods.getPriceTip();
        if (z) {
            if (z3) {
                spannableStringBuilder.append((CharSequence) "券后");
                spannableStringBuilder.setSpan(new AbsoluteSizeSpan(i2, true), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("券后"), spannableStringBuilder.length(), 33);
                spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.e(0, ScreenUtil.dip2px(i4)), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("券后"), spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "#");
                spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(2.0f)), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), spannableStringBuilder.length(), 33);
            } else if (priceTip != null && !TextUtils.isEmpty(priceTip)) {
                spannableStringBuilder.append((CharSequence) priceTip);
                spannableStringBuilder.setSpan(new AbsoluteSizeSpan(i2, true), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(priceTip), spannableStringBuilder.length(), 33);
                spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.e(0, ScreenUtil.dip2px(i4)), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(priceTip), spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "#");
                spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(2.0f)), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), spannableStringBuilder.length(), 33);
            }
        }
        spannableStringBuilder.append((CharSequence) "¥");
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(i, true), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("¥"), spannableStringBuilder.length(), 33);
        if (z2) {
            spannableStringBuilder.append((CharSequence) "#");
            spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(2.0f)), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), spannableStringBuilder.length(), 33);
        }
        if (goods.getPriceStyle() != 0 && goods.getMinPrice() < goods.getMaxPrice()) {
            if (z3) {
                str = SourceReFormat.regularFormatPrice(com.xunmeng.pinduoduo.aop_defensor.p.c(couponPromoPrice));
            } else {
                str = SourceReFormat.regularFormatPrice(goods.getMinPrice()) + "-" + SourceReFormat.regularFormatPrice(goods.getMaxPrice());
            }
            if (TextUtils.isEmpty(str)) {
                q(spannableStringBuilder, i3, i4);
            } else if (!str.contains("-")) {
                spannableStringBuilder.append((CharSequence) str);
                if (z3) {
                    q(spannableStringBuilder, i3, i4);
                }
            } else {
                int indexOf = str.indexOf("-");
                if (indexOf >= 0) {
                    str = com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, indexOf);
                }
                spannableStringBuilder.append((CharSequence) str);
                q(spannableStringBuilder, i3, i4);
            }
        } else {
            spannableStringBuilder.append((CharSequence) SourceReFormat.regularFormatPrice(z3 ? com.xunmeng.pinduoduo.aop_defensor.p.c(couponPromoPrice) : goods.getMinPrice()));
        }
        return spannableStringBuilder;
    }

    public static CharSequence l(Moment.Goods goods, boolean z) {
        return m(goods, z, 12, 13, 13, 15);
    }

    public static CharSequence m(Moment.Goods goods, boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        long minPrice;
        String str;
        if (goods == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Long couponPromoPrice = goods.getCouponPromoPrice();
        if (couponPromoPrice != null && com.xunmeng.pinduoduo.aop_defensor.p.c(couponPromoPrice) > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        String priceTip = goods.getPriceTip();
        if (z) {
            if (z2) {
                spannableStringBuilder.append((CharSequence) "券后");
                spannableStringBuilder.setSpan(new AbsoluteSizeSpan(i2, true), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("券后"), spannableStringBuilder.length(), 33);
                spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.e(0, ScreenUtil.dip2px(-1.0f)), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("券后"), spannableStringBuilder.length(), 33);
            } else if (priceTip != null && !TextUtils.isEmpty(priceTip)) {
                spannableStringBuilder.append((CharSequence) priceTip);
                spannableStringBuilder.setSpan(new AbsoluteSizeSpan(i2, true), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(priceTip), spannableStringBuilder.length(), 33);
                spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.e(0, ScreenUtil.dip2px(-1.0f)), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(priceTip), spannableStringBuilder.length(), 33);
            }
        }
        spannableStringBuilder.append((CharSequence) "#");
        spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(2.0f)), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "¥");
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(i, true), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("¥"), spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "#");
        spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(2.0f)), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), spannableStringBuilder.length(), 33);
        if (goods.getPriceStyle() != 0 && goods.getMinPrice() < goods.getMaxPrice()) {
            if (z2) {
                str = SourceReFormat.regularFormatPrice(com.xunmeng.pinduoduo.aop_defensor.p.c(couponPromoPrice));
            } else {
                str = SourceReFormat.regularFormatPrice(goods.getMinPrice()) + "-" + SourceReFormat.regularFormatPrice(goods.getMaxPrice());
            }
            if (TextUtils.isEmpty(str)) {
                q(spannableStringBuilder, i3, -1);
            } else if (!str.contains("-")) {
                p(spannableStringBuilder, str, i4);
                if (z2) {
                    q(spannableStringBuilder, i3, -1);
                }
            } else {
                int indexOf = str.indexOf("-");
                if (indexOf >= 0) {
                    str = com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, indexOf);
                }
                p(spannableStringBuilder, str, i4);
                q(spannableStringBuilder, i3, -1);
            }
        } else {
            if (z2) {
                minPrice = com.xunmeng.pinduoduo.aop_defensor.p.c(couponPromoPrice);
            } else {
                minPrice = goods.getMinPrice();
            }
            p(spannableStringBuilder, SourceReFormat.regularFormatPrice(minPrice), i4);
        }
        return spannableStringBuilder;
    }

    private static void p(SpannableStringBuilder spannableStringBuilder, String str, int i) {
        CharSequence[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(str, "\\.");
        if (k.length > 1) {
            spannableStringBuilder.append(k[0]).append(".");
            String str2 = k[1];
            spannableStringBuilder.append((CharSequence) str2);
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(i, true), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(str2), spannableStringBuilder.length(), 33);
            return;
        }
        spannableStringBuilder.append((CharSequence) str);
    }

    private static void q(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        if (!a()) {
            spannableStringBuilder.append("起");
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(i, true), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("起"), spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.e(ScreenUtil.dip2px(2.0f), ScreenUtil.dip2px(i2)), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("起"), spannableStringBuilder.length(), 33);
        }
    }
}
