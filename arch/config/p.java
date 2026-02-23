package com.xunmeng.pinduoduo.arch.config;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.config.exception.ErrorCode;
import java.io.IOException;
import okhttp3.af;
import okhttp3.ah;
import okhttp3.z;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class p implements z {

    /* renamed from: a  reason: collision with root package name */
    private String f8271a;

    private String c() {
        if (!TextUtils.isEmpty(this.f8271a)) {
            return this.f8271a;
        }
        if (m.d() instanceof o) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072mG", "0");
            return com.pushsdk.a.d;
        }
        String str = "V4:" + com.xunmeng.pinduoduo.aop_defensor.l.l(m.d().d().b) + "." + com.xunmeng.pinduoduo.arch.config.e.a.r();
        this.f8271a = str;
        return str;
    }

    @Override // okhttp3.z
    public ah b(z.a aVar) throws IOException {
        af a2 = aVar.a();
        String c = c();
        if (!TextUtils.isEmpty("PDD-CONFIG") && !TextUtils.isEmpty(c)) {
            a2 = a2.t().n("PDD-CONFIG", c).y();
        }
        ah b = aVar.b(a2);
        try {
            if (!TextUtils.isEmpty("PDD-CONFIG")) {
                m.j().U(b.t("PDD-CONFIG"), false);
            }
        } catch (Throwable th) {
            int i = ErrorCode.GateWayRequestException.code;
            i.c(i, "process gateway Error: " + com.xunmeng.pinduoduo.aop_defensor.l.r(th));
            Logger.logE("PinRC.PddConfigInterceptor", "process gateway Error: " + com.xunmeng.pinduoduo.aop_defensor.l.r(th), "0");
        }
        return b;
    }
}
