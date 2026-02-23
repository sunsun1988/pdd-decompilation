package com.xunmeng.pinduoduo.event_impl.a;

import android.text.TextUtils;
import com.aimi.android.common.util.n;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.cookie.PDDCookieManager;
import com.xunmeng.pinduoduo.event.a.b;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.List;
import okhttp3.HttpUrl;
import okhttp3.m;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements b {
    static volatile int e = -1;
    static volatile boolean f;

    @Override // com.xunmeng.pinduoduo.event.a.b
    public boolean a(String str) {
        int i;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (e == -1) {
            List<m> e2 = PDDCookieManager.e(HttpUrl.z("https://" + str));
            if (e2 != null && l.u(e2) != 0) {
                i = 0;
            } else {
                i = 1;
            }
            e = i;
        }
        if (e == 1) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.event.a.b
    public boolean b() {
        return com.aimi.android.common.build.b.i();
    }

    @Override // com.xunmeng.pinduoduo.event.a.b
    public boolean c(String str) {
        return n.d(NewBaseApplication.c(), str);
    }

    @Override // com.xunmeng.pinduoduo.event.a.b
    public boolean d() {
        return f;
    }

    public static void g(boolean z) {
        f = z;
    }
}
