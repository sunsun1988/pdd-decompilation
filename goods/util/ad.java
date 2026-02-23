package com.xunmeng.pinduoduo.goods.util;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ad {
    public static void b(String str, String str2) {
        int i;
        Logger.logI(str, "responseStr = " + str2, "0");
        if (str != null && str2 != null) {
            int m = com.xunmeng.pinduoduo.aop_defensor.l.m(str2);
            int i2 = 0;
            while (i2 < m) {
                int i3 = i2 + 10000;
                if (i3 > m) {
                    i = m;
                } else {
                    i = i3;
                }
                String b = com.xunmeng.pinduoduo.aop_defensor.i.b(str2, i2, i);
                Logger.logI(str, "[" + i2 + ", " + i + "), result =" + b, "0");
                i2 = i3;
            }
        }
    }

    public static String c(String str) {
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf("?");
        if (indexOf > 0 && indexOf < com.xunmeng.pinduoduo.aop_defensor.l.m(str)) {
            return com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, indexOf);
        }
        return str;
    }

    public static CharSequence d(Goods goods) {
        if (goods == null) {
            return com.pushsdk.a.d;
        }
        StringBuilder sb = new StringBuilder();
        String str = goods.goods_name;
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        String priceInfo = goods.getPriceInfo();
        if (!TextUtils.isEmpty(priceInfo)) {
            sb.append(priceInfo);
        }
        String str2 = goods.sales_tip;
        if (!TextUtils.isEmpty(str2)) {
            sb.append(str2);
        }
        return sb;
    }

    public static String a(long j) {
        int hour = DateUtil.getHour(j);
        long j2 = j - (hour * 3600000);
        int minute = DateUtil.getMinute(j2);
        long j3 = j2 - (minute * 60000);
        int second = DateUtil.getSecond(j3);
        long j4 = j3 - (second * 1000);
        StringBuilder sb = new StringBuilder(ImString.getString((int) R.string.goods_detail_count_down_left_tip));
        sb.append(hour);
        sb.append(':');
        if (minute < 10) {
            sb.append('0');
        }
        sb.append(minute);
        sb.append(':');
        if (second < 10) {
            sb.append('0');
        }
        sb.append(second);
        sb.append('.');
        sb.append(j4 / 100);
        return sb.toString();
    }
}
