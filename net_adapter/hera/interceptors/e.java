package com.xunmeng.pinduoduo.net_adapter.hera.interceptors;

import android.os.SystemClock;
import android.text.TextUtils;
import com.xunmeng.basiccomponent.pnet.PnetIOException;
import com.xunmeng.basiccomponent.pnet.f;
import com.xunmeng.basiccomponent.pnet.jni.struct.StError;
import com.xunmeng.basiccomponent.pnet.jni.struct.StH3DowngradeConfig;
import com.xunmeng.basiccomponent.pnet.jni.struct.StHttp2Config;
import com.xunmeng.basiccomponent.pnet.jni.struct.StQuicConfig;
import com.xunmeng.basiccomponent.pnet.jni.struct.StRequest;
import com.xunmeng.basiccomponent.pnet.jni.struct.StResponse;
import com.xunmeng.basiccomponent.pnet.jni.struct.StTaskMetricsData;
import com.xunmeng.basiccomponent.pnet.jni.struct.StTransMetricsData;
import com.xunmeng.basiccomponent.pnet.jni.struct.TDnsType;
import com.xunmeng.basiccomponent.pnet.jni.struct.TLogLevel;
import com.xunmeng.basiccomponent.pnet.jni.struct.TMethodType;
import com.xunmeng.basiccomponent.pnet.jni.struct.TProtocolVersion;
import com.xunmeng.basiccomponent.titan.api.TitanApiRequest;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.StHostByNameFromNovaResult;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.dns.IpControlLogic;
import com.xunmeng.pinduoduo.net_adapter.AbstractMultiActiveAdapter;
import com.xunmeng.pinduoduo.net_adapter.hera.pnet.PnetApiManager;
import com.xunmeng.pinduoduo.net_base.hera.exception.ErrorCodeIOException;
import com.xunmeng.pinduoduo.net_base.hera.model.pnet.PnetDetailModelItem;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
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
import okhttp3.m;
import okhttp3.n;
import okhttp3.v;
import okhttp3.z;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e implements z {
    private static final AtomicBoolean j = new AtomicBoolean(false);
    private static final Object n = new Object();
    private static volatile com.xunmeng.basiccomponent.pnet.f o = null;
    private final n k;
    private final AbstractMultiActiveAdapter l;
    private final com.xunmeng.pinduoduo.net_adapter.a m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static final class b implements com.xunmeng.basiccomponent.pnet.e {

        /* renamed from: a  reason: collision with root package name */
        static final aa f18254a = aa.b("application/json;charset=utf-8");
        final af f;
        final n h;
        HashMap<String, String> i;
        final com.xunmeng.pinduoduo.net_base.hera.model.d k;
        final CountDownLatch g = new CountDownLatch(1);
        a j = new a();
        AtomicBoolean l = new AtomicBoolean(false);
        final long b = System.currentTimeMillis();

        @Override // com.xunmeng.basiccomponent.pnet.e
        public void c(long j, com.xunmeng.basiccomponent.pnet.i iVar, StTaskMetricsData stTaskMetricsData) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000748u\u0005\u0007%d", "0", Long.valueOf(j));
            if (this.l.compareAndSet(false, true)) {
                e.g(this.k);
                e.i(this.k, stTaskMetricsData);
            }
            if (iVar != null) {
                aa aaVar = f18254a;
                ah.a aVar = new ah.a();
                v e = e.e(iVar.d());
                if (e != null) {
                    aVar.u(e);
                    String a2 = e.a(TitanApiRequest.CONTENT_TYPE);
                    if (!TextUtils.isEmpty(a2)) {
                        try {
                            aaVar = aa.b(a2);
                        } catch (Throwable th) {
                            Logger.logE(com.pushsdk.a.d, "\u0005\u0007491\u0005\u0007%s", "0", l.r(th));
                            aaVar = f18254a;
                        }
                    }
                }
                this.j.c = iVar.b;
                this.j.d = false;
                e.h(this.k, iVar.b);
                this.j.f18253a = aVar.v(ai.o(aaVar, -1L, iVar.e())).p(iVar.b).A(System.currentTimeMillis()).n(this.f).o(Protocol.PRIVATE_PROTOCOL).C();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                e.f(this.j.f18253a, this.h);
                com.xunmeng.pinduoduo.net_base.hera.model.d dVar = this.k;
                if (dVar != null) {
                    dVar.aT = SystemClock.elapsedRealtime() - elapsedRealtime;
                }
                if (iVar.b < 200 || iVar.b >= 300) {
                    PnetApiManager.l().i(this.f.j());
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u000749E\u0005\u0007%d\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(j), Integer.valueOf(iVar.b), this.f.j());
            } else {
                PnetApiManager.l().i(this.f.j());
                this.j.d = true;
                this.j.c = -41802L;
                e.h(this.k, -41802);
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074af\u0005\u0007%d\u0005\u0007%s", "0", Long.valueOf(j), this.f.j());
            }
            this.g.countDown();
        }

        @Override // com.xunmeng.basiccomponent.pnet.a
        public void d(long j, StError stError, StTaskMetricsData stTaskMetricsData) {
            boolean z;
            StTransMetricsData stTransMetricsData;
            StTransMetricsData stTransMetricsData2;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074aK\u0005\u0007%d\u0005\u0007%s", "0", Long.valueOf(j), stError);
            if (this.l.compareAndSet(false, true)) {
                e.g(this.k);
                e.i(this.k, stTaskMetricsData);
            }
            if (stError != null) {
                this.j.b = new ErrorCodeIOException(stError.msg, stError.code);
                e.h(this.k, stError.code);
            } else {
                this.j.b = new ErrorCodeIOException("PNetWaitableAdapter:onfail:error is null", -41803);
                e.h(this.k, -41803);
            }
            if (stTaskMetricsData != null && stTaskMetricsData.transfers != null && (stTransMetricsData2 = (StTransMetricsData) l.z(stTaskMetricsData.transfers, l.v(stTaskMetricsData.transfers) - 1)) != null) {
                z = stTransMetricsData2.hasSend;
            } else {
                z = true;
            }
            if (AbTest.instance().isFlowControl("ab_enable_use_pnet_hasSend_60700", false)) {
                if (stTaskMetricsData != null && stTaskMetricsData.transfers != null && (stTransMetricsData = (StTransMetricsData) l.z(stTaskMetricsData.transfers, l.v(stTaskMetricsData.transfers) - 1)) != null) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074ba\u0005\u0007%d\u0005\u0007%s", "0", Boolean.valueOf(stTransMetricsData.hasSend));
                    this.j.d = !z;
                }
            } else {
                this.j.d = false;
            }
            if (z) {
                PnetApiManager.l().i(this.f.j());
            }
            this.g.countDown();
        }

        public a m() throws IOException {
            try {
                if (!this.g.await(32000L, TimeUnit.MILLISECONDS)) {
                    if (this.l.compareAndSet(false, true)) {
                        e.g(this.k);
                    }
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074bF\u0005\u0007%s", "0", this.f.j());
                    this.j.c = -41801L;
                    e.h(this.k, -41801);
                    this.j.d = false;
                    this.j.e = true;
                    this.j.b = new PnetIOException(-41801, "pnet await timeout");
                    PnetApiManager.l().i(this.f.j());
                }
                return this.j;
            } catch (InterruptedException e) {
                throw new IOException("interrupted in PnetApiRespo", e);
            }
        }

        public b(af afVar, HashMap<String, String> hashMap, com.xunmeng.pinduoduo.net_base.hera.model.d dVar, n nVar) {
            this.f = afVar;
            this.i = hashMap;
            this.k = dVar;
            this.h = nVar;
        }

        @Override // com.xunmeng.basiccomponent.pnet.a
        public boolean e(long j, StRequest stRequest, StResponse stResponse, StRequest stRequest2) {
            return com.xunmeng.basiccomponent.pnet.b.a(this, j, stRequest, stResponse, stRequest2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        ah f18253a;
        IOException b;
        long c;
        boolean d;
        boolean e;
        HashMap<String, String> f;

        private a() {
            this.c = -1L;
            this.e = false;
            this.f = new HashMap<>();
        }
    }

    public static v e(HashMap<String, ArrayList<String>> hashMap) {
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

    public static void f(ah ahVar, n nVar) {
        HttpUrl j2;
        List<m> l;
        if (nVar != null && (j2 = ahVar.n().j()) != null && ahVar.v() != null && (l = m.l(j2, ahVar.v())) != null && !l.isEmpty()) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00074aJ\u0005\u0007%s\u0005\u0007%s", "0", j2, l.toString());
            nVar.c(j2, l);
        }
    }

    public static void g(com.xunmeng.pinduoduo.net_base.hera.model.d dVar) {
        if (dVar != null) {
            dVar.O = SystemClock.elapsedRealtime();
        }
    }

    public static void h(com.xunmeng.pinduoduo.net_base.hera.model.d dVar, int i) {
        if (dVar != null) {
            dVar.ah = i;
        }
    }

    public static void i(com.xunmeng.pinduoduo.net_base.hera.model.d dVar, StTaskMetricsData stTaskMetricsData) {
        String str;
        if (dVar != null && stTaskMetricsData != null) {
            com.xunmeng.pinduoduo.net_base.hera.model.pnet.a aVar = new com.xunmeng.pinduoduo.net_base.hera.model.pnet.a();
            if (stTaskMetricsData.extra != null) {
                aVar.b.putAll(stTaskMetricsData.extra);
            }
            if (stTaskMetricsData.values != null) {
                aVar.c.putAll(stTaskMetricsData.values);
            }
            dVar.K = stTaskMetricsData.totalCost;
            if (stTaskMetricsData.transfers != null && l.v(stTaskMetricsData.transfers) > 0) {
                Iterator W = l.W(stTaskMetricsData.transfers);
                while (W.hasNext()) {
                    StTransMetricsData stTransMetricsData = (StTransMetricsData) W.next();
                    if (stTransMetricsData != null) {
                        PnetDetailModelItem pnetDetailModelItem = new PnetDetailModelItem();
                        pnetDetailModelItem.method = stTransMetricsData.method;
                        pnetDetailModelItem.url = stTransMetricsData.url;
                        pnetDetailModelItem.cname = stTransMetricsData.cname;
                        pnetDetailModelItem.ip = stTransMetricsData.ip;
                        pnetDetailModelItem.port = stTransMetricsData.port;
                        pnetDetailModelItem.dnsType = stTransMetricsData.dnsType;
                        pnetDetailModelItem.err = stTransMetricsData.err;
                        pnetDetailModelItem.startForeground = stTransMetricsData.startForeground;
                        pnetDetailModelItem.endForeground = stTransMetricsData.endForeground;
                        pnetDetailModelItem.startNettype = stTransMetricsData.startNettype;
                        pnetDetailModelItem.endNettype = stTransMetricsData.endNettype;
                        pnetDetailModelItem.isChunked = stTransMetricsData.isChunked;
                        pnetDetailModelItem.httpVersion = stTransMetricsData.httpVersion;
                        pnetDetailModelItem.isReuseConn = stTransMetricsData.isReuseConn;
                        pnetDetailModelItem.isReuseTls = stTransMetricsData.isReuseTls;
                        pnetDetailModelItem.isUseProxy = stTransMetricsData.isUseProxy;
                        pnetDetailModelItem.proxyType = stTransMetricsData.proxyType;
                        pnetDetailModelItem.proxyHost = stTransMetricsData.proxyHost;
                        pnetDetailModelItem.proxyPort = stTransMetricsData.proxyPort;
                        pnetDetailModelItem.dnsCost = stTransMetricsData.dnsCost;
                        pnetDetailModelItem.tcpCost = stTransMetricsData.tcpCost;
                        pnetDetailModelItem.tlsCost = stTransMetricsData.tlsCost;
                        pnetDetailModelItem.connCost = stTransMetricsData.connCost;
                        pnetDetailModelItem.packCost = stTransMetricsData.packCost;
                        pnetDetailModelItem.sendCost = stTransMetricsData.sendCost;
                        pnetDetailModelItem.sendBodyCost = stTransMetricsData.sendBodyCost;
                        pnetDetailModelItem.sendHeaderCost = stTransMetricsData.sendHeaderCost;
                        pnetDetailModelItem.sendSize = stTransMetricsData.sendSize;
                        pnetDetailModelItem.sendBodySize = stTransMetricsData.sendBodySize;
                        pnetDetailModelItem.sendHeaderSize = stTransMetricsData.sendHeaderSize;
                        pnetDetailModelItem.transferCost = stTransMetricsData.transferCost;
                        pnetDetailModelItem.recvCost = stTransMetricsData.recvCost;
                        pnetDetailModelItem.recvBodyCost = stTransMetricsData.recvBodyCost;
                        pnetDetailModelItem.recvHeaderCost = stTransMetricsData.recvHeaderCost;
                        pnetDetailModelItem.recvSize = stTransMetricsData.recvSize;
                        pnetDetailModelItem.recvHeaderSize = stTransMetricsData.recvHeaderSize;
                        pnetDetailModelItem.recvBodySize = stTransMetricsData.recvBodySize;
                        pnetDetailModelItem.unpackCost = stTransMetricsData.unpackCost;
                        pnetDetailModelItem.connTotal = stTransMetricsData.connTotal;
                        pnetDetailModelItem.client2conn = stTransMetricsData.client2conn;
                        pnetDetailModelItem.conn2client = stTransMetricsData.conn2client;
                        if (stTransMetricsData.extra != null) {
                            pnetDetailModelItem.extra.putAll(stTransMetricsData.extra);
                        }
                        if (stTransMetricsData.values != null) {
                            pnetDetailModelItem.values.putAll(stTransMetricsData.values);
                        }
                        aVar.f18294a.add(pnetDetailModelItem);
                    }
                }
                PnetDetailModelItem d = aVar.d();
                if (d != null) {
                    str = d.url;
                } else {
                    str = com.pushsdk.a.d;
                }
                dVar.S = str;
                dVar.T = aVar;
            }
        }
    }

    private a p(af afVar, com.xunmeng.pinduoduo.net_base.hera.model.d dVar, com.xunmeng.pinduoduo.net_base.hera.model.c cVar) throws IOException {
        byte[] bArr;
        String str;
        long j2;
        String str2;
        boolean z;
        HashMap hashMap;
        boolean z2;
        List<String> j3;
        String str3;
        boolean z3;
        String str4;
        String str5;
        String str6;
        List arrayList;
        boolean z4;
        int i;
        com.xunmeng.basiccomponent.pnet.f d = d();
        if (d == null) {
            v(dVar);
            Logger.logE(com.pushsdk.a.d, "\u0005\u000748v", "0");
            return null;
        }
        ag p = afVar.p();
        HashMap hashMap2 = new HashMap();
        long j4 = 0;
        if (p != null) {
            okio.c cVar2 = new okio.c();
            p.c(cVar2);
            long c = cVar2.c();
            bArr = new byte[(int) c];
            if (c > 0) {
                cVar2.N(bArr);
            }
            aa a2 = p.a();
            if (a2 != null) {
                str = a2.toString();
            } else {
                Logger.logW(com.pushsdk.a.d, "\u0005\u0007490", "0");
                str = "application/json;charset=utf-8";
            }
            j4 = c;
        } else {
            bArr = new byte[0];
            str = com.pushsdk.a.d;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        af u = u(afVar, this.k);
        if (dVar != null) {
            dVar.aS = SystemClock.elapsedRealtime() - elapsedRealtime;
        }
        HashMap<String, ArrayList<String>> s = s(u);
        HashMap<String, Object> hashMap3 = new HashMap<>();
        if (dVar != null) {
            l.K(hashMap3, StRequest.ExtraDataEnum.RequestDetailModel.value(), dVar);
        }
        ArrayList<String> arrayList2 = new ArrayList<>();
        String a3 = a();
        if (u.j() != null) {
            j2 = j4;
            str2 = u.j().j();
        } else {
            j2 = j4;
            str2 = com.pushsdk.a.d;
        }
        if (!TextUtils.isEmpty(a3) && PnetApiManager.l().n(str2)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            AbstractMultiActiveAdapter abstractMultiActiveAdapter = this.l;
            if (abstractMultiActiveAdapter != null) {
                z3 = abstractMultiActiveAdapter.t(com.xunmeng.pinduoduo.net_base.hera.a.f.b(u.j().toString()));
            } else {
                z3 = false;
            }
            if (z3 && dVar != null && dVar.c != null) {
                if (dVar.c.f18287a != null) {
                    str4 = dVar.c.f18287a;
                } else {
                    str4 = com.pushsdk.a.d;
                }
                if (dVar.c.b != null) {
                    str5 = dVar.c.b;
                } else {
                    str5 = com.pushsdk.a.d;
                }
                if (dVar.c.c != null) {
                    str6 = dVar.c.c;
                } else {
                    str6 = com.pushsdk.a.d;
                }
                if (dVar.c.d != null) {
                    arrayList = dVar.c.d;
                } else {
                    arrayList = new ArrayList();
                }
                List list = arrayList;
                int T = com.xunmeng.basiccomponent.titan.i.T();
                boolean m = IpControlLogic.j().m(a3);
                hashMap = hashMap2;
                if (T != 2 && (T != 3 || !m)) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (z4) {
                    i = 3;
                } else {
                    i = 1;
                }
                StHostByNameFromNovaResult k = com.xunmeng.basiccomponent.b.b.k(false, a3, str4, str5, str6, list, i, z4, true, 1, 0, false, 0, 0, true, true, false, 0, 4);
                if (k != null && k.redirect != null && !k.redirect.isEmpty()) {
                    String str7 = k.redirect;
                    Logger.logD(com.pushsdk.a.d, "\u0005\u0007492\u0005\u0007%s\u0005\u0007%s", "0", k.redirect, dVar.e);
                    if (k.ips != null && !k.ips.isEmpty()) {
                        Logger.logD(com.pushsdk.a.d, "\u0005\u000749B\u0005\u0007%s", "0", k.ips.toString());
                        arrayList2.addAll(k.ips);
                    }
                    a3 = str7;
                }
            } else {
                hashMap = hashMap2;
            }
            z2 = false;
        } else {
            hashMap = hashMap2;
            if (cVar != null && (j3 = cVar.j(u.j().j())) != null && l.u(j3) > 0) {
                arrayList2.addAll(j3);
                Object[] objArr = new Object[2];
                objArr[0] = j3;
                if (dVar != null) {
                    str3 = dVar.e;
                } else {
                    str3 = com.pushsdk.a.d;
                }
                objArr[1] = str3;
                Logger.logI(com.pushsdk.a.d, "\u0005\u000749C\u0005\u0007%s\u0005\u0007%s", "0", objArr);
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2 && dVar != null && dVar.c != null && dVar.c.e != null && !dVar.c.e.isEmpty()) {
                Logger.logD(com.pushsdk.a.d, "\u0005\u000749D\u0005\u0007%s\u0005\u0007%s", "0", dVar.c.e.toString(), dVar.e);
                arrayList2.addAll(dVar.c.e);
            }
        }
        String httpUrl = u.j().toString();
        HashMap hashMap4 = new HashMap();
        l.K(hashMap4, BaseFragment.EXTRA_KEY_SCENE, "pnet");
        com.xunmeng.pinduoduo.net_interface.hera.guard.a.a().monitorBeforeSendRequest(q(s), httpUrl, hashMap4);
        StRequest.Builder timeout = new StRequest.Builder().body(bArr, str).method(r(u.l())).headers(s).extraData(hashMap3).url(httpUrl).certificatePinning(c(u.j().m())).timeout(StQuicConfig.PNET_QUIC_DEFAULT_IDLE_TIMEOUT);
        if (!arrayList2.isEmpty()) {
            timeout.preResolvedIPs(arrayList2);
            timeout.preResolvedIPsSource(z2 ? TDnsType.kDnsType_hardcode : TDnsType.kDnsType_gslb);
        }
        if (z) {
            timeout.extChannelHost(a3);
            timeout.http3(true);
            timeout.extQuicDisable0Rtt(this.m.e(u));
        }
        StRequest build = timeout.build();
        b bVar = new b(u, hashMap, dVar, this.k);
        v(dVar);
        w(dVar);
        if (d.p(build, bVar) > -1) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074ae\u0005\u0007%s\u0005\u0007%d", "0", u.j(), Long.valueOf(j2));
            return bVar.m();
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u000749F", "0");
        return null;
    }

    private Map<String, List<String>> q(HashMap<String, ArrayList<String>> hashMap) {
        if (hashMap != null && !hashMap.isEmpty()) {
            HashMap hashMap2 = new HashMap();
            for (Map.Entry<String, ArrayList<String>> entry : hashMap.entrySet()) {
                if (entry != null && entry.getKey() != null) {
                    l.I(hashMap2, entry.getKey(), entry.getValue());
                }
            }
            return hashMap2;
        }
        return null;
    }

    private TMethodType r(String str) {
        if (l.S("POST", str)) {
            return TMethodType.POST;
        }
        if (l.S("GET", str)) {
            return TMethodType.GET;
        }
        if (l.S("PUT", str)) {
            return TMethodType.PUT;
        }
        if (l.S("PATCH", str)) {
            return TMethodType.PATCH;
        }
        if (l.S("DELETE", str)) {
            return TMethodType.DELETE;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074ag\u0005\u0007%s", "0", str);
        return TMethodType.GET;
    }

    private static HashMap<String, ArrayList<String>> s(af afVar) {
        v m;
        if (afVar != null && (m = afVar.m()) != null) {
            Map<String, List<String>> j2 = m.j();
            HashMap<String, ArrayList<String>> hashMap = new HashMap<>();
            if (j2 != null) {
                for (String str : j2.keySet()) {
                    if (!TextUtils.isEmpty(str) && l.h(j2, str) != null) {
                        l.K(hashMap, str, new ArrayList((Collection) l.h(j2, str)));
                    }
                }
            }
            return hashMap;
        }
        return new HashMap<>();
    }

    private static String t(List<m> list) {
        StringBuilder sb = new StringBuilder();
        int u = l.u(list);
        for (int i = 0; i < u; i++) {
            if (i > 0) {
                sb.append("; ");
            }
            m mVar = (m) l.y(list, i);
            sb.append(mVar.a());
            sb.append('=');
            sb.append(mVar.b());
        }
        return sb.toString();
    }

    private static af u(af afVar, n nVar) {
        if (nVar != null) {
            List<m> d = nVar.d(afVar.j());
            if (!d.isEmpty()) {
                return afVar.t().n("Cookie", t(d)).y();
            }
            return afVar;
        }
        return afVar;
    }

    private static void v(com.xunmeng.pinduoduo.net_base.hera.model.d dVar) {
        if (dVar != null) {
            dVar.I = SystemClock.elapsedRealtime();
        }
    }

    private static void w(com.xunmeng.pinduoduo.net_base.hera.model.d dVar) {
        if (dVar != null) {
            dVar.N = SystemClock.elapsedRealtime();
        }
    }

    private static void x(com.xunmeng.pinduoduo.net_base.hera.model.d dVar) {
        if (dVar != null && dVar.T != null) {
            if (dVar.bg != null && dVar.T.b != null) {
                dVar.bg.putAll(dVar.T.b);
                PnetDetailModelItem d = dVar.T.d();
                if (d != null && d.extra != null) {
                    dVar.bg.putAll(d.extra);
                }
            }
            if (dVar.bh != null && dVar.T.c != null) {
                dVar.bh.putAll(dVar.T.c);
                PnetDetailModelItem d2 = dVar.T.d();
                if (d2 != null && d2.values != null) {
                    dVar.bh.putAll(d2.values);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x021e  */
    @Override // okhttp3.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public okhttp3.ah b(okhttp3.z.a r23) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 554
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.net_adapter.hera.interceptors.e.b(okhttp3.z$a):okhttp3.ah");
    }

    public com.xunmeng.basiccomponent.pnet.f d() {
        if (!com.xunmeng.basiccomponent.pnet.b.b.f2469a) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074aL", "0");
            return null;
        }
        if (o == null) {
            synchronized (n) {
                if (o == null) {
                    HashSet hashSet = new HashSet();
                    hashSet.add(TProtocolVersion.kProtocolHttp1_1);
                    hashSet.add(TProtocolVersion.kProtocolHttp2_0);
                    hashSet.add(TProtocolVersion.kProtocolHttp3);
                    StHttp2Config stHttp2Config = new StHttp2Config();
                    stHttp2Config.enableProtoDebug = false;
                    stHttp2Config.connWindowSize = 10485760;
                    stHttp2Config.streamWindowSize = 2097152;
                    StQuicConfig stQuicConfig = new StQuicConfig();
                    o = new f.a().v(TLogLevel.INFO).x("default").y(hashSet).z(null).w(null).A(true).C(stHttp2Config).D(true).F(stQuicConfig).G(new StH3DowngradeConfig()).H(1).N();
                }
            }
        }
        return o;
    }

    public e(n nVar, AbstractMultiActiveAdapter abstractMultiActiveAdapter, com.xunmeng.pinduoduo.net_adapter.a aVar) {
        this.k = nVar;
        this.l = abstractMultiActiveAdapter;
        if (aVar == null) {
            this.m = new com.xunmeng.pinduoduo.net_adapter.d();
        } else {
            this.m = aVar;
        }
    }

    public boolean c(String str) {
        return false;
    }

    public String a() {
        return com.pushsdk.a.d;
    }
}
