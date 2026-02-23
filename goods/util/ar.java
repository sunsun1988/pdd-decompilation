package com.xunmeng.pinduoduo.goods.util;

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.goods.entity.RecommendContentInfoDataList;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ar {
    public static RecommendContentInfoDataList.DataList a(RecommendContentInfoDataList recommendContentInfoDataList) {
        List<RecommendContentInfoDataList.DataList> dataList;
        if (recommendContentInfoDataList == null || recommendContentInfoDataList.getType() != 1 || (dataList = recommendContentInfoDataList.getDataList()) == null || dataList.isEmpty()) {
            return null;
        }
        return (RecommendContentInfoDataList.DataList) com.xunmeng.pinduoduo.aop_defensor.l.y(dataList, 0);
    }

    public static CharSequence c(Goods goods, float f, float f2) {
        return d(goods, f, f2, false);
    }

    public static CharSequence d(Goods goods, float f, float f2, boolean z) {
        if (goods == null) {
            return null;
        }
        int priceType = goods.getPriceType();
        if (priceType == 1) {
            String string = ImString.getString((int) R.string.goods_detail_to_be_announced);
            SpannableString spannableString = new SpannableString(string);
            spannableString.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(f2)), 0, com.xunmeng.pinduoduo.aop_defensor.l.m(string), 33);
            return spannableString;
        }
        String priceInfo = goods.getPriceInfo();
        if (TextUtils.isEmpty(priceInfo)) {
            long j = goods.price;
            if (j <= 0) {
                return null;
            }
            priceInfo = SourceReFormat.regularReFormatPrice(j);
            priceType = 0;
        }
        if (j.L() && z) {
            priceType = 0;
        }
        if (priceType == 0) {
            SpannableString spannableString2 = new SpannableString("¥" + priceInfo);
            spannableString2.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(f)), 0, 1, 33);
            return spannableString2;
        }
        SpannableString spannableString3 = new SpannableString(ImString.getString((int) R.string.goods_detail_after_coupon) + "¥" + priceInfo);
        spannableString3.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(f)), 0, 3, 33);
        return spannableString3;
    }

    public static void b(CharSequence charSequence, TextView textView, int i) {
        if (textView != null && !TextUtils.isEmpty(charSequence)) {
            textView.setTextSize(1, 13.0f);
            if (textView.getPaint().measureText(charSequence, 0, com.xunmeng.pinduoduo.aop_defensor.l.t(charSequence) - 1) >= i) {
                textView.setTextSize(1, 12.0f);
            }
        }
    }
}
