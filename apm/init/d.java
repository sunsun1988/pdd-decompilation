package com.xunmeng.pinduoduo.apm.init;

import android.app.Application;
import android.os.Build;
import com.xunmeng.pinduoduo.dynamic_so.d;
import com.xunmeng.pinduoduo.dynamic_so.v;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d implements com.xunmeng.pinduoduo.apm.bitmap.a.a {
    @Override // com.xunmeng.pinduoduo.apm.bitmap.a.a
    public com.xunmeng.pinduoduo.apm.bitmap.a b() {
        return (com.xunmeng.pinduoduo.apm.bitmap.a) com.xunmeng.pinduoduo.apm.common.utils.g.d(com.xunmeng.pinduoduo.e.i.b("ab_bitmap_config_7050", com.pushsdk.a.d), com.xunmeng.pinduoduo.apm.bitmap.a.class);
    }

    @Override // com.xunmeng.pinduoduo.apm.bitmap.a.a
    public boolean a() {
        if (!com.xunmeng.pinduoduo.apm.common.c.h().u()) {
            com.xunmeng.pinduoduo.apm.common.b.a("Papm.BitmapPluginCallback", "is not main process! return false!");
            return false;
        } else if (Build.VERSION.SDK_INT >= 24) {
            return PddPapmHelper.h("ab_bitmap_native_enable_7020", false);
        } else {
            return true;
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.bitmap.a.a
    public boolean c() {
        Application n = com.xunmeng.pinduoduo.apm.common.c.h().n();
        if (com.aimi.android.common.util.k.r(n, "NativeBitmap")) {
            if (!com.aimi.android.common.util.k.r(n, "shadowhook")) {
                com.xunmeng.pinduoduo.apm.common.b.c("Papm.BitmapPluginCallback", "%s not load! return!", "shadowhook");
                return false;
            }
            try {
                com.aimi.android.common.util.k.n(n, "shadowhook");
                com.aimi.android.common.util.k.n(n, "NativeBitmap");
                com.xunmeng.pinduoduo.apm.common.b.f("Papm.BitmapPluginCallback", "%s so load success!", "NativeBitmap");
                return true;
            } catch (Throwable th) {
                com.xunmeng.pinduoduo.apm.common.b.f("Papm.BitmapPluginCallback", "%s so load exception: %s", "NativeBitmap", com.xunmeng.pinduoduo.aop_defensor.l.r(th));
                return false;
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("NativeBitmap");
        arrayList.add("shadowhook");
        com.xunmeng.pinduoduo.dynamic_so.d.h(arrayList, new d.a() { // from class: com.xunmeng.pinduoduo.apm.init.d.1
            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onFailed(String str, String str2) {
                Object[] objArr = new Object[2];
                objArr[0] = str;
                if (str2 == null) {
                    str2 = com.pushsdk.a.d;
                }
                objArr[1] = str2;
                com.xunmeng.pinduoduo.apm.common.b.k("Papm.BitmapPluginCallback", "%s so fetch fail, msg:%s", objArr);
            }

            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onReady(String str) {
                com.xunmeng.pinduoduo.apm.common.b.f("Papm.BitmapPluginCallback", "%s so fetch success", str);
            }

            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onLocalSoCheckEnd(boolean z, List list) {
                v.a(this, z, list);
            }
        });
        return false;
    }
}
