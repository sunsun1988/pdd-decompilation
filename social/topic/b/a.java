package com.xunmeng.pinduoduo.social.topic.b;

import com.xunmeng.pinduoduo.adapter_sdk.utils.BotDateUtil;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import java.util.Calendar;
import java.util.Date;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    public static String a(long j, long j2) {
        if (j == 0) {
            return com.pushsdk.a.d;
        }
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        long mills = DateUtil.getMills(j);
        long mills2 = DateUtil.getMills(j2);
        Date date = new Date(mills2);
        calendar.setTime(new Date(mills));
        calendar2.setTime(date);
        int c = c(mills, mills2);
        if (c == 0) {
            return DateUtil.dateToString(new Date(mills), BotDateUtil.FORMAT_TIME);
        }
        if (c == 1) {
            return "昨天" + DateUtil.dateToString(new Date(mills), BotDateUtil.FORMAT_TIME);
        } else if (c <= 364) {
            return c + "天前";
        } else {
            return (c / 365) + "年前";
        }
    }

    public static int b(long j, long j2) {
        if (j == 0) {
            return -1;
        }
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        long mills = DateUtil.getMills(j);
        long mills2 = DateUtil.getMills(j2);
        Date date = new Date(mills2);
        calendar.setTime(new Date(mills));
        calendar2.setTime(date);
        return c(mills, mills2);
    }

    private static int c(long j, long j2) {
        int i = (int) (((j2 - j) / 86400) / 1000);
        if (DateUtil.isSameDay(j2, j + (i * 1000 * 86400))) {
            return i;
        }
        if (i < 0) {
            return i;
        }
        return i + 1;
    }
}
