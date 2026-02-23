package com.xunmeng.pinduoduo.net_adapter.hera;

import android.os.SystemClock;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.quickcall.cookie.CookieManagerCollector;
import com.xunmeng.pinduoduo.arch.quickcall.cookie.ModuleType;
import com.xunmeng.pinduoduo.basekit.http.dns.HttpDns;
import com.xunmeng.pinduoduo.net_adapter.c;
import com.xunmeng.pinduoduo.net_adapter.hera.interceptors.d;
import com.xunmeng.pinduoduo.net_adapter.hera.interceptors.e;
import com.xunmeng.pinduoduo.net_adapter.hera.interceptors.f;
import com.xunmeng.pinduoduo.net_adapter.hera.interceptors.h;
import com.xunmeng.pinduoduo.net_adapter.hera.interceptors.i;
import com.xunmeng.pinduoduo.net_adapter.hera.interceptors.j;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.af;
import okhttp3.n;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class DefaultQuickCallBizDelegate extends AbstractQuickCallBizDelegate {
    private static final String TAG = "DefaultQuickCallBizDelegate";
    static final com.xunmeng.pinduoduo.net_base.hera.a<OkHttpClient> defaultWebfastClient = new com.xunmeng.pinduoduo.net_base.hera.a<OkHttpClient>() { // from class: com.xunmeng.pinduoduo.net_adapter.hera.DefaultQuickCallBizDelegate.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.xunmeng.pinduoduo.net_base.hera.a
        /* renamed from: a */
        public OkHttpClient b() {
            n nVar;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            n cookieJar = CookieManagerCollector.getCookieJar(ModuleType.WEB);
            OkHttpClient.a aa = new OkHttpClient.a().am(new com.xunmeng.pinduoduo.net_adapter.hera.report.b()).P(10L, TimeUnit.SECONDS).R(10L, TimeUnit.SECONDS).Q(30L, TimeUnit.SECONDS).aj(new h()).aj(new com.xunmeng.pinduoduo.net_adapter.hera.interceptors.b(c.a())).aj(new f(c.a())).aa(new HttpDns());
            if (cookieJar != null) {
                nVar = cookieJar;
            } else {
                nVar = n.f;
            }
            OkHttpClient.a Y = aa.Y(nVar);
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
            Object[] objArr = new Object[2];
            Long valueOf = Long.valueOf(elapsedRealtime2);
            boolean z = false;
            objArr[0] = valueOf;
            if (cookieJar != null) {
                z = true;
            }
            objArr[1] = Boolean.valueOf(z);
            Logger.logI(com.pushsdk.a.d, "\u0005\u000747t\u0005\u0007%d\u0005\u0007%s", "0", objArr);
            return Y.ao();
        }
    };
    static final com.xunmeng.pinduoduo.net_base.hera.a<OkHttpClient> defaultWebClient = new com.xunmeng.pinduoduo.net_base.hera.a<OkHttpClient>() { // from class: com.xunmeng.pinduoduo.net_adapter.hera.DefaultQuickCallBizDelegate.2
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.xunmeng.pinduoduo.net_base.hera.a
        /* renamed from: a */
        public OkHttpClient b() {
            n nVar;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            n cookieJar = CookieManagerCollector.getCookieJar(ModuleType.WEB);
            OkHttpClient.a aa = new OkHttpClient.a().am(new com.xunmeng.pinduoduo.net_adapter.hera.report.b()).P(10L, TimeUnit.SECONDS).R(10L, TimeUnit.SECONDS).Q(30L, TimeUnit.SECONDS).aj(new j()).aj(new h()).aj(new com.xunmeng.pinduoduo.net_adapter.hera.interceptors.b(c.a())).aj(new d(cookieJar)).aj(new f(c.a())).aj(new e(cookieJar, c.a(), null)).aj(new com.xunmeng.pinduoduo.arch.quickcall.a.a.c()).aj(new com.xunmeng.pinduoduo.arch.quickcall.a.a.a()).aj(new i()).am(new com.xunmeng.pinduoduo.net_adapter.hera.report.a()).ak(new com.xunmeng.pinduoduo.net_adapter.hera.interceptors.c()).aa(new HttpDns());
            if (cookieJar != null) {
                nVar = cookieJar;
            } else {
                nVar = n.f;
            }
            OkHttpClient.a Y = aa.Y(nVar);
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
            Object[] objArr = new Object[2];
            Long valueOf = Long.valueOf(elapsedRealtime2);
            boolean z = false;
            objArr[0] = valueOf;
            if (cookieJar != null) {
                z = true;
            }
            objArr[1] = Boolean.valueOf(z);
            Logger.logI(com.pushsdk.a.d, "\u0005\u000747p\u0005\u0007%d\u0005\u0007%s", "0", objArr);
            return Y.ao();
        }
    };
    static final com.xunmeng.pinduoduo.net_base.hera.a<OkHttpClient> defaultApiClient = new com.xunmeng.pinduoduo.net_base.hera.a<OkHttpClient>() { // from class: com.xunmeng.pinduoduo.net_adapter.hera.DefaultQuickCallBizDelegate.3
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.xunmeng.pinduoduo.net_base.hera.a
        /* renamed from: a */
        public OkHttpClient b() {
            n nVar;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            n nVar2 = n.f;
            OkHttpClient.a aa = new OkHttpClient.a().am(new com.xunmeng.pinduoduo.net_adapter.hera.report.b()).P(10L, TimeUnit.SECONDS).R(10L, TimeUnit.SECONDS).Q(30L, TimeUnit.SECONDS).aj(new j()).aj(new h()).aj(new com.xunmeng.pinduoduo.net_adapter.hera.interceptors.b(c.a())).aj(new d(nVar2)).aj(new f(c.a())).aj(new e(nVar2, c.a(), null)).aj(new com.xunmeng.pinduoduo.arch.quickcall.a.a.c()).aj(new com.xunmeng.pinduoduo.arch.quickcall.a.a.a()).aj(new i()).am(new com.xunmeng.pinduoduo.net_adapter.hera.report.a()).ak(new com.xunmeng.pinduoduo.net_adapter.hera.interceptors.c()).aa(new HttpDns());
            if (nVar2 != null) {
                nVar = nVar2;
            } else {
                nVar = n.f;
            }
            OkHttpClient.a Y = aa.Y(nVar);
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
            Object[] objArr = new Object[2];
            Long valueOf = Long.valueOf(elapsedRealtime2);
            boolean z = false;
            objArr[0] = valueOf;
            if (nVar2 != null) {
                z = true;
            }
            objArr[1] = Boolean.valueOf(z);
            Logger.logI(com.pushsdk.a.d, "\u0005\u000747S\u0005\u0007%d\u0005\u0007%s", "0", objArr);
            return Y.ao();
        }
    };

    private static boolean isWebRequest(com.xunmeng.pinduoduo.net_base.hera.model.c cVar) {
        if (cVar == null) {
            return false;
        }
        return TextUtils.equals(ModuleType.WEB.toString(), cVar.n("extension_module_type"));
    }

    @Override // com.xunmeng.pinduoduo.arch.quickcall.b.a
    public okhttp3.f getWebfastCall(af afVar, com.xunmeng.pinduoduo.net_base.hera.model.c cVar) {
        return defaultWebfastClient.d().aQ(afVar);
    }

    @Override // com.xunmeng.pinduoduo.arch.quickcall.b.a
    public OkHttpClient getWebfastClient() {
        return defaultWebfastClient.d();
    }

    @Override // com.xunmeng.pinduoduo.arch.quickcall.b.a
    public okhttp3.f getApiCall(af afVar, com.xunmeng.pinduoduo.net_base.hera.model.c cVar) {
        if (isWebRequest(cVar)) {
            return defaultWebClient.d().aQ(afVar);
        }
        return defaultApiClient.d().aQ(afVar);
    }
}
