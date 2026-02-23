package com.xunmeng.pinduoduo.lego.v8.g;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.lego.v8.core.ai;
import com.xunmeng.pinduoduo.lego.v8.g.l;
import com.xunmeng.pinduoduo.lego.v8.utils.promise.LePromise;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class l {
    private static a n;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.lego.v8.g.l$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass3 implements com.xunmeng.pinduoduo.lego.v8.utils.promise.p {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.xunmeng.el.v8.core.f f16883a;
        final /* synthetic */ com.xunmeng.pinduoduo.lego.v8.core.c b;
        final /* synthetic */ Parser.Node d;
        final /* synthetic */ JSONObject e;
        final /* synthetic */ String f;
        final /* synthetic */ boolean g;

        AnonymousClass3(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar, Parser.Node node, JSONObject jSONObject, String str, boolean z) {
            this.f16883a = fVar;
            this.b = cVar;
            this.d = node;
            this.e = jSONObject;
            this.f = str;
            this.g = z;
        }

        @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.p
        public void c(final LePromise lePromise) {
            try {
                final d dVar = new d() { // from class: com.xunmeng.pinduoduo.lego.v8.g.l.3.1
                    @Override // com.xunmeng.pinduoduo.lego.v8.g.l.d
                    public void e(List<Parser.Node> list) {
                        if (AnonymousClass3.this.f16883a == null) {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00073ND", "0");
                        } else if (AnonymousClass3.this.f16883a.q) {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00073NT", "0");
                        } else {
                            lePromise.g(com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0));
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.lego.v8.g.l.d
                    public void f(List<Parser.Node> list) {
                        if (AnonymousClass3.this.f16883a == null) {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00073NU", "0");
                        } else if (AnonymousClass3.this.f16883a.q) {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00073NV", "0");
                        } else {
                            lePromise.h(com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0));
                            try {
                                try {
                                    StringBuilder sb = new StringBuilder();
                                    HashMap<Parser.Node, Parser.Node> hashMap = list.get(0).getHashMap();
                                    Parser.Node node = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, new Parser.Node("ok"));
                                    if (node != null) {
                                        sb.append("ok=");
                                        sb.append(node.toBool());
                                    }
                                    Parser.Node node2 = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, new Parser.Node("status"));
                                    if (node2 != null) {
                                        sb.append(",status=");
                                        sb.append(node2.toInt());
                                    }
                                    Parser.Node node3 = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, new Parser.Node("statusText"));
                                    if (node3 != null) {
                                        sb.append(",statusText=");
                                        sb.append(node3.getString());
                                    }
                                    Parser.Node node4 = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, new Parser.Node(PayChannel.IconContentVO.TYPE_TEXT));
                                    if (node4 != null) {
                                        sb.append(",text=");
                                        sb.append(node4.getString());
                                    }
                                    ErrorReportParams.a aVar = new ErrorReportParams.a();
                                    ErrorReportParams.a aVar2 = new ErrorReportParams.a();
                                    aVar.q(100032);
                                    com.xunmeng.pinduoduo.lego.v8.core.a bz = AnonymousClass3.this.b.bz();
                                    if (bz instanceof ai) {
                                        aVar2.q(((ai) bz).t());
                                    }
                                    String sb2 = sb.toString();
                                    if (!TextUtils.isEmpty(sb2)) {
                                        aVar.p(sb2);
                                        aVar2.p(sb2);
                                    }
                                    Object cl = AnonymousClass3.this.b.cl("routerUrl");
                                    if ((cl instanceof String) && !TextUtils.isEmpty((String) cl)) {
                                        aVar.v((String) cl);
                                        aVar2.v((String) cl);
                                    }
                                    if (AnonymousClass3.this.d.t == 2) {
                                        aVar.l(AnonymousClass3.this.d.getString());
                                        aVar2.l(AnonymousClass3.this.d.getString());
                                    } else {
                                        HashMap hashMap2 = new HashMap();
                                        String optString = AnonymousClass3.this.e.optString("method");
                                        if (!TextUtils.isEmpty(optString)) {
                                            hashMap2.put("method", optString);
                                        }
                                        String optString2 = AnonymousClass3.this.e.optString("body");
                                        if (!TextUtils.isEmpty(optString2)) {
                                            hashMap2.put("body", optString2);
                                        }
                                        JSONObject optJSONObject = AnonymousClass3.this.e.optJSONObject("headers");
                                        if (optJSONObject != null) {
                                            String jSONObject = optJSONObject.toString();
                                            if (!TextUtils.isEmpty(jSONObject)) {
                                                hashMap2.put("headers", jSONObject);
                                            }
                                        }
                                        if (AnonymousClass3.this.e.has("requestTimeout")) {
                                            hashMap2.put("requestTimeout", Long.toString(AnonymousClass3.this.e.optLong("requestTimeout", -1L)));
                                        }
                                        Map<String, String> a2 = com.xunmeng.pinduoduo.lego.v8.core.b.a(hashMap2, AnonymousClass3.this.b);
                                        aVar.B(a2);
                                        aVar2.B(a2);
                                    }
                                    ITracker.PMMReport().errorReport(aVar.F());
                                    ITracker.PMMReport().errorReport(aVar2.F());
                                } catch (Throwable unused) {
                                    com.xunmeng.pinduoduo.lego.log.d.b("FetchHandler", "fetchPromise fail");
                                    AnonymousClass3.this.b.bz().f(AnonymousClass3.this.b, AnonymousClass3.this.b.bI(), 1002, "fetchPromise fail");
                                }
                            } catch (Throwable unused2) {
                            }
                        }
                    }
                };
                if (!TextUtils.isEmpty(this.f) && this.b.cD().containsKey(this.f)) {
                    final com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.b;
                    this.b.cD().remove(this.f).m(new com.xunmeng.pinduoduo.lego.v8.utils.promise.t(cVar, dVar) { // from class: com.xunmeng.pinduoduo.lego.v8.g.p
                        private final com.xunmeng.pinduoduo.lego.v8.core.c b;
                        private final l.d c;

                        @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.t
                        public void a(Object obj) {
                            l.AnonymousClass3.i(this.b, this.c, obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = cVar;
                            this.c = dVar;
                        }
                    }, new com.xunmeng.pinduoduo.lego.v8.utils.promise.t(dVar) { // from class: com.xunmeng.pinduoduo.lego.v8.g.q
                        private final l.d b;

                        @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.t
                        public void a(Object obj) {
                            this.b.f((List) obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = dVar;
                        }
                    });
                } else {
                    l.j(this.e, dVar, this.g);
                }
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void i(com.xunmeng.pinduoduo.lego.v8.core.c cVar, d dVar, Object obj) {
            c cVar2 = (c) obj;
            cVar.by().aA(cVar2.b);
            dVar.e(cVar2.f16886a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.lego.v8.g.l$4  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass4 extends CMTCallback<String> {

        /* renamed from: a  reason: collision with root package name */
        Map<String, Float> f16885a = new LinkedHashMap();
        final /* synthetic */ String b;
        final /* synthetic */ long c;
        final /* synthetic */ String d;
        final /* synthetic */ boolean e;
        final /* synthetic */ d f;

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
            JSONObject jSONObject;
            JSONObject jSONObject2 = null;
            try {
                jSONObject = new JSONObject();
            } catch (JSONException e) {
                e = e;
            }
            try {
                boolean z = false;
                if (this.e) {
                    jSONObject.put("body", com.xunmeng.pinduoduo.aop_defensor.k.a(com.xunmeng.pinduoduo.aop_defensor.h.h("{\"value\": %s}", str)).opt("value"));
                } else {
                    jSONObject.put("body", com.xunmeng.pinduoduo.aop_defensor.k.a(str));
                }
                if (i == 200) {
                    z = true;
                }
                jSONObject.put("ok", z);
                jSONObject.put("status", i);
                jSONObject.put("statusText", httpError.getError_msg());
                jSONObject.put(PayChannel.IconContentVO.TYPE_TEXT, str);
            } catch (JSONException e2) {
                e = e2;
                jSONObject2 = jSONObject;
                ThrowableExtension.printStackTrace(e);
                jSONObject = jSONObject2;
                final ArrayList arrayList = new ArrayList();
                arrayList.add(com.xunmeng.el.v8.c.a.d(jSONObject));
                com.xunmeng.pinduoduo.lego.log.d.b("Lego-fetchHandler", "onResponseFailure" + httpError.getError_msg());
                ThreadPool threadPool = ThreadPool.getInstance();
                ThreadBiz threadBiz = ThreadBiz.Lego;
                final d dVar = this.f;
                threadPool.uiTask(threadBiz, "FetchHandler#onErrorWithOriginResponse", new Runnable(dVar, arrayList) { // from class: com.xunmeng.pinduoduo.lego.v8.g.s

                    /* renamed from: a  reason: collision with root package name */
                    private final l.d f16889a;
                    private final List b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f16889a.f(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f16889a = dVar;
                        this.b = arrayList;
                    }
                });
            }
            final List arrayList2 = new ArrayList();
            arrayList2.add(com.xunmeng.el.v8.c.a.d(jSONObject));
            com.xunmeng.pinduoduo.lego.log.d.b("Lego-fetchHandler", "onResponseFailure" + httpError.getError_msg());
            ThreadPool threadPool2 = ThreadPool.getInstance();
            ThreadBiz threadBiz2 = ThreadBiz.Lego;
            final d dVar2 = this.f;
            threadPool2.uiTask(threadBiz2, "FetchHandler#onErrorWithOriginResponse", new Runnable(dVar2, arrayList2) { // from class: com.xunmeng.pinduoduo.lego.v8.g.s

                /* renamed from: a  reason: collision with root package name */
                private final l.d f16889a;
                private final List b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16889a.f(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16889a = dVar2;
                    this.b = arrayList2;
                }
            });
        }

        AnonymousClass4(String str, long j, String str2, boolean z, d dVar) {
            this.b = str;
            this.c = j;
            this.d = str2;
            this.e = z;
            this.f = dVar;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: g */
        public String parseResponseStringWrapper(String str) throws Throwable {
            if (!TextUtils.isEmpty(this.b)) {
                Map<String, Float> map = this.f16885a;
                map.put("ssr_rt_" + this.b, Float.valueOf((float) (SystemClock.elapsedRealtime() - this.c)));
            }
            return (String) super.parseResponseStringWrapper(str);
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: h */
        public void onResponseSuccess(int i, String str) {
            com.xunmeng.pinduoduo.lego.log.d.h("Lego-fetchHandler", "onResponseSuccess  " + this.d);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            JSONObject jSONObject = new JSONObject();
            try {
                boolean z = false;
                if (this.e) {
                    jSONObject.put("body", com.xunmeng.pinduoduo.aop_defensor.k.a(com.xunmeng.pinduoduo.aop_defensor.h.h("{\"value\": %s}", str)).opt("value"));
                } else {
                    jSONObject.put("body", com.xunmeng.pinduoduo.aop_defensor.k.a(str));
                }
                if (i == 200) {
                    z = true;
                }
                jSONObject.put("ok", z);
                jSONObject.put("status", i);
                jSONObject.put(PayChannel.IconContentVO.TYPE_TEXT, str);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
            if (!TextUtils.isEmpty(this.b)) {
                Map<String, Float> map = this.f16885a;
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "ssr_json_parse_" + this.b, Float.valueOf((float) (SystemClock.elapsedRealtime() - elapsedRealtime)));
            }
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            final ArrayList arrayList = new ArrayList();
            arrayList.add(com.xunmeng.el.v8.c.a.d(jSONObject));
            if (!TextUtils.isEmpty(this.b)) {
                Map<String, Float> map2 = this.f16885a;
                com.xunmeng.pinduoduo.aop_defensor.l.I(map2, "ssr_model_parse_" + this.b, Float.valueOf((float) (SystemClock.elapsedRealtime() - elapsedRealtime2)));
            }
            final long elapsedRealtime3 = SystemClock.elapsedRealtime();
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.Lego;
            final String str2 = this.b;
            final d dVar = this.f;
            threadPool.uiTask(threadBiz, "FetchHandler#onResponseSuccess", new Runnable(this, str2, elapsedRealtime3, dVar, arrayList) { // from class: com.xunmeng.pinduoduo.lego.v8.g.r

                /* renamed from: a  reason: collision with root package name */
                private final l.AnonymousClass4 f16888a;
                private final String b;
                private final long c;
                private final l.d d;
                private final List e;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16888a.k(this.b, this.c, this.d, this.e);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16888a = this;
                    this.b = str2;
                    this.c = elapsedRealtime3;
                    this.d = dVar;
                    this.e = arrayList;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            String str;
            JSONObject jSONObject;
            JSONException e;
            StringBuilder sb = new StringBuilder();
            sb.append("onFailure[Exception]=");
            if (exc != null) {
                str = com.xunmeng.pinduoduo.aop_defensor.l.s(exc);
            } else {
                str = com.pushsdk.a.d;
            }
            sb.append(str);
            com.xunmeng.pinduoduo.lego.log.d.b("Lego-fetchHandler", sb.toString());
            try {
                jSONObject = new JSONObject();
            } catch (JSONException e2) {
                jSONObject = null;
                e = e2;
            }
            try {
                jSONObject.put("body", (Object) null);
                jSONObject.put("ok", false);
                jSONObject.put("status", -1);
                jSONObject.put("statusText", "NetWorkError");
                jSONObject.put(PayChannel.IconContentVO.TYPE_TEXT, com.pushsdk.a.d);
            } catch (JSONException e3) {
                e = e3;
                ThrowableExtension.printStackTrace(e);
                final ArrayList arrayList = new ArrayList();
                arrayList.add(com.xunmeng.el.v8.c.a.d(jSONObject));
                ThreadPool threadPool = ThreadPool.getInstance();
                ThreadBiz threadBiz = ThreadBiz.Lego;
                final d dVar = this.f;
                threadPool.uiTask(threadBiz, "FetchHandler#onFailure", new Runnable(dVar, arrayList) { // from class: com.xunmeng.pinduoduo.lego.v8.g.t

                    /* renamed from: a  reason: collision with root package name */
                    private final l.d f16890a;
                    private final List b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f16890a.f(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f16890a = dVar;
                        this.b = arrayList;
                    }
                });
            }
            final List arrayList2 = new ArrayList();
            arrayList2.add(com.xunmeng.el.v8.c.a.d(jSONObject));
            ThreadPool threadPool2 = ThreadPool.getInstance();
            ThreadBiz threadBiz2 = ThreadBiz.Lego;
            final d dVar2 = this.f;
            threadPool2.uiTask(threadBiz2, "FetchHandler#onFailure", new Runnable(dVar2, arrayList2) { // from class: com.xunmeng.pinduoduo.lego.v8.g.t

                /* renamed from: a  reason: collision with root package name */
                private final l.d f16890a;
                private final List b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16890a.f(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16890a = dVar2;
                    this.b = arrayList2;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void k(String str, long j, d dVar, List list) {
            if (!TextUtils.isEmpty(str)) {
                Map<String, Float> map = this.f16885a;
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "ssr_thread_delay_" + str, Float.valueOf((float) (SystemClock.elapsedRealtime() - j)));
            }
            if (dVar instanceof b) {
                ((b) dVar).c(list, this.f16885a);
            } else {
                dVar.e(list);
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        boolean a(JSONObject jSONObject, d dVar, String str);
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    interface b extends d {
        void c(List<Parser.Node> list, Map<String, Float> map);
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface d {
        void e(List<Parser.Node> list);

        void f(List<Parser.Node> list);
    }

    public static Parser.Node a(ArrayList<Parser.Node> arrayList, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) throws Exception {
        return c(arrayList, fVar, cVar, false);
    }

    public static Parser.Node b(ArrayList<Parser.Node> arrayList, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) throws Exception {
        return c(arrayList, fVar, cVar, true);
    }

    public static Parser.Node d(List<Parser.Node> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) throws Exception {
        return f(list, fVar, cVar, false);
    }

    public static Parser.Node e(List<Parser.Node> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) throws Exception {
        return f(list, fVar, cVar, true);
    }

    public static Parser.Node g(ArrayList<Parser.Node> arrayList, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) throws Exception {
        return i(arrayList, fVar, cVar, false);
    }

    public static Parser.Node h(ArrayList<Parser.Node> arrayList, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) throws Exception {
        return i(arrayList, fVar, cVar, true);
    }

    public static void j(JSONObject jSONObject, d dVar, boolean z) {
        p(jSONObject, dVar, null, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void p(JSONObject jSONObject, d dVar, String str, boolean z) {
        a aVar;
        if (com.xunmeng.pinduoduo.lego.dependency.a.g().e() && (aVar = n) != null) {
            if (aVar.a(jSONObject, dVar, str)) {
                return;
            }
        }
        String optString = jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
        String optString2 = jSONObject.optString("method");
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(optString2, com.pushsdk.a.d)) {
            optString2 = null;
        }
        String optString3 = jSONObject.optString("body");
        boolean optBoolean = jSONObject.optBoolean("force_anti_token");
        jSONObject.optBoolean("encode_resp", true);
        HashMap<String, String> b2 = com.xunmeng.pinduoduo.aj.c.b();
        JSONObject optJSONObject = jSONObject.optJSONObject("headers");
        if (optJSONObject != null) {
            b2.putAll(JSONFormatUtils.json2Map(optJSONObject));
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(b2, "p-lego", "1");
        if (NewAppConfig.d()) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(b2, "X-Canary-Staging", "1");
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(b2, "lego-cookie", com.xunmeng.pinduoduo.lego.dependency.a.g().ax());
        if (q(optString)) {
            optString = com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.b) + optString;
        }
        long j = -1;
        if (jSONObject.has("requestTimeout")) {
            j = jSONObject.optLong("requestTimeout", -1L);
        }
        HttpCall.get().callbackOnMain(false).method(optString2).url(optString).header(b2).params(optString3).forceAntiToken(optBoolean).callback(new AnonymousClass4(str, SystemClock.elapsedRealtime(), optString, z, dVar)).requestTimeout(j).build().execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        List<Parser.Node> f16886a;
        Map<String, Float> b;

        private c(List<Parser.Node> list, Map<String, Float> map) {
            this.f16886a = list;
            this.b = map;
        }
    }

    public static Parser.Node c(ArrayList<Parser.Node> arrayList, final com.xunmeng.el.v8.core.f fVar, final com.xunmeng.pinduoduo.lego.v8.core.c cVar, boolean z) throws Exception {
        JSONObject jSONObject = new JSONObject();
        Parser.Node node = arrayList.get(0);
        if (node.t == 2) {
            jSONObject.putOpt(BaseFragment.EXTRA_KEY_PUSH_URL, node.getString());
        } else {
            jSONObject = (JSONObject) com.xunmeng.el.v8.c.a.a(node);
        }
        String o = o(jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL));
        final Parser.Node node2 = arrayList.get(1);
        final Parser.Node node3 = arrayList.get(2);
        final d dVar = new d() { // from class: com.xunmeng.pinduoduo.lego.v8.g.l.1
            @Override // com.xunmeng.pinduoduo.lego.v8.g.l.d
            public void e(List<Parser.Node> list) {
                try {
                    com.xunmeng.el.v8.core.f.this.P(node2, list);
                } catch (Exception e) {
                    com.xunmeng.pinduoduo.lego.v8.utils.d bw = cVar.bw();
                    bw.e("Lego-fetchHandler", "onResponseSuccess[Exception]" + com.xunmeng.pinduoduo.aop_defensor.l.s(e));
                }
            }

            @Override // com.xunmeng.pinduoduo.lego.v8.g.l.d
            public void f(List<Parser.Node> list) {
                try {
                    com.xunmeng.el.v8.core.f.this.P(node3, list);
                } catch (Exception e) {
                    com.xunmeng.pinduoduo.lego.v8.utils.d bw = cVar.bw();
                    bw.e("Lego-fetchHandler", "onResponseFailure[Exception]" + com.xunmeng.pinduoduo.aop_defensor.l.s(e));
                }
            }
        };
        if (!TextUtils.isEmpty(o) && cVar.cD().containsKey(o)) {
            cVar.cD().remove(o).m(new com.xunmeng.pinduoduo.lego.v8.utils.promise.t(cVar, dVar) { // from class: com.xunmeng.pinduoduo.lego.v8.g.m
                private final com.xunmeng.pinduoduo.lego.v8.core.c b;
                private final l.d c;

                @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.t
                public void a(Object obj) {
                    l.m(this.b, this.c, obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = cVar;
                    this.c = dVar;
                }
            }, new com.xunmeng.pinduoduo.lego.v8.utils.promise.t(dVar) { // from class: com.xunmeng.pinduoduo.lego.v8.g.n
                private final l.d b;

                @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.t
                public void a(Object obj) {
                    this.b.f((List) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = dVar;
                }
            });
        } else {
            j(jSONObject, dVar, z);
        }
        return Parser.Node.undefinedNode();
    }

    public static Parser.Node f(List<Parser.Node> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar, final boolean z) throws Exception {
        final JSONObject jSONObject = new JSONObject();
        Parser.Node node = list.get(0);
        if (node.t == 2) {
            jSONObject.putOpt(BaseFragment.EXTRA_KEY_PUSH_URL, node.getString());
        } else {
            jSONObject = (JSONObject) com.xunmeng.el.v8.c.a.a(node);
        }
        final String o = o(jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL));
        if (TextUtils.isEmpty(o)) {
            com.xunmeng.pinduoduo.lego.log.d.f("Lego-fetchHandler", "prefetch: empty id, ignored: " + jSONObject.toString());
            return Parser.Node.undefinedNode();
        }
        cVar.cD().put(o, LePromise.r(new com.xunmeng.pinduoduo.lego.v8.utils.promise.p(jSONObject, o, z) { // from class: com.xunmeng.pinduoduo.lego.v8.g.o

            /* renamed from: a  reason: collision with root package name */
            private final JSONObject f16887a;
            private final String b;
            private final boolean d;

            @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.p
            public void c(LePromise lePromise) {
                l.p(this.f16887a, new l.b() { // from class: com.xunmeng.pinduoduo.lego.v8.g.l.2
                    @Override // com.xunmeng.pinduoduo.lego.v8.g.l.b
                    public void c(List<Parser.Node> list2, Map<String, Float> map) {
                        LePromise.this.g(new c(list2, map));
                        com.xunmeng.pinduoduo.lego.log.d.f("Lego-fetchHandler", com.xunmeng.pinduoduo.aop_defensor.h.h("prefetch onSuccess: %s, params: %s", r2, list2.toString()));
                    }

                    @Override // com.xunmeng.pinduoduo.lego.v8.g.l.d
                    public void f(List<Parser.Node> list2) {
                        LePromise.this.h(list2);
                        com.xunmeng.pinduoduo.lego.log.d.b("Lego-fetchHandler", com.xunmeng.pinduoduo.aop_defensor.h.h("prefetch onError: %s, params: %s", r2, list2.toString()));
                    }

                    @Override // com.xunmeng.pinduoduo.lego.v8.g.l.d
                    public void e(List<Parser.Node> list2) {
                    }
                }, this.b, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16887a = jSONObject;
                this.b = o;
                this.d = z;
            }
        }));
        com.xunmeng.pinduoduo.lego.log.d.f("Lego-fetchHandler", String.format("prefetch execute done: %s, params: %s", o, jSONObject.toString()));
        return Parser.Node.undefinedNode();
    }

    public static Parser.Node i(ArrayList<Parser.Node> arrayList, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar, boolean z) throws Exception {
        JSONObject jSONObject = new JSONObject();
        Parser.Node node = arrayList.get(0);
        if (node.t == 2) {
            jSONObject.putOpt(BaseFragment.EXTRA_KEY_PUSH_URL, node.getString());
        } else {
            jSONObject = (JSONObject) com.xunmeng.el.v8.c.a.a(node);
        }
        JSONObject jSONObject2 = jSONObject;
        return Parser.Node.a(LePromise.r(new AnonymousClass3(fVar, cVar, node, jSONObject2, o(jSONObject2.optString(BaseFragment.EXTRA_KEY_PUSH_URL)), z)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void m(com.xunmeng.pinduoduo.lego.v8.core.c cVar, d dVar, Object obj) {
        c cVar2 = (c) obj;
        cVar.by().aA(cVar2.b);
        dVar.e(cVar2.f16886a);
    }

    private static String o(String str) {
        try {
            return Uri.parse(str).getQueryParameter("prefetch_id");
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            return com.pushsdk.a.d;
        }
    }

    private static boolean q(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            Uri parse = Uri.parse(str);
            if (parse == null) {
                return true;
            }
            String host = parse.getHost();
            String scheme = parse.getScheme();
            if (TextUtils.isEmpty(host)) {
                if (TextUtils.isEmpty(scheme)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            com.xunmeng.pinduoduo.lego.log.d.c("Lego-fetchHandler", "isUrlWithoutSchemeAndHost e:%s", Log.getStackTraceString(e));
            return false;
        }
    }
}
