package com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.a;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends b {
    private String d(long j) {
        if (DateUtil.is24HourFormat()) {
            return " HH:mm";
        }
        if (c(j)) {
            return " 上午 HH:mm";
        }
        return " 下午 hh:mm";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.a.b
    protected String b(String str, long j) {
        char c;
        String str2;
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
                    str2 = "昨天";
                } else {
                    str2 = "EEEE";
                }
            } else {
                str2 = com.pushsdk.a.d;
            }
        } else {
            str2 = "yyyy年MM月dd日";
        }
        return str2 + d(j);
    }
}
