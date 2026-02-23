package com.xunmeng.pinduoduo.app_widget.subscribe;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_widget.j;
import com.xunmeng.pinduoduo.app_widget.subscribe.d;
import com.xunmeng.pinduoduo.app_widget.utils.l;
import com.xunmeng.pinduoduo.app_widget.utils.m;
import com.xunmeng.pinduoduo.app_widget.utils.p;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f implements com.xunmeng.pinduoduo.market_push.c.b {
    @Override // com.xunmeng.pinduoduo.market_push.c.b
    public void b(com.xunmeng.pinduoduo.market_push.a.a aVar, com.xunmeng.pinduoduo.market_push.c.a aVar2) {
        List<d.a> a2;
        if (!l.E("WtPushHandler")) {
            return;
        }
        Logger.logI("WtPushHandler", "receive msg: " + JSONFormatUtils.toJson(aVar), "0");
        try {
            d dVar = (d) JSONFormatUtils.fromJson(aVar.g, d.class);
            if (dVar != null && (a2 = dVar.a()) != null) {
                for (d.a aVar3 : a2) {
                    if (aVar3 != null) {
                        if (!TextUtils.equals(aVar3.b, "remove")) {
                            Logger.logW("WtPushHandler", "op type is wrong: " + aVar3.b, "0");
                        } else {
                            String str = aVar3.f8068a;
                            if (TextUtils.isEmpty(str)) {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00072kF", "0");
                            } else if (!j.a().q(str)) {
                                Logger.logI("WtPushHandler", "has no : " + str, "0");
                            } else if (!TextUtils.isEmpty(str)) {
                                if (RomOsUtil.d()) {
                                    m.b().B(str);
                                    Logger.logI("WtPushHandler", "der wt: " + str, "0");
                                } else {
                                    d(str);
                                }
                            }
                        }
                    }
                }
            }
            aVar2.a();
        } catch (Exception e) {
            Logger.e("WtPushHandler", "handle error: " + com.xunmeng.pinduoduo.aop_defensor.l.s(e), e);
            aVar2.c(com.xunmeng.pinduoduo.aop_defensor.l.s(e));
        }
    }

    public static void c() {
        if (!RomOsUtil.d()) {
            return;
        }
        if (!l.F("WtPushHandler")) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072kI", "0");
        } else if (!m.b().E()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072kJ", "0");
        } else {
            String[] D = m.b().D();
            if (D != null && D.length != 0) {
                try {
                    for (String str : D) {
                        d(str);
                    }
                    p.g();
                    m.b().C();
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072lg", "0");
                    return;
                } catch (Exception e) {
                    Logger.e("WtPushHandler", "re o error.", e);
                    return;
                }
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072ld", "0");
        }
    }

    private static void d(String str) {
        m.b().c(str);
        j.a().o(str, 3);
        Logger.logI("WtPushHandler", "r wt: " + str, "0");
    }

    @Override // com.xunmeng.pinduoduo.market_push.c.b
    public String a() {
        return "11111";
    }
}
