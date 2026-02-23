package com.xunmeng.pinduoduo.social.topic.b;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.social.common.entity.Moment;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ak {
    public static CharSequence b(Moment.Goods goods) {
        return c(goods, true);
    }

    public static CharSequence a(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "¥");
        spannableStringBuilder.append((CharSequence) "#");
        spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(2.0f)), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }

    public static CharSequence c(Moment.Goods goods, boolean z) {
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
        if (z2 && z) {
            spannableStringBuilder.append((CharSequence) "券后");
            spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.e(ScreenUtil.dip2px(2.0f), ScreenUtil.dip2px(-1.0f)), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("券后"), spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) "#");
        spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(2.0f)), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "¥");
        spannableStringBuilder.append((CharSequence) "#");
        spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(2.0f)), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), spannableStringBuilder.length(), 33);
        if (goods.getPriceStyle() != 0 && goods.getMinPrice() < goods.getMaxPrice()) {
            if (z2) {
                str = SourceReFormat.regularFormatPrice(com.xunmeng.pinduoduo.aop_defensor.p.c(couponPromoPrice));
            } else {
                str = SourceReFormat.regularFormatPrice(goods.getMinPrice()) + "-" + SourceReFormat.regularFormatPrice(goods.getMaxPrice());
            }
            if (TextUtils.isEmpty(str)) {
                spannableStringBuilder.append((CharSequence) "起");
                spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.e(ScreenUtil.dip2px(2.0f), ScreenUtil.dip2px(-1.0f)), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("起"), spannableStringBuilder.length(), 33);
            } else if (!str.contains("-")) {
                spannableStringBuilder.append((CharSequence) str);
                if (z2) {
                    spannableStringBuilder.append((CharSequence) "起");
                    spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.e(ScreenUtil.dip2px(2.0f), ScreenUtil.dip2px(-1.0f)), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("起"), spannableStringBuilder.length(), 33);
                }
            } else {
                int indexOf = str.indexOf("-");
                if (indexOf >= 0) {
                    str = com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, indexOf);
                }
                spannableStringBuilder.append((CharSequence) str);
                spannableStringBuilder.append((CharSequence) "起");
                spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.e(ScreenUtil.dip2px(2.0f), ScreenUtil.dip2px(-1.0f)), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("起"), spannableStringBuilder.length(), 33);
            }
        } else {
            if (z2) {
                minPrice = com.xunmeng.pinduoduo.aop_defensor.p.c(couponPromoPrice);
            } else {
                minPrice = goods.getMinPrice();
            }
            spannableStringBuilder.append((CharSequence) SourceReFormat.regularFormatPrice(minPrice));
        }
        return spannableStringBuilder;
    }
}
