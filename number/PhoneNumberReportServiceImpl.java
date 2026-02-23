package com.xunmeng.pinduoduo.number;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import com.xunmeng.pinduoduo.arch.quickcall.f;
import com.xunmeng.pinduoduo.cdn_test.i;
import com.xunmeng.pinduoduo.number.api.PhoneNumberReportService;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PhoneNumberReportServiceImpl implements PhoneNumberReportService {
    private static com.xunmeng.pinduoduo.cdn_test.c service;

    private com.xunmeng.pinduoduo.cdn_test.c getService() {
        if (service == null) {
            service = new com.xunmeng.pinduoduo.cdn_test.c(NewBaseApplication.getContext());
        }
        return service;
    }

    private void preCDNAuth(String str, final android.support.v4.util.c<String> cVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074e5", "0");
        HashMap hashMap = new HashMap();
        l.K(hashMap, "ticket", str);
        l.K(hashMap, "operator_code", i.a(NewBaseApplication.getContext()));
        l.K(hashMap, "network", Integer.valueOf(com.xunmeng.pinduoduo.number.api.a.b()));
        l.K(hashMap, "cellular_type", com.xunmeng.pinduoduo.number.api.a.a());
        l.K(hashMap, "data_switch", Boolean.valueOf(com.xunmeng.pinduoduo.number.api.a.c()));
        getService().a(new JSONObject(hashMap), new QuickCall.b<com.xunmeng.pinduoduo.cdn_test.a.c>() { // from class: com.xunmeng.pinduoduo.number.PhoneNumberReportServiceImpl.1
            @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
            public void onFailure(IOException iOException) {
                Logger.logE("PhoneNumberReportService", "pre_auth error: " + iOException, "0");
                cVar.accept(null);
            }

            @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
            public void onResponse(f<com.xunmeng.pinduoduo.cdn_test.a.c> fVar) {
                com.xunmeng.pinduoduo.cdn_test.a.c h;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074e2", "0");
                if (fVar != null && (h = fVar.h()) != null) {
                    if (h.b == 1) {
                        PhoneNumberReportServiceImpl.this.cdnAuth(h.d, h.e, cVar);
                        return;
                    } else {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074eC", "0");
                        return;
                    }
                }
                onFailure(new IOException("empty body"));
            }
        });
    }

    public void cdnAuth(String str, Map<String, String> map, final android.support.v4.util.c<String> cVar) {
        Logger.logI("PhoneNumberReportService", "auth", "0");
        getService().b(str, map, new com.xunmeng.pinduoduo.cdn_test.a<String>() { // from class: com.xunmeng.pinduoduo.number.PhoneNumberReportServiceImpl.2
            @Override // com.xunmeng.pinduoduo.cdn_test.a, com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
            public void onFailure(IOException iOException) {
                Logger.logE("PhoneNumberReportService", "auth error: " + iOException, "0");
                cVar.accept(null);
            }

            @Override // com.xunmeng.pinduoduo.cdn_test.a, com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
            public void onResponse(f<String> fVar) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074eD", "0");
                if (fVar != null) {
                    cVar.accept(fVar.h());
                } else {
                    onFailure(new IOException("response is null"));
                }
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.number.api.PhoneNumberReportService
    public void report(String str, android.support.v4.util.c<String> cVar) {
        preCDNAuth(str, cVar);
    }
}
