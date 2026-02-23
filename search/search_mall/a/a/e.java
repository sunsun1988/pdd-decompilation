package com.xunmeng.pinduoduo.search.search_mall.a.a;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.search.r.af;
import com.xunmeng.pinduoduo.search.search_mall.a.a.a;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {
    public static void a(PDDFragment pDDFragment, String str, int i, a.C0832a c0832a, int i2) {
        c(pDDFragment, str, i, c0832a, i2, false);
    }

    public static Map<String, String> b(PDDFragment pDDFragment, String str, int i, a.C0832a c0832a, int i2) {
        return c(pDDFragment, str, i, c0832a, i2, true);
    }

    public static void d(PDDFragment pDDFragment, a aVar, int i) {
        f(pDDFragment, aVar, i, false);
    }

    public static Map<String, String> e(PDDFragment pDDFragment, a aVar, int i) {
        return f(pDDFragment, aVar, i, true);
    }

    public static Map<String, String> c(PDDFragment pDDFragment, String str, int i, a.C0832a c0832a, int i2, boolean z) {
        String str2;
        HashMap hashMap = new HashMap();
        l.I(hashMap, "mall_idx", String.valueOf(i));
        l.I(hashMap, "mall_id", str);
        l.I(hashMap, "idx", String.valueOf(i2));
        if (c0832a != null) {
            str2 = c0832a.a();
        } else {
            str2 = com.pushsdk.a.d;
        }
        l.I(hashMap, "goods_id", str2);
        if (z) {
            return af.e(pDDFragment, 2949007, hashMap);
        }
        return af.c(pDDFragment, 2949007, hashMap);
    }

    public static Map<String, String> f(PDDFragment pDDFragment, a aVar, int i, boolean z) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "mall_idx", String.valueOf(i));
        if (aVar.a() != null) {
            l.I(hashMap, "p_search", String.valueOf(aVar.a()));
        }
        l.I(hashMap, "mall_id", aVar.b());
        if (z) {
            return af.e(pDDFragment, 2949008, hashMap);
        }
        return af.c(pDDFragment, 2949008, hashMap);
    }
}
