package com.xunmeng.pinduoduo.chat.foundation.utils;

import android.text.TextUtils;
import android.util.Log;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.social.common.SocialConsts;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class r {
    public static int a(String str) {
        int i = 0;
        if (TextUtils.isEmpty(str)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Yn", "0");
            return 0;
        }
        char c = 65535;
        int i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        if (i2 != 48) {
            if (i2 != 49) {
                switch (i2) {
                    case 53:
                        if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "5")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 54:
                        if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "6")) {
                            c = 3;
                            break;
                        }
                        break;
                    case SocialConsts.IUgcType.TOPIC /* 55 */:
                        if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "7")) {
                            c = 4;
                            break;
                        }
                        break;
                }
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "1")) {
                c = 1;
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "0")) {
            c = 0;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    if (c != 3) {
                        if (c == 4) {
                            i = 4695070;
                        }
                    } else {
                        i = 4695584;
                    }
                } else {
                    i = 742102;
                }
            } else {
                i = 742103;
            }
        } else {
            i = 742104;
        }
        if (i == 0) {
            String y = com.xunmeng.pinduoduo.apollo.a.l().y("chat.box_group_el_sn", com.pushsdk.a.d);
            PLog.logI("CommonChatUtil", "config: " + y, "0");
            try {
                i = new JSONObject(y).optInt(str);
            } catch (Exception e) {
                PLog.logE("CommonChatUtil", Log.getStackTraceString(e), "0");
            }
        }
        PLog.logI("CommonChatUtil", "groupid: " + str + ",eventId:" + i, "0");
        return i;
    }
}
