package com.xunmeng.pinduoduo.social.new_moments.a;

import android.text.TextPaint;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.util.bx;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class e extends a {
    public static final int f = ScreenUtil.dip2px(16.0f);
    public float g;
    public int j;
    public int k;
    public int l;
    private final boolean p = com.xunmeng.pinduoduo.social.common.util.y.C();

    public abstract float n();

    public abstract int o(Moment moment);

    @Override // com.xunmeng.pinduoduo.social.new_moments.a.ab
    public void i() {
        Moment.Goods goods;
        float f2;
        CharSequence e;
        String charSequence;
        String formatGroupSales;
        CharSequence g;
        Moment moment = this.f22316a;
        if (moment == null || (goods = moment.getGoods()) == null) {
            return;
        }
        if (this.p) {
            if (com.xunmeng.pinduoduo.social.common.view.a.a.a() && ci.be()) {
                goods.setCacheGoodsPriceSpan(com.xunmeng.pinduoduo.social.common.view.a.a.d(NewBaseApplication.getContext(), goods, o(moment)));
            } else if (goods.getPriceTextSizeEntity() == null) {
                goods.setPriceTextSizeEntity(bx.a(goods, o(moment)));
            }
        } else if (d(moment.isDescriptionAdapted())) {
        } else {
            int i = 12;
            float n = n();
            if (n <= 0.0f) {
                return;
            }
            String goodsReservation = goods.getGoodsReservation();
            boolean isEmpty = TextUtils.isEmpty(goodsReservation);
            if (!isEmpty) {
                f2 = 15.0f;
            } else {
                f2 = 18.0f;
            }
            if (!isEmpty) {
                e = com.xunmeng.pinduoduo.social.common.util.aa.b(goodsReservation);
            } else {
                e = com.xunmeng.pinduoduo.social.common.util.aa.e(goods);
            }
            if (e == null) {
                charSequence = null;
            } else {
                charSequence = e.toString();
            }
            int goodsStatus = goods.getGoodsStatus();
            if (goodsStatus != 1) {
                if (goodsStatus != 2) {
                    if (goodsStatus != 3) {
                        if (goodsStatus != 4) {
                            formatGroupSales = null;
                        } else {
                            formatGroupSales = ImString.getString((int) R.string.app_timeline_deleted);
                        }
                    } else {
                        formatGroupSales = ImString.getString((int) R.string.app_timeline_sold_out);
                    }
                } else {
                    formatGroupSales = ImString.getString((int) R.string.app_timeline_not_on_sale);
                }
            } else if (goods.getSalesTip() != null) {
                formatGroupSales = goods.getSalesTip();
            } else {
                formatGroupSales = SourceReFormat.formatGroupSales(goods.getSoldQuantity());
            }
            if (!TextUtils.isEmpty(charSequence) && !TextUtils.isEmpty(formatGroupSales)) {
                float max = Math.max(0.0f, n - m(formatGroupSales, 13.0f));
                if (max <= 0.0f) {
                    return;
                }
                int dip2px = ScreenUtil.dip2px(20.0f);
                int i2 = 13;
                int i3 = 13;
                while (Math.max(0.0f, m(charSequence, f2) - dip2px) > max) {
                    f2 -= 1.0f;
                    i--;
                    i2--;
                    i3--;
                    if (!isEmpty) {
                        g = com.xunmeng.pinduoduo.social.common.util.aa.c(goodsReservation, i);
                    } else {
                        g = com.xunmeng.pinduoduo.social.common.util.aa.g(goods, i, i2, i3);
                    }
                    if (g == null) {
                        charSequence = null;
                    } else {
                        charSequence = g.toString();
                    }
                }
                this.g = f2;
                this.j = i;
                this.k = i2;
                this.l = i3;
                if (moment != null) {
                    moment.setDescriptionAdapted(true);
                }
            }
        }
    }

    protected float m(String str, float f2) {
        if (TextUtils.isEmpty(str)) {
            return 0.0f;
        }
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(ScreenUtil.dip2px(f2));
        return textPaint.measureText(str);
    }
}
