package com.xunmeng.pinduoduo.ap;

import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.http.unity.internal.b;
import com.tencent.mars.comm.NetStatusUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.probe.a;
import com.xunmeng.basiccomponent.probe.d;
import com.xunmeng.basiccomponent.probe.jni.DataStructure.HttpRacingResponse;
import com.xunmeng.basiccomponent.probe.jni.DataStructure.HttpRequest;
import com.xunmeng.basiccomponent.probe.jni.DataStructure.HttpResponse;
import com.xunmeng.basiccomponent.probe.jni.DataStructure.ProbeAppInfo;
import com.xunmeng.basiccomponent.titan.api.TitanApiCall;
import com.xunmeng.basiccomponent.titan.api.TitanApiRequest;
import com.xunmeng.basiccomponent.titan.api.TitanApiResponse;
import com.xunmeng.basiccomponent.titan.i;
import com.xunmeng.basiccomponent.titan.util.TitanUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.arch.quickcall.c.a;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.commonutil.VersionUtils;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basiccomponent.pquic.PQUIC;
import com.xunmeng.pinduoduo.basiccomponent.pquic.report.c;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.aa;
import okhttp3.af;
import okhttp3.ai;
import okhttp3.f;
import okhttp3.v;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a implements com.xunmeng.basiccomponent.probe.a {
    static final aa i = aa.b("application/json;charset=utf-8");
    private static final AtomicBoolean o = new AtomicBoolean(false);
    private static final ConcurrentHashMap<String, InterfaceC0348a> p = new ConcurrentHashMap<>();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.ap.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public interface InterfaceC0348a {
        void d(Map<String, Long> map);
    }

    private void u(final HttpRequest httpRequest, final HttpRacingResponse.RacingResult racingResult, final CountDownLatch countDownLatch) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074Ch\u0005\u0007%d", "0", Long.valueOf(httpRequest.taskId));
        com.xunmeng.pinduoduo.arch.quickcall.c.a.m().v(new a.j(new af.a().l(httpRequest.url).x(0).y(), httpRequest.defaultIp), new a.i() { // from class: com.xunmeng.pinduoduo.ap.a.5
            @Override // com.xunmeng.pinduoduo.arch.quickcall.c.a.i
            public void a(f fVar, a.k kVar) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074B9\u0005\u0007%d", "0", Long.valueOf(httpRequest.taskId));
                racingResult.httpCode = kVar.f8408a;
                racingResult.dnsCost = kVar.d;
                racingResult.connectCost = kVar.e;
                racingResult.tlsCost = kVar.f;
                racingResult.totalCost = kVar.k;
                racingResult.httpBody = kVar.b;
                racingResult.resolvedIp = kVar.l;
                racingResult.isDefaultIp = TextUtils.equals(kVar.l, httpRequest.defaultIp);
                racingResult.headers = a.m(kVar.c);
                racingResult.transferCost = kVar.n;
                racingResult.svrCost = kVar.m;
                racingResult.sendCost = kVar.o;
                racingResult.recvCost = kVar.p;
                countDownLatch.countDown();
            }

            @Override // com.xunmeng.pinduoduo.arch.quickcall.c.a.i
            public void b(f fVar, a.k kVar, Exception exc) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074BN\u0005\u0007%d", "0", Long.valueOf(httpRequest.taskId));
                racingResult.errCode = com.xunmeng.pinduoduo.net_adapter.hera.b.a.a(exc);
                if (kVar != null) {
                    racingResult.isDefaultIp = TextUtils.equals(kVar.l, httpRequest.defaultIp);
                    racingResult.headers = a.m(kVar.c);
                }
                countDownLatch.countDown();
            }
        });
    }

    public void l(String str, String str2, Map<String, String> map, String str3) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074CG\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, str2, map.toString(), str3);
        Message0 message0 = new Message0("titan_probe_http_hijack");
        message0.put(BaseFragment.EXTRA_KEY_PUSH_URL, str);
        message0.put("md5", str2);
        message0.put("headers", map);
        message0.put("body", str3);
        MessageCenter.getInstance().send(message0);
    }

    public static void j(String str, Map<String, Long> map) {
        ConcurrentHashMap<String, InterfaceC0348a> concurrentHashMap = p;
        InterfaceC0348a interfaceC0348a = (InterfaceC0348a) l.g(concurrentHashMap, str);
        if (interfaceC0348a != null) {
            interfaceC0348a.d(map);
            concurrentHashMap.remove(str);
        }
    }

    public static v k(HashMap<String, ArrayList<String>> hashMap) {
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

    public static HashMap<String, String> m(v vVar) {
        HashMap<String, String> hashMap = new HashMap<>();
        if (vVar == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074CH", "0");
            return hashMap;
        }
        Map<String, List<String>> j = vVar.j();
        if (l.M(j) == 0) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074CI", "0");
            return hashMap;
        }
        for (Map.Entry<String, List<String>> entry : j.entrySet()) {
            List<String> value = entry.getValue();
            if (value != null && !value.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                int u = l.u(value);
                for (int i2 = 0; i2 < u; i2++) {
                    if (i2 < u - 1) {
                        sb.append((String) l.y(value, i2));
                        sb.append(", ");
                    } else {
                        sb.append((String) l.y(value, i2));
                    }
                }
                l.K(hashMap, entry.getKey(), sb.toString());
            }
        }
        return hashMap;
    }

    public static String n(byte[] bArr, String str) {
        if (bArr != null) {
            try {
                aa aaVar = i;
                if (!TextUtils.isEmpty(str)) {
                    aaVar = aa.b(str);
                }
                return ai.n(aaVar, bArr).l();
            } catch (Exception e) {
                PLog.logI("ProbeDelegateImp", "callLongLink: get response error:" + l.s(e), "0");
                return com.pushsdk.a.d;
            }
        }
        return com.pushsdk.a.d;
    }

    private void q(final HttpRequest httpRequest, final a.InterfaceC0174a interfaceC0174a) {
        if (interfaceC0174a == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074AZ", "0");
        } else if (httpRequest != null) {
            if (httpRequest.subType == 2) {
                r(httpRequest, interfaceC0174a);
                return;
            }
            com.xunmeng.pinduoduo.arch.quickcall.c.a.m().v(new a.j(new af.a().l(httpRequest.url).x(0).y(), httpRequest.defaultIp), new a.i() { // from class: com.xunmeng.pinduoduo.ap.a.1
                @Override // com.xunmeng.pinduoduo.arch.quickcall.c.a.i
                public void a(f fVar, a.k kVar) {
                    HttpResponse httpResponse = new HttpResponse();
                    httpResponse.probeRequestType = httpRequest.probeRequestType;
                    httpResponse.taskId = httpRequest.taskId;
                    httpResponse.seq = httpRequest.seq;
                    httpResponse.netType = NetStatusUtil.getNetType(NewBaseApplication.getContext());
                    httpResponse.httpCode = kVar.f8408a;
                    httpResponse.dnsCost = kVar.d;
                    httpResponse.connectCost = kVar.e;
                    httpResponse.tlsCost = kVar.f;
                    httpResponse.totalCost = kVar.k;
                    httpResponse.httpBody = kVar.b;
                    httpResponse.isDefaultIp = TextUtils.equals(kVar.l, httpRequest.defaultIp);
                    httpResponse.resolvedIp = kVar.l;
                    httpResponse.headers = a.m(kVar.c);
                    if (httpResponse.httpCode >= 200 && httpResponse.httpCode < 300 && httpRequest.subType == 1) {
                        String c = d.c(httpResponse.httpBody);
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00074AI\u0005\u0007%s\u0005\u0007%s", "0", httpRequest.md5, c);
                        if (!TextUtils.isEmpty(httpRequest.md5)) {
                            if (!TextUtils.equals(c, httpRequest.md5)) {
                                httpResponse.errCode = -3;
                                a.this.l(httpRequest.url, httpRequest.url, httpResponse.headers, httpResponse.httpBody);
                                PLog.logI(com.pushsdk.a.d, "\u0005\u00074AJ\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", httpRequest.url, httpRequest.md5, httpResponse.headers.toString(), httpResponse.httpBody);
                            }
                        } else {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00074AK", "0");
                        }
                    }
                    interfaceC0174a.a(httpResponse);
                }

                @Override // com.xunmeng.pinduoduo.arch.quickcall.c.a.i
                public void b(f fVar, a.k kVar, Exception exc) {
                    HttpResponse httpResponse = new HttpResponse();
                    httpResponse.probeRequestType = httpRequest.probeRequestType;
                    httpResponse.taskId = httpRequest.taskId;
                    httpResponse.seq = httpRequest.seq;
                    if (kVar != null) {
                        httpResponse.isDefaultIp = TextUtils.equals(kVar.l, httpRequest.defaultIp);
                        httpResponse.resolvedIp = kVar.l;
                    }
                    httpResponse.netType = NetStatusUtil.getNetType(NewBaseApplication.getContext());
                    httpResponse.errCode = com.xunmeng.pinduoduo.net_adapter.hera.b.a.a(exc);
                    interfaceC0174a.b(httpResponse);
                }
            });
        }
    }

    private void r(HttpRequest httpRequest, a.InterfaceC0174a interfaceC0174a) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074Bi\u0005\u0007%d", "0", Long.valueOf(httpRequest.taskId));
        List<Integer> list = httpRequest.links;
        HttpRacingResponse httpRacingResponse = new HttpRacingResponse();
        if (list != null && !list.isEmpty()) {
            try {
                httpRacingResponse.taskId = httpRequest.taskId;
                httpRacingResponse.seq = httpRequest.seq;
                httpRacingResponse.probeRequestType = httpRequest.probeRequestType;
                httpRacingResponse.netType = NetStatusUtil.getNetType(NewBaseApplication.getContext());
                httpRacingResponse.resultList = new ArrayList();
                CountDownLatch countDownLatch = new CountDownLatch(4);
                for (Integer num : list) {
                    int intValue = num.intValue();
                    HttpRacingResponse.RacingResult racingResult = new HttpRacingResponse.RacingResult();
                    racingResult.linkType = intValue;
                    httpRacingResponse.resultList.add(racingResult);
                    if (intValue == 2) {
                        s(httpRequest, racingResult, countDownLatch);
                    } else if (intValue == 1) {
                        t(httpRequest, racingResult, countDownLatch);
                    } else if (intValue == 0) {
                        u(httpRequest, racingResult, countDownLatch);
                    }
                }
                countDownLatch.await(30L, TimeUnit.SECONDS);
            } catch (Throwable th) {
                PLog.logI("ProbeDelegateImp", "ProbeRacing: error:" + l.r(th), "0");
                httpRacingResponse.errCode = com.xunmeng.pinduoduo.net_adapter.hera.b.a.a(th);
            }
            PLog.logI("ProbeDelegateImp", "ProbeRacing: result = " + httpRacingResponse.resultList.toString(), "0");
            interfaceC0174a.a(httpRacingResponse);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074BD", "0");
    }

    private void s(final HttpRequest httpRequest, final HttpRacingResponse.RacingResult racingResult, final CountDownLatch countDownLatch) {
        PLog.logI("ProbeDelegateImp", "raceQuic: start, taskId:" + httpRequest.taskId, "0");
        if (o.compareAndSet(false, true)) {
            com.xunmeng.pinduoduo.basiccomponent.pquic.d.a(b.a());
        }
        int a2 = PQUIC.a(NewBaseApplication.getContext());
        if (a2 == 0) {
            com.xunmeng.pinduoduo.basiccomponent.pquic.task.HttpRequest httpRequest2 = new com.xunmeng.pinduoduo.basiccomponent.pquic.task.HttpRequest();
            Uri a3 = r.a(httpRequest.url);
            httpRequest2.scheme = a3.getScheme();
            httpRequest2.host = a3.getHost();
            httpRequest2.path = a3.getPath();
            httpRequest2.method = "GET";
            PQUIC.b(httpRequest2, new PQUIC.a() { // from class: com.xunmeng.pinduoduo.ap.a.2
                @Override // com.xunmeng.pinduoduo.basiccomponent.pquic.PQUIC.a
                public void h(long j, long j2, boolean z, c cVar) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00074AD\u0005\u0007%d\u0005\u0007%d\u0005\u0007%s", "0", Long.valueOf(httpRequest.taskId), Long.valueOf(j2), Boolean.valueOf(z));
                    racingResult.errCode = (int) j2;
                    e(cVar);
                    countDownLatch.countDown();
                }

                private void e(c cVar) {
                    if (cVar != null) {
                        racingResult.dnsCost = cVar.y;
                        racingResult.resolvedIp = cVar.c;
                        HttpRacingResponse.RacingResult racingResult2 = racingResult;
                        racingResult2.isDefaultIp = TextUtils.equals(racingResult2.resolvedIp, httpRequest.defaultIp);
                        racingResult.totalCost = cVar.b;
                        racingResult.sendCost = cVar.F;
                        racingResult.recvCost = cVar.J;
                        racingResult.transferCost = cVar.I;
                        racingResult.waitLinkCost = cVar.y + cVar.B;
                        return;
                    }
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00074Bd", "0");
                }

                @Override // com.xunmeng.pinduoduo.basiccomponent.pquic.PQUIC.a
                public void i(long j, com.xunmeng.pinduoduo.basiccomponent.pquic.task.a aVar, c cVar) {
                    byte[] bArr;
                    String[] k;
                    PLog.logI("ProbeDelegateImp", "raceQuic: success. taskId:" + httpRequest.taskId, "0");
                    racingResult.httpCode = aVar.f8840a;
                    String str = null;
                    try {
                        bArr = aVar.d();
                    } catch (IOException e) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00074B5\u0005\u0007%s", "0", e.getMessage());
                        bArr = null;
                    }
                    HttpRacingResponse.RacingResult racingResult2 = racingResult;
                    if (aVar.b() != null) {
                        str = (String) l.L(aVar.b(), TitanApiRequest.CONTENT_TYPE);
                    }
                    racingResult2.httpBody = a.n(bArr, str);
                    if (aVar.b() != null) {
                        racingResult.headers = aVar.b();
                        String str2 = (String) l.L(racingResult.headers, "yak-timeinfo");
                        if (!TextUtils.isEmpty(str2) && (k = l.k(str2, "\\|")) != null && k.length == 2) {
                            racingResult.svrCost = com.xunmeng.basiccomponent.titan.util.a.b(k[1], -1L);
                        }
                    }
                    e(cVar);
                    countDownLatch.countDown();
                }
            });
            return;
        }
        racingResult.errCode = a2;
        countDownLatch.countDown();
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074C0\u0005\u0007%d", "0", Integer.valueOf(a2));
    }

    private void t(final HttpRequest httpRequest, final HttpRacingResponse.RacingResult racingResult, final CountDownLatch countDownLatch) {
        PLog.logI("ProbeDelegateImp", "raceLongLink: start. taskId:" + httpRequest.taskId, "0");
        TitanApiRequest.Builder with = TitanApiRequest.with();
        with.url(httpRequest.url).get().waitLongLink(true);
        HashMap hashMap = new HashMap();
        String str = StringUtil.get32UUID();
        l.I(hashMap, "TraceId", str);
        i.i(with.build(), new com.xunmeng.basiccomponent.titan.api.a() { // from class: com.xunmeng.pinduoduo.ap.a.3
            @Override // com.xunmeng.basiccomponent.titan.api.a
            public void c(TitanApiCall titanApiCall, int i2, TitanApiResponse titanApiResponse) {
                String str2;
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074B6\u0005\u0007%s", "0", Long.valueOf(httpRequest.taskId));
                racingResult.errCode = i2;
                if (titanApiResponse != null) {
                    racingResult.httpCode = titanApiResponse.getCode();
                    v k = a.k(titanApiResponse.getHeaders());
                    if (k != null) {
                        racingResult.headers = a.m(k);
                    }
                    HttpRacingResponse.RacingResult racingResult2 = racingResult;
                    byte[] bodyBytes = titanApiResponse.getBodyBytes();
                    if (k != null) {
                        str2 = k.a(TitanApiRequest.CONTENT_TYPE);
                    } else {
                        str2 = null;
                    }
                    racingResult2.httpBody = a.n(bodyBytes, str2);
                } else {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00074B7", "0");
                }
                countDownLatch.countDown();
            }

            @Override // com.xunmeng.basiccomponent.titan.api.a
            public void b(TitanApiCall titanApiCall, Exception exc) {
                racingResult.errCode = com.xunmeng.pinduoduo.net_adapter.hera.b.a.a(exc);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074AC\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(httpRequest.taskId), l.s(exc));
                countDownLatch.countDown();
            }
        }, hashMap, new com.xunmeng.pinduoduo.net_base.hera.model.d());
        l.J(p, str, new InterfaceC0348a() { // from class: com.xunmeng.pinduoduo.ap.a.4
            @Override // com.xunmeng.pinduoduo.ap.a.InterfaceC0348a
            public void d(Map<String, Long> map) {
                long c;
                long c2;
                long c3;
                long c4;
                long c5;
                if (map != null && !map.isEmpty()) {
                    Long l = (Long) l.h(map, "tv_waitlink");
                    HttpRacingResponse.RacingResult racingResult2 = racingResult;
                    long j = 0;
                    if (l == null) {
                        c = 0;
                    } else {
                        c = p.c(l);
                    }
                    racingResult2.waitLinkCost = c;
                    Long l2 = (Long) l.h(map, "tv_send");
                    HttpRacingResponse.RacingResult racingResult3 = racingResult;
                    if (l2 == null) {
                        c2 = 0;
                    } else {
                        c2 = p.c(l2);
                    }
                    racingResult3.sendCost = c2;
                    Long l3 = (Long) l.h(map, "tv_recv");
                    HttpRacingResponse.RacingResult racingResult4 = racingResult;
                    if (l3 == null) {
                        c3 = 0;
                    } else {
                        c3 = p.c(l3);
                    }
                    racingResult4.recvCost = c3;
                    Long l4 = (Long) l.h(map, "tv_transfer");
                    HttpRacingResponse.RacingResult racingResult5 = racingResult;
                    if (l4 == null) {
                        c4 = 0;
                    } else {
                        c4 = p.c(l4);
                    }
                    racingResult5.transferCost = c4;
                    Long l5 = (Long) l.h(map, "tv_gw_cost");
                    HttpRacingResponse.RacingResult racingResult6 = racingResult;
                    if (l5 == null) {
                        c5 = 0;
                    } else {
                        c5 = p.c(l5);
                    }
                    racingResult6.svrCost = c5;
                    Long l6 = (Long) l.h(map, "tv_total");
                    HttpRacingResponse.RacingResult racingResult7 = racingResult;
                    if (l6 != null) {
                        j = p.c(l6);
                    }
                    racingResult7.totalCost = j;
                    countDownLatch.countDown();
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074AB", "0");
                countDownLatch.countDown();
            }
        });
    }

    @Override // com.xunmeng.basiccomponent.probe.a
    public void c(HashMap<String, String> hashMap, HashMap<String, String> hashMap2, HashMap<String, Long> hashMap3) {
        c.a o2 = new c.a().l(hashMap).n(hashMap2).o(hashMap3);
        if (hashMap != null) {
            String str = (String) l.L(hashMap, "t_tasktype");
            if (!TextUtils.isEmpty(str) && l.R(str, "2")) {
                o2.q(70070L);
            } else {
                o2.q(10354L);
            }
        }
        ITracker.PMMReport().customReport(o2.v());
    }

    @Override // com.xunmeng.basiccomponent.probe.a
    public ProbeAppInfo e() {
        ProbeAppInfo probeAppInfo = new ProbeAppInfo();
        probeAppInfo.titanId = com.xunmeng.pinduoduo.basekit.a.b.b().e();
        probeAppInfo.version = VersionUtils.getVersionName(NewBaseApplication.b);
        probeAppInfo.os = 1;
        probeAppInfo.channel = com.xunmeng.pinduoduo.basekit.a.b.b().c();
        probeAppInfo.manufacturer = Build.MANUFACTURER;
        probeAppInfo.model = Build.MODEL;
        probeAppInfo.osVersion = com.pushsdk.a.d + Build.VERSION.SDK_INT;
        probeAppInfo.brand = Build.BRAND;
        probeAppInfo.rom = Build.DISPLAY;
        probeAppInfo.cpuArch = Build.CPU_ABI;
        probeAppInfo.uid = com.aimi.android.common.auth.b.g();
        probeAppInfo.repackage = false;
        return probeAppInfo;
    }

    @Override // com.xunmeng.basiccomponent.probe.a
    public String d() {
        return com.xunmeng.pinduoduo.net_interface.hera.a.a().b("client_ip");
    }

    @Override // com.xunmeng.basiccomponent.probe.a
    public String f() {
        String str;
        try {
            str = com.xunmeng.pinduoduo.sensitive_api.storage.l.c(NewBaseApplication.getContext(), SceneType.NETWORK).getAbsolutePath();
        } catch (Exception e) {
            PLog.logE("ProbeDelegateImp", "e:%s", "0", Log.getStackTraceString(e));
            str = null;
        }
        if (!TextUtils.isEmpty(str) && !str.endsWith("/")) {
            return str + "/";
        }
        return str;
    }

    @Override // com.xunmeng.basiccomponent.probe.a
    public int g() {
        return NetStatusUtil.getNetType(NewBaseApplication.getContext());
    }

    @Override // com.xunmeng.basiccomponent.probe.a
    public boolean h() {
        return TitanUtil.isDebugBuild(NewBaseApplication.getContext());
    }

    @Override // com.xunmeng.basiccomponent.probe.a
    public void b(HttpRequest httpRequest, a.InterfaceC0174a interfaceC0174a) {
        q(httpRequest, interfaceC0174a);
    }
}
