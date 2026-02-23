package com.xunmeng.pinduoduo.pddxing.a;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.dynamic_so.aa;
import com.xunmeng.pinduoduo.dynamic_so.d;
import com.xunmeng.pinduoduo.dynamic_so.v;
import com.xunmeng.pinduoduo.pddxing.logging.Log;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private static boolean c;

    public static boolean a() {
        if (c) {
            return true;
        }
        try {
            aa.a("c++_shared");
            aa.a("pddxing_android");
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074jZ", "0");
            c = true;
        } catch (Throwable th) {
            Logger.e("PddXing.SoLoader", th);
            c = false;
        }
        return c;
    }

    public static void b() {
        if (c) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("pddxing_android");
        try {
            d.i(arrayList, new d.a() { // from class: com.xunmeng.pinduoduo.pddxing.a.b.1
                @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                public void onFailed(String str, String str2) {
                    Log.e("PddXing.SoLoader", "Failed to load native pddxing libraries");
                }

                @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                public void onReady(String str) {
                    b.a();
                }

                @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                public void onLocalSoCheckEnd(boolean z, List list) {
                    v.a(this, z, list);
                }
            }, true);
        } catch (Throwable th) {
            Log.e("PddXing.SoLoader", "checkAndFetchSo failed, result:" + l.r(th));
        }
    }
}
