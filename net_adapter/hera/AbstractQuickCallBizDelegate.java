package com.xunmeng.pinduoduo.net_adapter.hera;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.android.efix.d;
import com.android.efix.e;
import com.google.gson.Gson;
import com.xunmeng.basiccomponent.titan.api.TitanApiRequest;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.quickcall.NeedReturnException;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import com.xunmeng.pinduoduo.arch.quickcall.f;
import com.xunmeng.pinduoduo.basekit.http.dns.DomainInfo;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.net_adapter.hera.report.RequestTimeCostMonitor;
import com.xunmeng.pinduoduo.net_base.hera.c;
import com.xunmeng.pinduoduo.net_base.hera.exception.ErrorCodeIOException;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.IOException;
import java.lang.reflect.Type;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.af;
import okhttp3.ah;
import okhttp3.ai;
import okhttp3.v;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class AbstractQuickCallBizDelegate implements com.xunmeng.pinduoduo.arch.quickcall.b.a {
    private static final String TAG = "AbstractQuickCallBizDelegate";
    public static com.android.efix.a efixTag;
    private static Gson gson = new Gson();
    private static final List<Integer> BIZ_ERROR_CODE_SUCC_FROM_SVR = new ArrayList<Integer>() { // from class: com.xunmeng.pinduoduo.net_adapter.hera.AbstractQuickCallBizDelegate.2
        public static com.android.efix.a efixTag;

        {
            add(1000000);
        }
    };

    private static Map<String, String> createResponseHeaderData(v vVar) {
        List list;
        String str;
        e c = d.c(new Object[]{vVar}, null, efixTag, true, 9939);
        if (c.f1422a) {
            return (Map) c.b;
        }
        if (vVar == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        Map<String, List<String>> j = vVar.j();
        if (j != null && !j.isEmpty()) {
            for (String str2 : j.keySet()) {
                if (!TextUtils.isEmpty(str2) && (list = (List) l.h(j, str2)) != null && l.u(list) > 0 && (str = (String) l.y(list, 0)) != null) {
                    l.I(hashMap, str2, str);
                }
            }
        }
        return hashMap;
    }

    private f parseResponse(ah ahVar, Type type, HttpError httpError, Map<String, Object> map, com.xunmeng.pinduoduo.net_base.hera.model.d dVar) throws IOException {
        Object obj;
        String str;
        Gson gson2;
        e c = d.c(new Object[]{ahVar, type, httpError, map, dVar}, this, efixTag, false, 9932);
        if (c.f1422a) {
            return (f) c.b;
        }
        if (type != f.class) {
            try {
                ai x = ahVar.x();
                if (type != ai.class && type != ah.class) {
                    ahVar = ahVar.y().v(new QuickCall.d(x.a(), x.b())).C();
                }
                ah ahVar2 = ahVar;
                v vVar = null;
                if (!ahVar2.q()) {
                    str = x.l();
                    obj = null;
                } else {
                    Object fromJson = x;
                    if (type != ai.class) {
                        if (type == ah.class) {
                            obj = ahVar2;
                        } else if (type != null && "byte[]".equals(type.toString())) {
                            fromJson = x.j();
                        } else {
                            if (ahVar2.p() != 204 && ahVar2.p() != 205 && type != Void.class) {
                                String l = x.l();
                                if (type == String.class) {
                                    fromJson = l;
                                } else if (type == JSONObject.class) {
                                    obj = new JSONObject(l);
                                } else if (type == JSONArray.class) {
                                    obj = new JSONArray(l);
                                } else {
                                    if (c.c()) {
                                        gson2 = JSONFormatUtils.getGson();
                                    } else {
                                        gson2 = gson;
                                    }
                                    fromJson = gson2.fromJson(l, type);
                                }
                            }
                            x.close();
                            obj = null;
                            str = null;
                        }
                        str = null;
                    }
                    obj = fromJson;
                    str = null;
                }
                if (ahVar2 != null) {
                    vVar = ahVar2.v();
                }
                return new f(ahVar2, obj, str, httpError, map, new com.xunmeng.pinduoduo.basekit.http.c.a(createResponseHeaderData(vVar), map, httpError, dVar));
            } catch (Throwable th) {
                throw new IOException(th);
            }
        }
        throw new IllegalArgumentException("Can't use generic type of <Response>, maybe you need <okhttp3.Response> ?");
    }

    private final HttpError tryParse2realHttpError(String str) {
        Gson gson2;
        Class<HttpError> cls;
        e c = d.c(new Object[]{str}, this, efixTag, false, 9942);
        if (c.f1422a) {
            return (HttpError) c.b;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!TextUtils.isEmpty(str) && str.contains(Consts.ERRPR_CODE) && (str.contains(Consts.ERROR_MSG) || str.contains("verify_auth_token"))) {
            try {
                if (c.c()) {
                    gson2 = JSONFormatUtils.getGson();
                    cls = HttpError.class;
                } else {
                    gson2 = gson;
                    cls = HttpError.class;
                }
                HttpError httpError = (HttpError) gson2.fromJson(str, (Class<Object>) cls);
                if (httpError == null || httpError.getError_code() == 0 || BIZ_ERROR_CODE_SUCC_FROM_SVR.contains(Integer.valueOf(httpError.getError_code()))) {
                    return null;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u000748f\u0005\u0007%s", "0", httpError.toString());
                return httpError;
            } catch (Throwable unused) {
            }
        }
        Logger.logD(com.pushsdk.a.d, "\u0005\u000748g\u0005\u0007%d", "0", Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
        return null;
    }

    @Override // com.xunmeng.pinduoduo.arch.quickcall.b.a
    public void checkTagIllegalOrNot(Object obj) {
        if (d.c(new Object[]{obj}, this, efixTag, false, 9945).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.arch.quickcall.b.b.a(this, obj);
    }

    @Override // com.xunmeng.pinduoduo.arch.quickcall.b.a
    public boolean debugToolisReady() {
        e c = d.c(new Object[0], this, efixTag, false, 9953);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.arch.quickcall.b.b.f(this);
    }

    @Override // com.xunmeng.pinduoduo.arch.quickcall.b.a
    public boolean enableUsePnetFeatureInDebugTool() {
        e c = d.c(new Object[0], this, efixTag, false, 9954);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.arch.quickcall.b.b.g(this);
    }

    @Override // com.xunmeng.pinduoduo.arch.quickcall.b.a
    public boolean getLiteAb(String str, boolean z) {
        e c = d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 9944);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue(str, z);
    }

    @Override // com.xunmeng.pinduoduo.arch.quickcall.b.a
    public String getShardValueFromshardKey(String str) {
        e c = d.c(new Object[]{str}, this, efixTag, false, 9950);
        if (c.f1422a) {
            return (String) c.b;
        }
        return com.xunmeng.pinduoduo.arch.quickcall.b.b.d(this, str);
    }

    @Override // com.xunmeng.pinduoduo.arch.quickcall.b.a
    public final List<String> lookupIpForHost(String str) throws UnknownHostException {
        e c = d.c(new Object[]{str}, this, efixTag, false, 9940);
        if (c.f1422a) {
            return (List) c.b;
        }
        DomainInfo n = com.xunmeng.pinduoduo.basekit.http.dns.a.d().n(str);
        if (n != null && n.ip != null && !n.ip.isEmpty()) {
            return n.ip;
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.arch.quickcall.b.a
    public final void qcRequestEnd(String str, com.xunmeng.pinduoduo.net_base.hera.model.d dVar) {
        if (d.c(new Object[]{str, dVar}, this, efixTag, false, 9941).f1422a) {
            return;
        }
        RequestTimeCostMonitor.j().n(str, dVar);
    }

    @Override // com.xunmeng.pinduoduo.arch.quickcall.b.a
    public void tryAsynInitPnetOnlyOnce() {
        if (d.c(new Object[0], this, efixTag, false, 9952).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.arch.quickcall.b.b.e(this);
    }

    @Override // com.xunmeng.pinduoduo.arch.quickcall.b.a
    public void wrapAntiToken(af.a aVar, af afVar, boolean z) {
        if (d.c(new Object[]{aVar, afVar, new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 9946).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.arch.quickcall.b.b.b(this, aVar, afVar, z);
    }

    @Override // com.xunmeng.pinduoduo.arch.quickcall.b.a
    public void wrapSignature(af.a aVar, af afVar) {
        if (d.c(new Object[]{aVar, afVar}, this, efixTag, false, 9948).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.arch.quickcall.b.b.c(this, aVar, afVar);
    }

    @Override // com.xunmeng.pinduoduo.arch.quickcall.b.a
    public final f processResponse(ah ahVar, Type type, final QuickCall quickCall) throws NeedReturnException, IOException {
        String str;
        boolean z;
        HttpError httpError;
        String str2;
        com.xunmeng.pinduoduo.net_adapter.hera.specialcode.a a2;
        String str3;
        e c = d.c(new Object[]{ahVar, type, quickCall}, this, efixTag, false, 9931);
        if (c.f1422a) {
            return (f) c.b;
        }
        String str4 = com.pushsdk.a.d;
        if (quickCall != null && type != null && ahVar != null) {
            boolean C = quickCall.C();
            int p = ahVar.p();
            ahVar.v();
            af n = ahVar.n();
            quickCall.r();
            com.xunmeng.pinduoduo.net_base.hera.model.d b = com.xunmeng.pinduoduo.arch.quickcall.a.b.b(n);
            if (n != null && n.j() != null) {
                str = n.j().toString();
            } else {
                str = com.pushsdk.a.d;
            }
            String t = ahVar.t(TitanApiRequest.CONTENT_TYPE);
            if (t == null) {
                t = com.pushsdk.a.d;
            }
            if (!t.contains(TitanApiRequest.OCTET_STREAM) && !t.contains("video/") && !t.contains("image/")) {
                z = true;
            } else {
                z = false;
            }
            if (z && !C) {
                try {
                    str3 = ahVar.w(Long.MAX_VALUE).l();
                } catch (Throwable th) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000747F\u0005\u0007%s", "0", l.r(th));
                    str3 = com.pushsdk.a.d;
                }
                str2 = str3;
                httpError = tryParse2realHttpError(str3);
            } else {
                httpError = null;
                str2 = com.pushsdk.a.d;
            }
            HashMap hashMap = new HashMap();
            if (!C && ahVar.q()) {
                try {
                    if (!TextUtils.isEmpty(str)) {
                        fillExtraInfo(hashMap, str, p);
                    }
                } catch (Exception e) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u0007487\u0005\u0007%s", "0", Log.getStackTraceString(e));
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            final f parseResponse = parseResponse(ahVar, type, httpError, hashMap, b);
            if (b != null) {
                b.ae = SystemClock.elapsedRealtime() - elapsedRealtime;
            }
            if (httpError != null && httpError.getError_code() != 0) {
                str4 = p + "#" + httpError.getError_code();
            }
            if (!C && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str4) && (a2 = com.xunmeng.pinduoduo.net_adapter.hera.specialcode.b.a(str4)) != null) {
                final boolean D = quickCall.D();
                if (a2.a(ahVar, quickCall, str2, new com.xunmeng.pinduoduo.net_adapter.hera.specialcode.c() { // from class: com.xunmeng.pinduoduo.net_adapter.hera.AbstractQuickCallBizDelegate.1

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f18242a;

                    @Override // com.xunmeng.pinduoduo.net_adapter.hera.specialcode.c
                    public void f(QuickCall quickCall2) {
                        QuickCall.b q;
                        if (!d.c(new Object[]{quickCall2}, this, f18242a, false, 9924).f1422a && quickCall2 != null && (q = quickCall.q()) != null) {
                            quickCall2.w(q);
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.net_adapter.hera.specialcode.c
                    public void g(final boolean z2, final ErrorCodeIOException errorCodeIOException) {
                        if (d.c(new Object[]{new Byte(z2 ? (byte) 1 : (byte) 0), errorCodeIOException}, this, f18242a, false, 9925).f1422a) {
                            return;
                        }
                        if (D) {
                            HandlerBuilder.getMainHandler(ThreadBiz.Network).post("CquickCallBizLogicDelegate#notifyFail", new Runnable() { // from class: com.xunmeng.pinduoduo.net_adapter.hera.AbstractQuickCallBizDelegate.1.1

                                /* renamed from: a  reason: collision with root package name */
                                public static com.android.efix.a f18243a;

                                @Override // java.lang.Runnable
                                public void run() {
                                    QuickCall.b q;
                                    if (!d.c(new Object[0], this, f18243a, false, 9922).f1422a && (q = quickCall.q()) != null) {
                                        if (z2) {
                                            q.onResponse(parseResponse);
                                        } else {
                                            q.onFailure(errorCodeIOException);
                                        }
                                    }
                                }
                            });
                        } else {
                            ThreadPool.getInstance().ioTask(ThreadBiz.Network, "CquickCallBizLogicDelegate#notifyFail", new Runnable() { // from class: com.xunmeng.pinduoduo.net_adapter.hera.AbstractQuickCallBizDelegate.1.2

                                /* renamed from: a  reason: collision with root package name */
                                public static com.android.efix.a f18244a;

                                @Override // java.lang.Runnable
                                public void run() {
                                    QuickCall.b q;
                                    if (!d.c(new Object[0], this, f18244a, false, 9923).f1422a && (q = quickCall.q()) != null) {
                                        if (z2) {
                                            q.onResponse(parseResponse);
                                        } else {
                                            q.onFailure(errorCodeIOException);
                                        }
                                    }
                                }
                            });
                        }
                    }
                })) {
                    throw new NeedReturnException("hitAutoRetryVerifyLogic in assembleResponse");
                }
            }
            return parseResponse;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000747y", "0");
        return null;
    }

    public void fillExtraInfo(Map<String, Object> map, String str, int i) {
    }
}
