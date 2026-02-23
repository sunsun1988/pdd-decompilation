package com.xunmeng.pinduoduo.app_qr_scan.c;

import com.xunmeng.almighty.bean.AlmightyAiCode;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class r {
    private static int b = 30119;
    private static int c = 10001;
    private static String d = "load ocr model";

    public static void a(AlmightyAiCode almightyAiCode) {
        HashMap hashMap = new HashMap();
        if (almightyAiCode == null) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "load_model_result", "almightyAiCode is null");
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "load_model_result", AlmightyAiCode.valueOf(almightyAiCode.getValue()).toString());
        }
        com.xunmeng.pinduoduo.common.track.a.a().e(b).b(true).d(c).f(d).g(hashMap).l();
    }
}
