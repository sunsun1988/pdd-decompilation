package com.xunmeng.pinduoduo.lego.v8.d;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.lego.v8.core.z;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e implements z {
    @Override // com.xunmeng.pinduoduo.lego.v8.core.z
    public void a(com.xunmeng.pinduoduo.lego.v8.core.c cVar, int i, String str, Map<String, String> map, String str2, String str3, int i2, String str4, String str5, boolean z, String str6) {
        int e;
        com.xunmeng.el.v8.core.a cf;
        if (cVar != null && (cf = cVar.cf()) != null && cf.c.E() && map != null) {
            l.I(map, "worker", cf.c.F());
        }
        Integer num = null;
        if (cVar != null && (e = com.xunmeng.pinduoduo.basekit.commonutil.b.e(cVar.cH(), 0)) != 0) {
            num = Integer.valueOf(e);
        }
        Integer num2 = num;
        if (!z) {
            com.xunmeng.pinduoduo.lego.dependency.a.g().ad(cVar, 100032, null, Integer.valueOf(i), str6, str2, str, map, str4, str5, num2);
        }
        com.xunmeng.pinduoduo.lego.dependency.a.g().ad(cVar, Integer.valueOf(i2), null, Integer.valueOf(i), null, str2, str, map, str4, str5, num2);
    }
}
