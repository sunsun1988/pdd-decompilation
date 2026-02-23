package com.xunmeng.pinduoduo.app_default_home.dynamic;

import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.home.base.util.g;
import com.xunmeng.pinduoduo.home.base.util.j;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a implements com.xunmeng.pinduoduo.app_dynamic_view.b.a {
    @Override // com.xunmeng.pinduoduo.app_dynamic_view.b.a
    public void d(View view, com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007224\u0005\u0007%s", "0", e(bVar));
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity] */
    public static String e(com.xunmeng.pinduoduo.app_dynamic_view.f.b<?> bVar) {
        if (bVar != null && bVar.z() != null) {
            ?? z = bVar.z();
            return z.getPageId() + "/" + z.getModuleSn() + "/" + z.getTemplateSn();
        }
        return "null";
    }

    @Override // com.xunmeng.pinduoduo.app_dynamic_view.b.a
    public void b(final int i, final String str, final Exception exc, final com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar) {
        g.e(new Runnable() { // from class: com.xunmeng.pinduoduo.app_default_home.dynamic.a.1
            @Override // java.lang.Runnable
            public void run() {
                String e = a.e(bVar);
                g.d(6320, e + " error: " + i, j.a("moduleName", e, "code", String.valueOf(i), "msg", str, "exception", exc.getLocalizedMessage()), null);
                Logger.logE(com.pushsdk.a.d, "\u0005\u0007223\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", e, Integer.valueOf(i), str, exc);
            }
        });
    }
}
