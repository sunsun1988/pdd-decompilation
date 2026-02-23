package com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.a;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotDateUtil;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b implements com.xunmeng.pinduoduo.basekit.date.a {
    private SimpleDateFormat d;
    private Date e = new Date();

    private int f(long j, long j2) {
        int i = (int) (((j2 - j) / 86400) / 1000);
        if (DateUtil.isSameDay(j2, j + (i * 1000 * 86400))) {
            return i;
        }
        if (i < 0) {
            return i;
        }
        return i + 1;
    }

    public b() {
        this.d = new SimpleDateFormat();
        if (AbTest.isTrue("ab_change_date_simple_6880", true)) {
            this.d = new SimpleDateFormat("yy/MM/dd", Locale.getDefault());
        }
    }

    @Override // com.xunmeng.pinduoduo.basekit.date.a
    public String a(long j, long j2) {
        String b;
        long mills = DateUtil.getMills(j);
        long mills2 = DateUtil.getMills(j2);
        this.e.setTime(mills);
        int f = f(mills, mills2);
        if (f < 0) {
            b = b("date", mills);
        } else if (f == 0) {
            b = b("time", mills);
        } else if (f == 1) {
            b = b("yesterday", mills);
        } else if (f < 7) {
            b = b("week", mills);
        } else {
            b = b("date", mills);
        }
        this.d.applyPattern(b);
        return this.d.format(this.e);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    protected String b(String str, long j) {
        char c;
        switch (l.i(str)) {
            case -1621979774:
                if (l.R(str, "yesterday")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 3076014:
                if (l.R(str, "date")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 3560141:
                if (l.R(str, "time")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 3645428:
                if (l.R(str, "week")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    if (c != 3) {
                        return str;
                    }
                    return "昨天";
                }
                return "EEEE";
            } else if (DateUtil.is24HourFormat()) {
                return BotDateUtil.FORMAT_TIME;
            } else {
                if (c(j)) {
                    return "上午 HH:mm";
                }
                return "下午 hh:mm";
            }
        }
        return "yy/MM/dd";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean c(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        if (calendar.get(9) == 0) {
            return true;
        }
        return false;
    }
}
