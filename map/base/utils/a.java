package com.xunmeng.pinduoduo.map.base.utils;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.dynamic_so.aa;
import com.xunmeng.pinduoduo.dynamic_so.d;
import com.xunmeng.pinduoduo.dynamic_so.v;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f17993a;

    public static boolean b() {
        boolean z = f17993a;
        if (z) {
            return z;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("pddmap");
        try {
            aa.a("c++_shared");
            aa.a("pddmap");
            f17993a = true;
        } catch (Throwable unused) {
            d.i(arrayList, new d.a() { // from class: com.xunmeng.pinduoduo.map.base.utils.a.1
                @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                public void onFailed(String str, String str2) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00073VJ", "0");
                }

                @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                public void onReady(String str) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00073VL", "0");
                }

                @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                public void onLocalSoCheckEnd(boolean z2, List list) {
                    v.a(this, z2, list);
                }
            }, true);
        }
        return f17993a;
    }

    public static void c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("pddmap");
        try {
            d.i(arrayList, new d.a() { // from class: com.xunmeng.pinduoduo.map.base.utils.a.2
                @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                public void onFailed(String str, String str2) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00073VJ", "0");
                }

                @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                public void onReady(String str) {
                    try {
                        aa.a("c++_shared");
                        aa.a("pddmap");
                        a.f17993a = true;
                    } catch (Throwable th) {
                        Logger.logE("MapCheckUtils", "load native pddmap libraries failed, result:" + l.r(th), "0");
                    }
                }

                @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                public void onLocalSoCheckEnd(boolean z, List list) {
                    v.a(this, z, list);
                }
            }, true);
        } catch (Throwable th) {
            Logger.logE("MapCheckUtils", "checkAndFetchSo failed, result:" + l.r(th), "0");
        }
    }
}
