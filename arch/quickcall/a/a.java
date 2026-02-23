package com.xunmeng.pinduoduo.arch.quickcall.a;

import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import java.net.Proxy;
import okhttp3.af;
import okhttp3.f;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static com.xunmeng.pinduoduo.net_base.hera.model.a a(f fVar) {
        af request;
        if (fVar != null && (request = fVar.request()) != null) {
            return (com.xunmeng.pinduoduo.net_base.hera.model.a) request.r(com.xunmeng.pinduoduo.net_base.hera.model.a.class);
        }
        return null;
    }

    public static String b(Proxy proxy) {
        if (proxy != null) {
            if (proxy.type() == Proxy.Type.DIRECT) {
                return "0";
            }
            if (proxy.type() == Proxy.Type.HTTP) {
                return "1";
            }
            if (proxy.type() == Proxy.Type.SOCKS) {
                return "2";
            }
            return GalerieService.APPID_C;
        }
        return GalerieService.APPID_C;
    }

    public static com.xunmeng.pinduoduo.net_base.hera.model.a c(af afVar) {
        if (afVar == null) {
            return null;
        }
        return (com.xunmeng.pinduoduo.net_base.hera.model.a) afVar.r(com.xunmeng.pinduoduo.net_base.hera.model.a.class);
    }
}
