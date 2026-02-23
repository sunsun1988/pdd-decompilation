package com.xunmeng.pinduoduo.social.common.view;

import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleFrameLayout;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.util.by;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.social.common.view.a.a;
import com.xunmeng.pinduoduo.social.common.view.a.b;
import com.xunmeng.pinduoduo.timeline.extension.utils.ExtensionMeasureUtils;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallUpdateBriefView extends FlexibleFrameLayout {
    private static final boolean b = ci.aW();
    private RelativeLayout c;
    private TextView d;
    private TextView e;

    public MallUpdateBriefView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(List<Moment.Goods> list, int i) {
        float measureTextWidth;
        CharSequence i2;
        Moment.Goods goods = (Moment.Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
        if (1 == u) {
            this.c.setPadding(ScreenUtil.dip2px(8.0f), 0, ScreenUtil.dip2px(8.0f), 0);
            TextView textView = this.e;
            textView.setTextColor(ContextCompat.getColor(textView.getContext(), R.color.pdd_res_0x7f060226));
            if (com.xunmeng.pinduoduo.social.common.view.a.a.b(null)) {
                if (goods.getCacheGoodsPriceSpan() != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, goods.getCacheGoodsPriceSpan());
                    TextPaint textPaint = new TextPaint();
                    textPaint.setTextSize(ScreenUtil.dip2px(12.0f));
                    measureTextWidth = ExtensionMeasureUtils.measureTextWidth(textPaint, goods.getCacheGoodsPriceSpan().toString());
                } else {
                    CharSequence f = a.C0882a.k().l(goods).o(i).n(this.e.getContext()).s(false).r(true).p(true).t(false).u(-1).m(b.a.h().i(14).n(11).o(12).m(12).k(11).l(14).p()).v().f();
                    goods.setCacheGoodsPriceSpan(f);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, f);
                    TextPaint textPaint2 = new TextPaint();
                    textPaint2.setTextSize(ScreenUtil.dip2px(12.0f));
                    measureTextWidth = ExtensionMeasureUtils.measureTextWidth(textPaint2, f.toString());
                }
            } else {
                String goodsReservation = goods.getGoodsReservation();
                boolean isEmpty = TextUtils.isEmpty(goodsReservation);
                if (b) {
                    if (!isEmpty) {
                        i2 = com.xunmeng.pinduoduo.social.common.util.aa.d(goodsReservation, false, 14);
                    } else {
                        i2 = com.xunmeng.pinduoduo.social.common.util.aa.j(goods, true, false, 11, 12, 12, -1);
                    }
                } else if (!isEmpty) {
                    i2 = h(goodsReservation);
                } else {
                    i2 = i(goods);
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, i2);
                TextPaint textPaint3 = new TextPaint();
                textPaint3.setTextSize(ScreenUtil.dip2px(12.0f));
                measureTextWidth = ExtensionMeasureUtils.measureTextWidth(textPaint3, i2.toString());
            }
        } else {
            this.c.setPadding(ScreenUtil.dip2px(8.0f), 0, ScreenUtil.dip2px(5.0f), 0);
            int color = ContextCompat.getColor(this.e.getContext(), R.color.pdd_res_0x7f060210);
            this.e.setTextColor(color);
            String string = ImString.getString(R.string.app_social_common_mall_update_goods_brief, Integer.valueOf(u));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) string);
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(14, true), 0, com.xunmeng.pinduoduo.aop_defensor.l.m(string), 17);
            com.xunmeng.pinduoduo.app_base_ui.widget.f s = com.xunmeng.pinduoduo.app_base_ui.widget.f.a().p().m(color).o(ScreenUtil.dip2px(10.0f)).n(by.a(getContext())).q().r().s(ImString.get(R.string.app_social_common_mood_right_arrow), 0);
            int dip2px = ScreenUtil.dip2px(1.0f);
            int dip2px2 = ScreenUtil.dip2px(10.0f);
            s.setBounds(0, 0, dip2px2, dip2px2);
            com.xunmeng.pinduoduo.rich.span.f fVar = new com.xunmeng.pinduoduo.rich.span.f(s);
            fVar.a(0, dip2px);
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) ".");
            spannableStringBuilder.setSpan(fVar, length, spannableStringBuilder.length(), 33);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, spannableStringBuilder);
            TextPaint textPaint4 = new TextPaint();
            textPaint4.setTextSize(ScreenUtil.dip2px(13.0f));
            measureTextWidth = ExtensionMeasureUtils.measureTextWidth(textPaint4, string) + ScreenUtil.dip2px(10.0f);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, ExtensionMeasureUtils.ellipsizeWithPointer(this.d.getPaint(), (int) ((i - ScreenUtil.dip2px(56.0f)) - measureTextWidth), goods.getGoodsName(), false, false));
    }

    private CharSequence h(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "¥");
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(14, true), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("¥"), spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }

    private CharSequence i(Moment.Goods goods) {
        boolean z;
        long minPrice;
        String str;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Long couponPromoPrice = goods.getCouponPromoPrice();
        if (couponPromoPrice != null && com.xunmeng.pinduoduo.aop_defensor.p.c(couponPromoPrice) > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            spannableStringBuilder.append("券后");
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(12, true), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("券后"), spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.e(0, ScreenUtil.dip2px(-1.0f)), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("券后"), spannableStringBuilder.length(), 33);
            spannableStringBuilder.append(".");
            spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(2.0f)), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("."), spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.append("¥");
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(11, true), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("¥"), spannableStringBuilder.length(), 33);
        if (goods.getPriceStyle() != 0 && goods.getMinPrice() < goods.getMaxPrice()) {
            if (z) {
                str = SourceReFormat.regularFormatPrice(com.xunmeng.pinduoduo.aop_defensor.p.c(couponPromoPrice));
            } else {
                str = SourceReFormat.regularFormatPrice(goods.getMinPrice()) + "-" + SourceReFormat.regularFormatPrice(goods.getMaxPrice());
            }
            if (TextUtils.isEmpty(str)) {
                j(spannableStringBuilder);
            } else if (!str.contains("-")) {
                spannableStringBuilder.append((CharSequence) str);
                if (z) {
                    j(spannableStringBuilder);
                }
            } else {
                int indexOf = str.indexOf("-");
                if (indexOf >= 0) {
                    str = com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, indexOf);
                }
                spannableStringBuilder.append((CharSequence) str);
                j(spannableStringBuilder);
            }
        } else {
            if (z) {
                minPrice = com.xunmeng.pinduoduo.aop_defensor.p.c(couponPromoPrice);
            } else {
                minPrice = goods.getMinPrice();
            }
            CharSequence regularFormatPrice = SourceReFormat.regularFormatPrice(minPrice);
            if (!TextUtils.isEmpty(regularFormatPrice)) {
                spannableStringBuilder.append(regularFormatPrice);
            }
        }
        return spannableStringBuilder;
    }

    public MallUpdateBriefView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        f(context);
    }

    private void f(Context context) {
        g(LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0582, this));
    }

    private void g(View view) {
        this.c = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f0913aa);
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f091715);
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f091708);
    }

    private void j(SpannableStringBuilder spannableStringBuilder) {
        if (!com.xunmeng.pinduoduo.social.common.util.aa.a()) {
            spannableStringBuilder.append("起");
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(12, true), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("起"), spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.e(ScreenUtil.dip2px(2.0f), ScreenUtil.dip2px(-1.0f)), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("起"), spannableStringBuilder.length(), 33);
        }
    }
}
