package com.xunmeng.pinduoduo.social.common.util;

import android.text.TextPaint;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.Moment;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bx {
    public static com.xunmeng.pinduoduo.social.common.entity.m a(Moment.Goods goods, int i) {
        return b(goods, true, i);
    }

    public static com.xunmeng.pinduoduo.social.common.entity.m d(Moment.Goods goods, boolean z, int i, int i2, int i3, int i4, int i5) {
        CharSequence h;
        String charSequence;
        CharSequence h2;
        if (i < 0) {
            return null;
        }
        String goodsReservation = goods.getGoodsReservation();
        boolean isEmpty = TextUtils.isEmpty(goodsReservation);
        if (!isEmpty) {
            h = aa.c(goodsReservation, i3);
        } else {
            h = aa.h(goods, z, i3, i4, i5);
        }
        if (h == null) {
            charSequence = null;
        } else {
            charSequence = h.toString();
        }
        int dip2px = ScreenUtil.dip2px(20.0f);
        while (Math.max(0.0f, e(charSequence, i2) - dip2px) > i) {
            i2--;
            i3--;
            i4--;
            i5--;
            if (!isEmpty) {
                h2 = aa.c(goodsReservation, i3);
            } else {
                h2 = aa.h(goods, z, i3, i4, i5);
            }
            if (h2 == null) {
                charSequence = null;
            } else {
                charSequence = h2.toString();
            }
        }
        return new com.xunmeng.pinduoduo.social.common.entity.m(i2, i3, i4, i5);
    }

    public static com.xunmeng.pinduoduo.social.common.entity.m c(Moment.Goods goods, boolean z, int i, int i2) {
        return d(goods, z, i, i2, 12, 13, 13);
    }

    public static com.xunmeng.pinduoduo.social.common.entity.m b(Moment.Goods goods, boolean z, int i) {
        int i2;
        if (!TextUtils.isEmpty(goods.getGoodsReservation())) {
            i2 = 15;
        } else {
            i2 = 18;
        }
        return c(goods, z, i, i2);
    }

    private static float e(String str, float f) {
        if (TextUtils.isEmpty(str)) {
            return 0.0f;
        }
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(ScreenUtil.dip2px(f));
        return textPaint.measureText(str);
    }
}
