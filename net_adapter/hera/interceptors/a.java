package com.xunmeng.pinduoduo.net_adapter.hera.interceptors;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.xunmeng.basiccomponent.titan.api.TitanApiCall;
import com.xunmeng.basiccomponent.titan.api.TitanApiErrorCode;
import com.xunmeng.basiccomponent.titan.api.TitanApiRequest;
import com.xunmeng.basiccomponent.titan.api.TitanApiResponse;
import com.xunmeng.basiccomponent.titan.api.exception.TitanApiException;
import com.xunmeng.basiccomponent.titan.util.TitanUtil;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app.ProcessNameUtil;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.net_base.hera.IPCBuffer;
import com.xunmeng.pinduoduo.net_base.hera.exception.LongLinkException;
import com.xunmeng.pinduoduo.net_base.hera.model.NetworkOptExpModel;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.HttpUrl;
import okhttp3.Protocol;
import okhttp3.aa;
import okhttp3.af;
import okhttp3.ag;
import okhttp3.ah;
import okhttp3.ai;
import okhttp3.v;
import okhttp3.z;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class a implements z {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class b implements com.xunmeng.basiccomponent.titan.api.a {
        final af f;
        com.xunmeng.pinduoduo.net_base.hera.model.d i;

        /* renamed from: a  reason: collision with root package name */
        final aa f18251a = aa.b("application/json;charset=utf-8");
        final aa d = aa.b(TitanApiRequest.OCTET_STREAM);
        final CountDownLatch g = new CountDownLatch(1);
        C0745a h = new C0745a();
        AtomicBoolean j = new AtomicBoolean(false);
        final long e = System.currentTimeMillis();

        C0745a l() throws IOException {
            Object j;
            try {
                if (!this.g.await(12L, TimeUnit.SECONDS)) {
                    if (this.j.compareAndSet(false, true)) {
                        a.f(this.i);
                    }
                    Object[] objArr = new Object[1];
                    af afVar = this.f;
                    if (afVar == null) {
                        j = "null";
                    } else {
                        j = afVar.j();
                    }
                    objArr[0] = j;
                    Logger.logE(com.pushsdk.a.d, "\u0005\u000748G\u0005\u0007%s", "0", objArr);
                    int value = TitanApiErrorCode.TITAN_API_TITAN_ANR_TIMEOUT.getValue();
                    this.h.b = value;
                    ah.a n = new ah.a().o(Protocol.PRIVATE_PROTOCOL).z(this.e).A(System.currentTimeMillis()).p(value).n(this.f);
                    a.g(this.i, value);
                    a.e(n);
                    this.h.f18250a = n.C();
                }
                return this.h;
            } catch (InterruptedException e) {
                if (this.j.compareAndSet(false, true)) {
                    a.f(this.i);
                }
                throw new IOException("interrupted", e);
            }
        }

        b(af afVar, com.xunmeng.pinduoduo.net_base.hera.model.d dVar) {
            this.f = afVar;
            this.i = dVar;
        }

        @Override // com.xunmeng.basiccomponent.titan.api.a
        public void b(TitanApiCall titanApiCall, Exception exc) {
            String str;
            if (this.j.compareAndSet(false, true)) {
                a.f(this.i);
            }
            if (titanApiCall.e() != null) {
                str = titanApiCall.e().getUrl();
            } else {
                str = com.pushsdk.a.d;
            }
            com.xunmeng.pinduoduo.net_base.hera.model.d dVar = this.i;
            if (dVar != null) {
                dVar.bu("AbstractLongLinkInterceptor", "WaitableAdapter onFailure, url:" + str + ", e:" + l.s(exc));
            } else {
                Logger.logW(com.pushsdk.a.d, "\u0005\u000747H\u0005\u0007%s\u0005\u0007%s", "0", str, l.s(exc));
            }
            this.h.c = true;
            if (exc instanceof TitanApiException) {
                int titanApiExceptionToErrorCode = TitanUtil.titanApiExceptionToErrorCode((TitanApiException) exc);
                this.h.b = titanApiExceptionToErrorCode;
                com.xunmeng.pinduoduo.net_base.hera.model.d dVar2 = this.i;
                if (dVar2 != null) {
                    dVar2.ag = titanApiExceptionToErrorCode;
                }
            } else {
                Logger.logW(com.pushsdk.a.d, "\u0005\u0007485\u0005\u0007%s", "0", Log.getStackTraceString(exc));
            }
            this.g.countDown();
        }

        @Override // com.xunmeng.basiccomponent.titan.api.a
        public void c(TitanApiCall titanApiCall, int i, TitanApiResponse titanApiResponse) {
            String str;
            boolean z;
            HashMap<String, ArrayList<String>> hashMap;
            String str2;
            String str3;
            if (this.j.compareAndSet(false, true)) {
                a.f(this.i);
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (titanApiCall.e() != null) {
                str = titanApiCall.e().getUrl();
            } else {
                str = com.pushsdk.a.d;
            }
            this.h.b = i;
            this.h.c = titanApiCall.f();
            if (titanApiResponse == null) {
                com.xunmeng.pinduoduo.net_base.hera.model.d dVar = this.i;
                if (dVar != null) {
                    dVar.bu("AbstractLongLinkInterceptor", "WaitableAdapter onResponse, errCode:" + i + ", response invalid, canRetry:" + this.h.c + ", url:" + str + ", respNull:true");
                }
                z = false;
            } else {
                z = true;
            }
            if (z) {
                ah.a n = new ah.a().o(Protocol.PRIVATE_PROTOCOL).z(this.e).A(currentTimeMillis).p(titanApiResponse.getCode()).n(this.f);
                a.g(this.i, titanApiResponse.getCode());
                if (titanApiCall.e() != null) {
                    hashMap = titanApiCall.e().getHeaders();
                } else {
                    hashMap = null;
                }
                v d = a.d(titanApiResponse.getHeaders());
                if (titanApiResponse.getBodyBytes() != null) {
                    aa aaVar = this.f18251a;
                    if (titanApiResponse.getHeaders() != null) {
                        String a2 = d.a(TitanApiRequest.CONTENT_TYPE);
                        if (!TextUtils.isEmpty(a2)) {
                            try {
                                aaVar = aa.b(a2);
                            } catch (Throwable unused) {
                                aaVar = this.f18251a;
                            }
                        }
                    }
                    n.v(ai.n(aaVar, titanApiResponse.getBodyBytes()));
                } else {
                    a.e(n);
                    HashMap hashMap2 = new HashMap();
                    l.I(hashMap2, "errorCode", "10086");
                    l.I(hashMap2, "errorMsg", "body is null");
                    HashMap hashMap3 = new HashMap();
                    l.I(hashMap3, BaseFragment.EXTRA_KEY_PUSH_URL, str);
                    if (hashMap != null) {
                        l.I(hashMap2, "requestHeaders", hashMap.toString());
                    }
                    HashMap<String, ArrayList<String>> headers = titanApiResponse.getHeaders();
                    if (headers != null) {
                        str2 = headers.toString();
                    } else {
                        str2 = com.pushsdk.a.d;
                    }
                    l.I(hashMap3, "headers", str2);
                    StringBuilder sb = new StringBuilder();
                    sb.append("body is null url:");
                    sb.append(str);
                    sb.append("\t headers:");
                    if (headers != null) {
                        str3 = headers.toString();
                    } else {
                        str3 = com.pushsdk.a.d;
                    }
                    sb.append(str3);
                    Logger.logE("AbstractLongLinkInterceptor", sb.toString(), "0");
                    a.this.c(hashMap2, hashMap3, new HashMap());
                }
                if (d != null) {
                    n.u(d);
                    if (titanApiResponse.getCode() == 302) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000748i\u0005\u0007%s\u0005\u0007%s", "0", this.f.j(), d.a("Location"));
                        this.h.c = true;
                    }
                }
                this.h.f18250a = n.C();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                a.this.l(this.h.f18250a);
                com.xunmeng.pinduoduo.net_base.hera.model.d dVar2 = this.i;
                if (dVar2 != null) {
                    dVar2.aV = SystemClock.elapsedRealtime() - elapsedRealtime;
                }
            } else {
                a.g(this.i, i);
                if (i < 0) {
                    i *= -1;
                }
                ah.a n2 = new ah.a().o(Protocol.PRIVATE_PROTOCOL).z(this.e).A(currentTimeMillis).p(i).n(this.f);
                a.e(n2);
                this.h.f18250a = n2.C();
            }
            this.g.countDown();
        }
    }

    public abstract boolean a(af afVar);

    public abstract boolean h();

    public abstract af i(af afVar);

    public abstract void j(long j, ah ahVar);

    public abstract af k(af afVar);

    public abstract void l(ah ahVar);

    public abstract boolean m(String str);

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.net_adapter.hera.interceptors.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static final class C0745a {

        /* renamed from: a  reason: collision with root package name */
        ah f18250a;
        int b;
        boolean c;

        private C0745a() {
            this.b = -1;
        }
    }

    public static v d(HashMap<String, ArrayList<String>> hashMap) {
        ArrayList arrayList;
        v.a aVar = new v.a();
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                if (!TextUtils.isEmpty(str) && (arrayList = (ArrayList) l.L(hashMap, str)) != null) {
                    Iterator W = l.W(arrayList);
                    while (W.hasNext()) {
                        String str2 = (String) W.next();
                        if (!TextUtils.isEmpty(str2)) {
                            aVar.c(str, str2);
                        }
                    }
                }
            }
        }
        return aVar.i();
    }

    public static void e(ah.a aVar) {
        aVar.v(okhttp3.internal.c.d);
    }

    public static void f(com.xunmeng.pinduoduo.net_base.hera.model.d dVar) {
        if (dVar != null) {
            dVar.E = SystemClock.elapsedRealtime();
        }
    }

    public static void g(com.xunmeng.pinduoduo.net_base.hera.model.d dVar, int i) {
        if (dVar != null) {
            dVar.ag = i;
        }
    }

    private af n(String str, af afVar, String str2) {
        ag agVar = null;
        if (afVar != null && str != null && str2 != null) {
            HttpUrl j = afVar.j();
            HttpUrl v = j.v(str2);
            if (v == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u000748C", "0");
                return null;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u000748U\u0005\u0007%s\u0005\u0007%s", "0", j.toString(), str2);
            af.a t = afVar.t();
            if (okhttp3.internal.b.f.c(str)) {
                boolean d = okhttp3.internal.b.f.d(str);
                if (okhttp3.internal.b.f.e(str)) {
                    t.t("GET", null);
                } else {
                    if (d) {
                        agVar = afVar.p();
                    }
                    t.t(str, agVar);
                }
                if (!d) {
                    t.p("Transfer-Encoding");
                    t.p("Content-Length");
                    t.p(TitanApiRequest.CONTENT_TYPE);
                }
            }
            return t.j(v).y();
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u000748B", "0");
        return null;
    }

    private C0745a o(af afVar, Map<String, String> map, com.xunmeng.pinduoduo.net_base.hera.model.d dVar) throws IOException {
        byte[] bArr;
        long j;
        List<String> list;
        String str;
        String str2;
        String str3;
        String str4;
        ArrayList<String> arrayList;
        ag p = afVar.p();
        if (p != null) {
            okio.c cVar = new okio.c();
            p.c(cVar);
            j = cVar.c();
            bArr = new byte[(int) j];
            if (j > 0) {
                cVar.N(bArr);
            }
        } else {
            bArr = new byte[0];
            j = 0;
        }
        byte[] bArr2 = bArr;
        if (j > 900000) {
            try {
                String path = new URI(afVar.j().toString()).getPath();
                if (!TextUtils.isEmpty(path)) {
                    Logger.logI("AbstractLongLinkInterceptor", "requestBody too big api:" + path, "0");
                    com.xunmeng.basiccomponent.titan.api.a.a.a().e(path);
                }
            } catch (Exception e) {
                Logger.logE("AbstractLongLinkInterceptor", l.s(e), "0");
            }
        }
        TitanApiRequest.Builder with = TitanApiRequest.with();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        af k = k(afVar);
        if (dVar != null) {
            dVar.aU = SystemClock.elapsedRealtime() - elapsedRealtime;
        }
        Map<String, List<String>> q = q(k);
        ArrayList arrayList2 = new ArrayList();
        if (dVar != null && dVar.c != null) {
            str = dVar.c.f18287a;
            str2 = dVar.c.b;
            str3 = dVar.c.c;
            list = dVar.c.d;
        } else {
            list = arrayList2;
            str = com.pushsdk.a.d;
            str2 = str;
            str3 = str2;
        }
        if (k.j() != null) {
            str4 = k.j().toString();
        } else {
            str4 = com.pushsdk.a.d;
        }
        boolean m = m(str4);
        HashMap hashMap = new HashMap();
        l.K(hashMap, BaseFragment.EXTRA_KEY_SCENE, "titan");
        com.xunmeng.pinduoduo.net_interface.hera.guard.a.a().monitorBeforeSendRequest(q, str4, hashMap);
        TitanApiRequest.Builder waitLongLink = with.headers(q).url(str4).waitLongLink(m);
        if (str3 == null) {
            str3 = com.pushsdk.a.d;
        }
        if (list != null) {
            arrayList = (ArrayList) list;
        } else {
            arrayList = new ArrayList<>();
        }
        waitLongLink.shardInfo(str, str2, str3, arrayList).sourceProcess(v());
        if (dVar != null && dVar.b != null) {
            String jsonStr = NetworkOptExpModel.toJsonStr(dVar.b);
            if (!TextUtils.isEmpty(jsonStr)) {
                with.networkOptExpModelJson(jsonStr);
            }
        }
        if (l.S("POST", k.l())) {
            with.postBodyBytesArray(bArr2);
        } else if (l.S("GET", k.l())) {
            with.get();
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007498\u0005\u0007%s", "0", str4);
            return null;
        }
        if (AbTest.instance().isFlowControl("ab_titan_api_req_ipcbuffer", false) && IPCBuffer.a()) {
            with.withIPCBuffer();
        }
        b bVar = new b(k, dVar);
        com.xunmeng.basiccomponent.titan.i.i(with.build(), bVar, map, dVar);
        return bVar.l();
    }

    private static void r(com.xunmeng.pinduoduo.net_base.hera.model.d dVar) {
        if (dVar != null) {
            dVar.A = SystemClock.elapsedRealtime();
        }
    }

    private static void s(com.xunmeng.pinduoduo.net_base.hera.model.d dVar) {
        if (dVar != null) {
            dVar.B = SystemClock.elapsedRealtime();
        }
    }

    private static void t(com.xunmeng.pinduoduo.net_base.hera.model.d dVar) {
        if (dVar != null) {
            dVar.F = SystemClock.elapsedRealtime();
        }
    }

    private void u(ah ahVar, com.xunmeng.pinduoduo.net_base.hera.model.d dVar) {
        String str;
        if (ahVar.t("yak-timeinfo") != null) {
            try {
                String[] split = TextUtils.split(ahVar.t("yak-timeinfo"), "\\|");
                if (split != null && split.length >= 2) {
                    str = split[1];
                } else {
                    str = "0";
                }
                if (dVar != null) {
                    dVar.bd = com.xunmeng.pinduoduo.basekit.commonutil.b.b(str);
                }
            } catch (Throwable th) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u000749u\u0005\u0007%s", "0", l.r(th));
            }
        }
    }

    @Override // okhttp3.z
    public ah b(z.a aVar) throws IOException {
        int i;
        String str;
        boolean z;
        C0745a c0745a;
        boolean z2;
        String str2;
        boolean z3;
        int p;
        String str3;
        int i2;
        af n;
        String str4;
        String str5;
        String str6;
        af a2 = aVar.a();
        com.xunmeng.pinduoduo.net_base.hera.model.c cVar = (com.xunmeng.pinduoduo.net_base.hera.model.c) a2.r(com.xunmeng.pinduoduo.net_base.hera.model.c.class);
        if (cVar != null) {
            i = cVar.e;
        } else {
            i = 3;
        }
        com.xunmeng.pinduoduo.net_base.hera.model.d a3 = com.xunmeng.pinduoduo.arch.quickcall.a.b.a(aVar.d());
        if (a3 != null) {
            str = a3.e;
        } else {
            str = com.pushsdk.a.d;
        }
        r(a3);
        if ((i & 2) != 0 && a(a2)) {
            z = true;
        } else {
            z = false;
        }
        if (a3 != null) {
            a3.bu("AbstractLongLinkInterceptor", "enabletryLongLink:" + z);
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (a3 != null) {
            if (a2.j() != null) {
                str6 = a2.j().toString();
            } else {
                str6 = com.pushsdk.a.d;
            }
            a3.aW = str6;
        }
        if (z) {
            if (cVar != null) {
                str4 = cVar.n("apiPlatform");
            } else {
                str4 = com.pushsdk.a.d;
            }
            HashMap hashMap = new HashMap();
            if (str4 == null) {
                str4 = "android";
            }
            l.I(hashMap, "apiPlatform", str4);
            if (str == null) {
                str = com.pushsdk.a.d;
            }
            l.I(hashMap, "TraceId", str);
            a2 = i(a2);
            c0745a = o(p(a2), hashMap, a3);
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            if (a3 != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("sendWithTitan cost:");
                sb.append(currentTimeMillis2);
                sb.append(", urlPath:");
                if (a2.j() != null) {
                    str5 = a2.j().m();
                } else {
                    str5 = com.pushsdk.a.d;
                }
                sb.append(str5);
                a3.bu("AbstractLongLinkInterceptor", sb.toString());
            }
        } else {
            s(a3);
            t(a3);
            c0745a = null;
        }
        if (c0745a != null) {
            ah ahVar = c0745a.f18250a;
            if (ahVar != null && ahVar.q()) {
                u(ahVar, a3);
                j(System.currentTimeMillis() - currentTimeMillis, ahVar);
                z2 = true;
            } else {
                z2 = false;
            }
            if (ahVar != null && a3 != null) {
                a3.j = ahVar.u("chiru-org", com.pushsdk.a.d);
            }
            int i3 = -1;
            if (c0745a.c && ((i & 1) != 0 || !h())) {
                if (a3 != null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("longlink failed retry use short link, errorCode:");
                    sb2.append(c0745a.b);
                    sb2.append(", statusCode:");
                    if (ahVar != null) {
                        i3 = ahVar.p();
                    }
                    sb2.append(i3);
                    sb2.append(", url:");
                    sb2.append(a2.j());
                    a3.bu("AbstractLongLinkInterceptor", sb2.toString());
                }
                if (cVar != null) {
                    cVar.e = 1;
                }
                if (ahVar != null && ahVar.p() == 302) {
                    String t = ahVar.t("Location");
                    if (!TextUtils.isEmpty(t) && (n = n(a2.l(), a2, t)) != null) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000747Z\u0005\u0007%s\u0005\u0007%s", "0", a2.j(), t);
                        if (a3 != null) {
                            a3.ax = true;
                            a3.aK = true;
                        }
                        t(a3);
                        return aVar.b(n);
                    }
                }
                if (ahVar != null && ahVar.x() != null) {
                    str3 = ahVar.x().l();
                } else {
                    str3 = com.pushsdk.a.d;
                }
                if (ahVar != null && ahVar.p() == 802) {
                    try {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000748l\u0005\u0007%s\u0005\u0007%s", "0", a2.j(), str3);
                        a2 = a2.t().l(str3).y();
                        if (a3 != null) {
                            i2 = 1;
                            try {
                                a3.ax = true;
                            } catch (IOException e) {
                                e = e;
                                Object[] objArr = new Object[i2];
                                objArr[0] = a2.j();
                                Logger.logE(com.pushsdk.a.d, "\u0005\u000748m\u0005\u0007%s", "0", objArr);
                                throw e;
                            }
                        }
                        t(a3);
                        return aVar.b(a2);
                    } catch (IOException e2) {
                        e = e2;
                        i2 = 1;
                    }
                } else {
                    af y = a2.t().y();
                    if (a3 != null) {
                        a3.ax = true;
                    }
                    t(a3);
                    return aVar.b(y);
                }
            } else {
                if (a2.j() != null) {
                    str2 = a2.j().toString();
                } else {
                    str2 = com.pushsdk.a.d;
                }
                if (!z2) {
                    Object[] objArr2 = new Object[3];
                    objArr2[0] = Integer.valueOf(c0745a.b);
                    if (ahVar == null) {
                        p = -1;
                    } else {
                        p = ahVar.p();
                    }
                    z3 = true;
                    objArr2[1] = Integer.valueOf(p);
                    objArr2[2] = str2;
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000747K\u0005\u0007%d\u0005\u0007%d\u0005\u0007%s", "0", objArr2);
                } else {
                    z3 = true;
                }
                if (a3 != null) {
                    a3.ay = z3;
                    if (ahVar != null) {
                        i3 = ahVar.p();
                    }
                    a3.G = i3;
                }
                if (ahVar != null) {
                    t(a3);
                    return ahVar;
                }
                t(a3);
                int i4 = c0745a.b;
                throw new LongLinkException(i4, "titan error code:" + c0745a.b);
            }
        } else {
            if (cVar != null) {
                cVar.e = 1;
            }
            if (a3 != null) {
                a3.ax = true;
            }
            t(a3);
            return aVar.b(a2);
        }
    }

    private static af p(af afVar) {
        af.a aVar;
        aa a2;
        ag p = afVar.p();
        if (p != null && (a2 = p.a()) != null) {
            String aaVar = a2.toString();
            aVar = afVar.t();
            aVar.n(TitanApiRequest.CONTENT_TYPE, aaVar);
        } else {
            aVar = null;
        }
        if (aVar != null) {
            return aVar.y();
        }
        return afVar;
    }

    private static Map<String, List<String>> q(af afVar) {
        v m = afVar.m();
        if (m != null) {
            return m.j();
        }
        return new HashMap();
    }

    private String v() {
        String currentProcessName = ProcessNameUtil.currentProcessName();
        if (currentProcessName == null) {
            return com.pushsdk.a.d;
        }
        return currentProcessName;
    }

    public void c(Map<String, String> map, Map<String, String> map2, Map<String, Long> map3) {
    }
}
