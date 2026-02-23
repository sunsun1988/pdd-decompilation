package com.xunmeng.pinduoduo.goods.p;

import android.os.Build;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g {
    private static final Map<Object, e> c = new HashMap();

    public static void a(Object obj, h[] hVarArr, h[] hVarArr2) {
        if (Build.VERSION.SDK_INT < 16) {
            return;
        }
        Map<Object, e> map = c;
        if (map.containsKey(obj)) {
            return;
        }
        Logger.logI("GoodsDetail.PageLoadDetectorManager", "[" + l.q(obj) + "] startDetect", "0");
        e eVar = new e();
        eVar.n(obj, hVarArr, hVarArr2);
        l.I(map, obj, eVar);
    }

    public static void b(Object obj, c cVar) {
        e remove;
        if (Build.VERSION.SDK_INT >= 16 && (remove = c.remove(obj)) != null) {
            remove.o(cVar);
            Logger.logI("GoodsDetail.PageLoadDetectorManager", "[" + l.q(obj) + "] stopDetect", "0");
        }
    }
}
