package com.xunmeng.pinduoduo.web.d.a;

import com.aimi.android.common.util.k;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.dynamic_so.d;
import com.xunmeng.pinduoduo.dynamic_so.v;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c implements meco.cookie.b {
    @Override // meco.cookie.b
    public boolean a() {
        try {
            if (b()) {
                long currentTimeMillis = System.currentTimeMillis();
                k.n(NewBaseApplication.getContext(), "meco_cookie");
                Logger.logI("IndieCookieSoLoader", "cookie so load cost: " + (System.currentTimeMillis() - currentTimeMillis), "0");
                return true;
            }
            c();
            return false;
        } catch (Throwable th) {
            Logger.e("IndieCookieSoLoader", "load meco cookie so fail, error is ", th);
            return false;
        }
    }

    private boolean b() {
        return k.r(NewBaseApplication.getContext(), "meco_cookie");
    }

    private void c() {
        final long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        arrayList.add("meco_cookie");
        com.xunmeng.pinduoduo.dynamic_so.d.h(arrayList, new d.a() { // from class: com.xunmeng.pinduoduo.web.d.a.c.1
            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onFailed(String str, String str2) {
                Logger.logE("IndieCookieSoLoader", "cookie so fetch fail: " + str2, "0");
            }

            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onReady(String str) {
                Logger.logI("IndieCookieSoLoader", "cookie so is ready, cost: " + (System.currentTimeMillis() - currentTimeMillis), "0");
            }

            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onLocalSoCheckEnd(boolean z, List list) {
                v.a(this, z, list);
            }
        });
    }
}
