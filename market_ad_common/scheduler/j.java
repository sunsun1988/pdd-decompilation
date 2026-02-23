package com.xunmeng.pinduoduo.market_ad_common.scheduler;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int a(String str) {
        char c;
        int i = 9;
        switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
            case -2128145023:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "android.intent.action.SCREEN_OFF")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -1659139354:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "action_titan_start")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -1454123155:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "android.intent.action.SCREEN_ON")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1137413089:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "action_titan_ad")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case -784942629:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "action_app_go_to_back")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case -578055852:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "action_ant_online")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 823795052:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "android.intent.action.USER_PRESENT")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1440794549:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "action_app_go_to_front")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 1525612041:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "action_ant_connect")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 2065477822:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "com.xunmeng.pinduoduo.action_ad_polling")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                i = 0;
                break;
            case 1:
                i = 1;
                break;
            case 2:
                i = 3;
                break;
            case 3:
                i = 4;
                break;
            case 4:
                i = 2;
                break;
            case 5:
                i = 6;
                break;
            case 6:
                i = 7;
                break;
            case 7:
                i = 8;
                break;
            case '\b':
                break;
            case '\t':
                i = 101;
                break;
            default:
                i = -1;
                break;
        }
        if (com.xunmeng.pinduoduo.market_ad_common.tracker.a.a() && i == -1) {
            com.xunmeng.pinduoduo.market_ad_common.tracker.a.k(str);
        }
        return i;
    }
}
