package com.xunmeng.pinduoduo.net_adapter.hera.specialcode.login;

import com.xunmeng.core.log.Logger;
import com.xunmeng.router.Router;
import okhttp3.af;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    private static volatile ISpecialCode40001Service b;
    private static ISpecialCode40001Service c = new ISpecialCode40001Service() { // from class: com.xunmeng.pinduoduo.net_adapter.hera.specialcode.login.SpecialCode40001ServiceHolder$1
        @Override // com.xunmeng.pinduoduo.net_adapter.hera.specialcode.login.ISpecialCode40001Service
        public boolean isDowngradeResponse(String str, int i) {
            return a.b(this, str, i);
        }

        @Override // com.xunmeng.pinduoduo.net_adapter.hera.specialcode.login.ISpecialCode40001Service
        public boolean isNativeRequest(af afVar) {
            return a.c(this, afVar);
        }

        @Override // com.xunmeng.pinduoduo.net_adapter.hera.specialcode.login.ISpecialCode40001Service
        public boolean useLoginTokenService() {
            return a.a(this);
        }

        @Override // com.xunmeng.pinduoduo.net_adapter.hera.specialcode.login.ISpecialCode40001Service
        public void launchLoginIfNeed(int i, int i2, af afVar) {
        }

        @Override // com.xunmeng.pinduoduo.net_adapter.hera.specialcode.login.ISpecialCode40001Service
        public boolean currentIsLogin() {
            return false;
        }
    };

    public static ISpecialCode40001Service a() {
        if (b == null) {
            if (Router.hasRoute(ISpecialCode40001Service.KEY)) {
                b = (ISpecialCode40001Service) Router.build(ISpecialCode40001Service.KEY).getGlobalService(ISpecialCode40001Service.class);
            } else {
                b = c;
                Logger.logI(com.pushsdk.a.d, "\u0005\u000749s", "0");
            }
        }
        if (b == null) {
            return c;
        }
        return b;
    }
}
