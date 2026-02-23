package com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.hongbao;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static String a() {
        return com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/azeroth/price_difference/create_order";
    }

    public static String b() {
        try {
            return com.xunmeng.pinduoduo.secure_interface.d.a().g(NewBaseApplication.getContext(), Long.valueOf(TimeStamp.getRealLocalTimeV2()));
        } catch (Throwable th) {
            PLog.logE("HBUtils", "getAntiContent " + l.r(th), "0");
            return com.pushsdk.a.d;
        }
    }
}
