package com.xunmeng.pinduoduo.image_search.new_version.localFocus;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import java.nio.ByteBuffer;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class n {
    private static byte[] c;

    public static ImageSearchOutput a(com.xunmeng.almighty.service.ai.c.a aVar) {
        byte[] a2;
        if (aVar == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073JK", "0");
            return null;
        }
        Map<String, com.xunmeng.almighty.service.ai.a.a> e = aVar.e();
        if (e == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073JZ", "0");
            return null;
        }
        com.xunmeng.almighty.service.ai.a.a aVar2 = (com.xunmeng.almighty.service.ai.a.a) com.xunmeng.pinduoduo.aop_defensor.l.h(e, "focus_result");
        if (aVar2 == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073K0", "0");
            return null;
        }
        ByteBuffer a3 = aVar2.a();
        if (a3 == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073K1", "0");
            return null;
        }
        a3.rewind();
        if (aVar2.b().length < 4) {
            return null;
        }
        int b = com.xunmeng.pinduoduo.aop_defensor.l.b(aVar2.b(), 0) * com.xunmeng.pinduoduo.aop_defensor.l.b(aVar2.b(), 1) * com.xunmeng.pinduoduo.aop_defensor.l.b(aVar2.b(), 2) * com.xunmeng.pinduoduo.aop_defensor.l.b(aVar2.b(), 3);
        if (com.xunmeng.pinduoduo.image_search.h.k.g()) {
            a2 = d(b);
        } else {
            a2 = com.xunmeng.pinduoduo.image_search.h.a.a(b, "ImageSearchOutputParser#parse");
        }
        a3.get(a2);
        String str = new String(a2);
        ImageSearchOutput imageSearchOutput = (ImageSearchOutput) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, ImageSearchOutput.class);
        PLog.logI("PDD.ImageSearchOutputParser", "focus == " + str, "0");
        imageSearchOutput.setFocusInfo(e(e));
        return imageSearchOutput;
    }

    public static void b() {
        if (c != null) {
            Logger.logI("PDD.ImageSearchOutputParser", "cleanParseBytes parseBytes: " + c, "0");
            c = null;
        }
    }

    private static byte[] d(int i) {
        byte[] bArr = c;
        if (bArr == null || bArr.length != i) {
            c = com.xunmeng.pinduoduo.image_search.h.a.a(i, "ImageSearchOutputParser#parse");
            Logger.logI("PDD.ImageSearchOutputParser", "getParseBytes parseBytes: " + c, "0");
        }
        return c;
    }

    private static String e(Map<String, com.xunmeng.almighty.service.ai.a.a> map) {
        String str;
        com.xunmeng.almighty.service.ai.a.a aVar = (com.xunmeng.almighty.service.ai.a.a) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "focus_info");
        if (aVar == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Km", "0");
            return com.pushsdk.a.d;
        }
        ByteBuffer a2 = aVar.a();
        if (a2 == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Kn", "0");
            return com.pushsdk.a.d;
        }
        a2.rewind();
        if (aVar.b().length < 4) {
            return com.pushsdk.a.d;
        }
        if (com.xunmeng.pinduoduo.image_search.h.d.G()) {
            str = new String(a2.array());
        } else {
            byte[] bArr = new byte[com.xunmeng.pinduoduo.aop_defensor.l.b(aVar.b(), 0) * com.xunmeng.pinduoduo.aop_defensor.l.b(aVar.b(), 1) * com.xunmeng.pinduoduo.aop_defensor.l.b(aVar.b(), 2) * com.xunmeng.pinduoduo.aop_defensor.l.b(aVar.b(), 3)];
            a2.get(bArr);
            str = new String(bArr);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Ko\u0005\u0007%s", "0", str);
        return str;
    }
}
