package com.xunmeng.pinduoduo.goods.lifecycle;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private final Map<String, b> c;

    public static String b(Object obj) {
        return obj.getClass().getSimpleName() + "@" + l.q(obj);
    }

    public void a(String str) {
        b remove = this.c.remove(str);
        if (remove != null) {
            remove.a();
            Logger.logI("GoodsDetail.BusFactory", "Unsubscribe eventBus successful, group=" + str, "0");
            return;
        }
        Logger.logI("GoodsDetail.BusFactory", "Unsubscribe eventBus failure, group=" + str, "0");
    }
}
