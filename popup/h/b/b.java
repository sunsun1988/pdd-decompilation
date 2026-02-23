package com.xunmeng.pinduoduo.popup.h.b;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.ab.api.d;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private static final Map<String, Boolean> c = new ConcurrentHashMap();

    private static void d(final String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074sc\u0005\u0007%s", "0", str);
        AbTest.registerKeyChangeListener("exp_popup_intercept_by_emergency_" + str, false, new d(str) { // from class: com.xunmeng.pinduoduo.popup.h.b.c

            /* renamed from: a  reason: collision with root package name */
            private final String f19429a;

            @Override // com.xunmeng.core.ab.api.b
            public void c() {
                b.e(this.f19429a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19429a = str;
            }
        });
    }

    public static boolean a(String str) {
        Boolean bool = (Boolean) l.h(c, str);
        if (bool != null) {
            return p.g(bool);
        }
        d(str);
        return e(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean e(String str) {
        boolean isTrue = AbTest.isTrue("exp_popup_intercept_by_emergency_" + str, false);
        l.I(c, str, Boolean.valueOf(isTrue));
        return isTrue;
    }
}
