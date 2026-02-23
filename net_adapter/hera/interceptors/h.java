package com.xunmeng.pinduoduo.net_adapter.hera.interceptors;

import android.text.TextUtils;
import java.io.IOException;
import okhttp3.HttpUrl;
import okhttp3.af;
import okhttp3.ah;
import okhttp3.z;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h implements z {
    @Override // okhttp3.z
    public ah b(z.a aVar) throws IOException {
        af a2 = aVar.a();
        if (a2 != null) {
            HttpUrl j = aVar.a().j();
            String l = a2.l();
            if (j != null) {
                String m = j.m();
                String j2 = j.j();
                com.xunmeng.pinduoduo.net_base.hera.model.d a3 = com.xunmeng.pinduoduo.arch.quickcall.a.b.a(aVar.d());
                if (a3 != null && a3.b != null && !TextUtils.isEmpty(m) && !TextUtils.isEmpty(j2) && !TextUtils.isEmpty(l)) {
                    com.xunmeng.pinduoduo.net_base.hera.b.a().b(a3.b, m, l, j2);
                }
            }
        }
        return aVar.b(aVar.a());
    }
}
